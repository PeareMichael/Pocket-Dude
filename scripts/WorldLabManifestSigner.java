import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Base64;
import java.util.Locale;
import java.security.KeyStore;

/** Signs a World Lab update payload with the existing Android release keystore. */
public final class WorldLabManifestSigner {
  private static final String EXPECTED_CERT = "fffd658983c2149b881b69cd065324ef263664794d33c356ab1f56536876dfad";
  public static void main(String[] args) throws Exception {
    if (args.length != 2) throw new IllegalArgumentException("Expected keystore path and canonical payload path.");
    char[] storePass = requiredEnv("KEYSTORE_PASSWORD").toCharArray();
    char[] keyPass = requiredEnv("KEY_PASSWORD").toCharArray();
    String alias = requiredEnv("KEY_ALIAS");
    KeyStore store = KeyStore.getInstance(requiredEnv("KEYSTORE_TYPE"));
    try (InputStream in = new FileInputStream(args[0])) { store.load(in, storePass); }
    Key key = store.getKey(alias, keyPass);
    Certificate certificate = store.getCertificate(alias);
    if (!(key instanceof PrivateKey) || !(certificate instanceof X509Certificate))
      throw new GeneralSecurityException("World Lab release alias is not a private-key entry.");
    byte[] certDigest = MessageDigest.getInstance("SHA-256").digest(certificate.getEncoded());
    StringBuilder fingerprint = new StringBuilder();
    for (byte b : certDigest) fingerprint.append(String.format(Locale.US, "%02x", b & 255));
    if (!EXPECTED_CERT.equals(fingerprint.toString()))
      throw new GeneralSecurityException("Keystore certificate does not match the pinned World Lab signer.");
    String algorithm;
    switch (key.getAlgorithm().toUpperCase(Locale.US)) {
      case "RSA": algorithm = "SHA256withRSA"; break;
      case "EC": algorithm = "SHA256withECDSA"; break;
      default: throw new GeneralSecurityException("Unsupported World Lab Android signing-key algorithm.");
    }
    byte[] payload = java.nio.file.Files.readAllBytes(java.nio.file.Paths.get(args[1]));
    Signature signer = Signature.getInstance(algorithm);
    signer.initSign((PrivateKey) key);
    signer.update(payload);
    byte[] signed = signer.sign();

    // Verify the produced signature against the public certificate that the
    // installed WLS/WLI apps use as their trust anchor before emitting it.
    Signature verifier = Signature.getInstance(algorithm);
    verifier.initVerify(((X509Certificate) certificate).getPublicKey());
    verifier.update(payload);
    if (!verifier.verify(signed))
      throw new GeneralSecurityException("Generated manifest signature did not verify against the pinned World Lab certificate.");
    System.out.println(Base64.getEncoder().encodeToString(signed));
  }
  private static String requiredEnv(String name) {
    String value = System.getenv(name);
    if (value == null || value.isEmpty()) throw new IllegalStateException("Missing required signing environment variable: " + name);
    return value;
  }
}