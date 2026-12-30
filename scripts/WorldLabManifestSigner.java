import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Base64;
import java.util.Locale;
import java.security.KeyStore;

/** Signs the canonical World Lab update payload with the existing Android release keystore. */
public final class WorldLabManifestSigner {
  private static final String EXPECTED_CERT = "fffd658983c2149b881b69cd065324ef263664794d33c356ab1f56536876dfad";
  public static void main(String[] args) throws Exception {
    if (args.length != 9) throw new IllegalArgumentException("Expected keystore, alias, passwords and manifest fields.");
    char[] storePass = args[2].toCharArray();
    char[] keyPass = args[3].toCharArray();
    KeyStore store = KeyStore.getInstance("JKS");
    try (InputStream in = new FileInputStream(args[0])) { store.load(in, storePass); }
    Key key = store.getKey(args[1], keyPass);
    Certificate certificate = store.getCertificate(args[1]);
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
    String payload = String.join("\n", args[4], args[5], args[6], args[7], args[8],
        ""); // replaced below; arguments include fixed canonical fields encoded as one final field
    String[] fields = args[8].split("\\n", -1);
    if (fields.length != 8) throw new IllegalArgumentException("Canonical payload must contain exactly eight lines.");
    payload = String.join("\n", fields);
    Signature signer = Signature.getInstance(algorithm);
    signer.initSign((PrivateKey) key);
    signer.update(payload.getBytes(StandardCharsets.UTF_8));
    System.out.println(Base64.getEncoder().encodeToString(signer.sign()));
  }
}