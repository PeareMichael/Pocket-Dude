package com.pocketdude.app

import android.Manifest
import android.content.Intent
import android.content.Context
import android.graphics.BitmapFactory
import android.net.Uri
import android.content.pm.PackageManager
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import java.util.Locale
import kotlin.random.Random

private val Night = Color(0xFF10151D)
private val Panel = Color(0xFF1C2633)
private val Gold = Color(0xFFFFC857)
private val Mint = Color(0xFF8ED6C5)

class MainActivity : ComponentActivity(), TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = null
    private var speech: SpeechRecognizer? = null
    private var speechReady = false
    private var speakingCallback: ((Boolean) -> Unit)? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tts = TextToSpeech(this, this)
        if (SpeechRecognizer.isRecognitionAvailable(this)) speech = SpeechRecognizer.createSpeechRecognizer(this)
        setContent {
            PocketDudeApp(
                onSpeak = { speak(it) },
                onListen = { result, error -> listen(result, error) },
                onSpeakingChanged = { speakingCallback = it }
            )
        }
    }

    override fun onInit(status: Int) {
        if (status != TextToSpeech.SUCCESS) {
            speechReady = false
            return
        }
        val engine = tts ?: return
        val languageResult = engine.setLanguage(Locale.UK)
        speechReady = languageResult != TextToSpeech.LANG_MISSING_DATA &&
            languageResult != TextToSpeech.LANG_NOT_SUPPORTED

        // Keep Dude recognisably British, slow and slightly low-pitched.
        // Prefer an installed en-GB voice so the device does not silently switch accents.
        runCatching {
            val britishVoice = engine.voices
                ?.filter { it.locale.language == "en" && it.locale.country == "GB" && !it.isNetworkConnectionRequired }
                ?.sortedBy { it.name }
                ?.firstOrNull()
            if (britishVoice != null) engine.voice = britishVoice
        }
        engine.setPitch(0.92f)
        engine.setSpeechRate(0.78f)
        engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(id: String?) { runOnUiThread { speakingCallback?.invoke(true) } }
            override fun onDone(id: String?) { runOnUiThread { speakingCallback?.invoke(false) } }
            override fun onError(id: String?) { runOnUiThread { speakingCallback?.invoke(false) } }
            override fun onStop(id: String?, interrupted: Boolean) { runOnUiThread { speakingCallback?.invoke(false) } }
        })
    }

    private fun speak(text: String) {
        val engine = tts ?: return
        if (!speechReady) {
            speakingCallback?.invoke(false)
            return
        }
        val safeText = text.replace("…", "...").trim()
        if (safeText.isEmpty()) return
        val result = engine.speak(
            safeText,
            TextToSpeech.QUEUE_FLUSH,
            Bundle().apply {
                putFloat(TextToSpeech.Engine.KEY_PARAM_VOLUME, 1.0f)
            },
            "pocket-dude-${System.currentTimeMillis()}"
        )
        if (result == TextToSpeech.ERROR) speakingCallback?.invoke(false)
    }

    private fun listen(onResult: (String) -> Unit, onError: (String) -> Unit) {
        val recognizer = speech ?: run { onError("Speech recognition isn't available on this device, mate."); return }
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            onError("I need microphone permission before we can have a natter.")
            return
        }
        recognizer.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {}
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() {}
            override fun onError(error: Int) { onError("Didn't catch that, mate. Try again when you're ready.") }
            override fun onResults(results: Bundle?) {
                val words = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull()
                if (words.isNullOrBlank()) onError("I didn't hear anything!") else onResult(words)
            }
            override fun onPartialResults(partialResults: Bundle?) {}
            override fun onEvent(eventType: Int, params: Bundle?) {}
        })
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-GB")
            putExtra(RecognizerIntent.EXTRA_PROMPT, "Go on then, I'm listening!")
        }
        recognizer.startListening(intent)
    }

    override fun onDestroy() {
        speech?.destroy()
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
}

private const val DUDE_INTRO = "Alright, mate! I'm Dude. Pocket Dude, if you're being posh about it. I'm a roofer by trade, although I've been known to spend more time looking for me tools than actually using the bloody things. I live up in the roof with a bunch of gays, lovely people they are, even if they keep moving me stuff. Can't drink, see, sends me a bit funny in the head… well, funnier than normal, apparently. I'm a bit of a legend round here, or so I keep telling everyone. Anyway, that's enough about me. What you looking at? Go on then, have a chat with Dude. I ain't got all day… well, actually, I have. I'm in the roof, ain't I?"

private val storyChapters = listOf(
    """CHAPTER ONE: WAKING UP IN THE ROOF

Right, so there I was, waking up in me little bit of roof. Lovely morning, that was. Well, I say lovely. There was a draught coming through the tiles, something scratching about near me foot, and I couldn't find me other slipper. I sat up too quick and banged me head on a beam. That's how I knew it was morning. Anyway, I shouted, \"Who's nicked me pillow?\" Nobody answered, which was rude, because I was clearly talking to someone. I made myself a cup of tea and put the kettle on before I'd even found the mug. Very organised, me. Then I remembered I was supposed to be going to work. Couldn't find me boots. Couldn't find me keys. Found a sandwich from yesterday, though. Breakfast sorted. I told everyone I was leaving. Then I realised I was still wearing me slippers. Off to a flying start.""",
    """CHAPTER TWO: A HARD DAY'S ROOFING

Got to the job eventually. I'm a roofer, you see. Professional. Skilled. Highly trained. Well, trained enough to know which end of the hammer to hold. The customer asked me to look at a loose tile, so I stood there looking at it for a good while. \"Yep,\" I said. \"That's loose, that is.\" Didn't want to rush into anything. First I needed me hammer. Couldn't find it. Asked the lads if they'd seen it. One of them pointed at me hand. Cheeky sod. Then I climbed up, put the tile back, climbed down, and realised I'd left me tool bag on the roof. Back up I went. By lunchtime I'd done about ten minutes of actual work and three hours of explaining how busy I was. I dropped a biscuit, blamed the wind, and told everyone the roof was behaving strangely. Still, job done. Mostly. I think.""",
    """CHAPTER THREE: HOME SWEET ROOF

When work was finished, I headed back to me home in the roof. Lovely place. Bit cramped, bit dusty, but the neighbours are friendly enough. The gays were in, having a chat, and I told them all about me hard day. They asked how work went. \"Brilliant,\" I said. \"Absolutely smashed it.\" Then they asked where me tool bag was. Oh. Left that on the roof, hadn't I? Anyway, I settled down, made another cup of tea and decided I'd earned a rest. Couldn't find the remote, so I used me phone. Couldn't find me phone, so I asked everyone if they'd seen it. It was in me hand. Happens all the time, that. Then I heard a funny noise above me head. I looked up. Another loose tile. Honestly, you can't get a minute's peace. I sighed, stood up, and announced, \"Don't worry, everyone. Dude's on the case.\" Nobody looked reassured. And that, mate, is a day in the life of Dude. Now, if you'll excuse me, I've got a roof to inspect and absolutely no idea where me ladder's gone."""
)

private data class ChatLine(val fromDude: Boolean, val text: String)

@Composable
private fun PocketDudeApp(
    onSpeak: (String) -> Unit,
    onListen: ((String) -> Unit, (String) -> Unit) -> Unit,
    onSpeakingChanged: ((Boolean) -> Unit) -> Unit
) {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("pocket_dude", Context.MODE_PRIVATE) }
    var faceUri by remember { mutableStateOf(prefs.getString("face_uri", null)?.let(Uri::parse)) }
    var faceBitmap by remember { mutableStateOf<android.graphics.Bitmap?>(null) }
    val facePicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            runCatching { context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION) }
            faceUri = uri
            prefs.edit().putString("face_uri", uri.toString()).apply()
        }
    }
    LaunchedEffect(faceUri) {
        faceBitmap = faceUri?.let { uri ->
            runCatching { context.contentResolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it) } }.getOrNull()
        }
    }
    val messages = remember {
        mutableStateListOf<ChatLine>().apply {
            val saved = prefs.getString("chat", null)
            if (!saved.isNullOrBlank()) {
                saved.split("\n").takeLast(80).forEach { row ->
                    val split = row.split("|", limit = 2)
                    if (split.size == 2) {
                        val decoded = runCatching { String(android.util.Base64.decode(split[1], android.util.Base64.DEFAULT)) }.getOrNull()
                        if (decoded != null) add(ChatLine(split[0] == "D", decoded))
                    }
                }
            }
            if (isEmpty()) add(ChatLine(true, "Alright, mate! I'm Dude. What's all this then?"))
        }
    }
    var input by remember { mutableStateOf("") }
    var listening by remember { mutableStateOf(false) }
    var isSpeaking by remember { mutableStateOf(false) }
    var soundOn by remember { mutableStateOf(true) }
    var showStories by remember { mutableStateOf(false) }
    var showAiSetup by remember { mutableStateOf(false) }
    var apiKey by remember { mutableStateOf("") }
    var aiBusy by remember { mutableStateOf(false) }
    var lastTopic by remember { mutableStateOf("roofing") }
    onSpeakingChanged { isSpeaking = it }

    fun saveChat() {
        val encoded = messages.takeLast(80).joinToString("\n") {
            (if (it.fromDude) "D" else "U") + "|" + android.util.Base64.encodeToString(it.text.toByteArray(), android.util.Base64.NO_WRAP)
        }
        prefs.edit().putString("chat", encoded).apply()
    }
    fun addDudeReply(reply: String) {
        messages.add(ChatLine(true, reply))
        saveChat()
        if (soundOn) onSpeak(reply)
    }
    fun submit(words: String) {
        val clean = words.trim()
        if (clean.isEmpty()) return
        messages.add(ChatLine(false, clean))
        if ("roof" in clean.lowercase() || "tile" in clean.lowercase() || "roofer" in clean.lowercase()) lastTopic = "roofing"
        saveChat()
        input = ""
        if (apiKey.isNotBlank()) {
            aiBusy = true
            val history = messages.takeLast(24).map { (if (it.fromDude) "assistant" else "user") to it.text }
            Thread {
                val answer = OpenAiClient.reply(apiKey, history)
                Handler(Looper.getMainLooper()).post {
                    aiBusy = false
                    addDudeReply(answer)
                }
            }.start()
        } else {
            addDudeReply(dudeReply(clean, lastTopic) + "\n\n(I'm still on my basic chat mode, mate. Add an AI key in AI SETUP to give me a proper brain.)")
        }
    }
    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) onListen({ words -> listening = false; submit(words) }, { err -> listening = false; addDudeReply(err) })
        else { listening = false; addDudeReply("Oi! I can't hear you without microphone permission, mate.") }
    }

    val movement = rememberInfiniteTransition(label = "dude-idle")
    val bob by movement.animateFloat(0.985f, 1.015f, infiniteRepeatable(tween(1100, easing = FastOutSlowInEasing), RepeatMode.Reverse), label = "bob")
    val tilt by movement.animateFloat(-2.2f, 2.2f, infiniteRepeatable(tween(1700), RepeatMode.Reverse), label = "tilt")
    val mouth by animateFloatAsState(if (isSpeaking) 1f else 0f, tween(120), label = "mouth")

    MaterialTheme(colorScheme = darkColorScheme(primary = Gold, secondary = Mint, background = Night, surface = Panel)) {
        Column(Modifier.fillMaxSize().background(Night).padding(horizontal = 16.dp, vertical = 12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("POCKET DUDE", color = Gold, fontSize = 17.sp, fontWeight = FontWeight.Black, letterSpacing = 2.5.sp)
                    Text("Your daft little sidekick", color = Color.LightGray, fontSize = 12.sp)
                }
                TextButton(onClick = { facePicker.launch(arrayOf("image/*")) }) { Text("ADD FACE", color = Gold, fontSize = 10.sp) }
                TextButton(onClick = { showAiSetup = true }) { Text("AI SETUP", color = Mint, fontSize = 10.sp) }
                TextButton(onClick = {
                    messages.clear()
                    messages.add(ChatLine(true, "Fresh start, is it? Right then. I'm Dude. What've I missed?"))
                    saveChat()
                    addDudeReply("There. Clean slate. Unlike me roof. That needs a good sweep.")
                }) { Text("NEW CHAT", color = Mint, fontSize = 11.sp) }
            }
            Spacer(Modifier.height(8.dp))
            Box(Modifier.fillMaxWidth().weight(0.37f), contentAlignment = Alignment.Center) {
                if (faceBitmap != null) {
                    Box(Modifier.size(184.dp).scale(bob).rotate(tilt)) {
                        Image(
                            bitmap = faceBitmap!!.asImageBitmap(),
                            contentDescription = "Pocket Dude original photograph",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        Canvas(Modifier.fillMaxSize()) {
                            val w = size.width
                            val h = size.height
                            val mouthHeight = if (isSpeaking) h * 0.075f else h * 0.018f
                            drawOval(
                                color = Color(0xFF7B302F),
                                topLeft = Offset(w * 0.405f, h * 0.665f - mouthHeight / 2f),
                                size = Size(w * 0.19f, mouthHeight)
                            )
                            if (isSpeaking) {
                                drawOval(
                                    color = Color(0xFF291416),
                                    topLeft = Offset(w * 0.425f, h * 0.67f),
                                    size = Size(w * 0.15f, h * 0.035f)
                                )
                            }
                        }
                    }
                } else {
                    Canvas(Modifier.size(184.dp).scale(bob).rotate(tilt)) {
                        val c = center
                        drawCircle(Color(0xFF26384A), radius = size.minDimension * .49f)
                        drawCircle(Color(0xFFFFD7A0), radius = size.minDimension * .39f)
                        drawCircle(Color(0xFF202631), radius = size.minDimension * .39f, style = Stroke(width = 5f))
                        drawLine(Color(0xFF654638), Offset(c.x-48f,c.y-34f), Offset(c.x-18f,c.y-39f), 5f)
                        drawLine(Color(0xFF654638), Offset(c.x+18f,c.y-39f), Offset(c.x+48f,c.y-34f), 5f)
                        drawCircle(Color(0xFF202631), 8f, Offset(c.x-28f,c.y-12f))
                        drawCircle(Color(0xFF202631), 8f, Offset(c.x+28f,c.y-12f))
                        drawCircle(Color.White, 2.5f, Offset(c.x-30f,c.y-15f))
                        drawCircle(Color.White, 2.5f, Offset(c.x+26f,c.y-15f))
                        drawOval(Color(0xFF8A4538), Offset(c.x-17f,c.y+13f), Size(34f, 8f + 22f*mouth))
                        drawOval(Color(0xFF3B1E20), Offset(c.x-12f,c.y+16f), Size(24f, 3f + 13f*mouth))
                        drawCircle(Color(0xFFFFB8A7), 5f, Offset(c.x-43f,c.y+18f))
                        drawCircle(Color(0xFFFFB8A7), 5f, Offset(c.x+43f,c.y+18f))
                    }
                }
            }
            Text(
                when { aiBusy -> "DUDE IS HAVING A THINK…"; listening -> "LISTENING… GO ON, I'M ALL EARS"; isSpeaking -> "DUDE IS HAVING A WITTER"; else -> "TAP THE MIC OR TYPE BELOW" },
                color = Mint, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Spacer(Modifier.height(8.dp))
            LazyColumn(
                Modifier.weight(0.43f).fillMaxWidth(),
                reverseLayout = true,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(messages.asReversed()) { line ->
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = if (line.fromDude) Arrangement.Start else Arrangement.End) {
                        Column(
                            Modifier.fillMaxWidth(0.88f)
                                .background(if (line.fromDude) Panel else Color(0xFF315D58), RoundedCornerShape(16.dp))
                                .padding(11.dp)
                        ) {
                            Text(if (line.fromDude) "DUDE" else "YOU", color = if (line.fromDude) Gold else Mint, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(3.dp))
                            Text(line.text, color = Color.White, fontSize = 14.sp, lineHeight = 19.sp)
                        }
                    }
                }
            }
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                OutlinedTextField(
                    value = input, onValueChange = { input = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Have a word with Dude…", fontSize = 12.sp) },
                    singleLine = true,
                    shape = RoundedCornerShape(18.dp),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                    keyboardActions = KeyboardActions(onSend = { submit(input) })
                )
                Button(onClick = { submit(input) }, contentPadding = PaddingValues(horizontal = 13.dp, vertical = 16.dp)) { Text("SEND") }
            }
            Spacer(Modifier.height(7.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                Button(
                    onClick = {
                        listening = true
                        if (ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {
                            onListen({ words -> listening = false; submit(words) }, { err -> listening = false; addDudeReply(err) })
                        } else permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Night)
                ) { Text(if (listening) "LISTENING…" else "🎙 TALK", fontWeight = FontWeight.Bold) }
                OutlinedButton(onClick = { soundOn = !soundOn }, modifier = Modifier.weight(0.7f)) {
                    Text(if (soundOn) "🔊 SOUND ON" else "🔇 MUTED", fontSize = 11.sp)
                }
                OutlinedButton(onClick = { showStories = !showStories }, modifier = Modifier.weight(0.8f)) {
                    Text("📖 STORIES", fontSize = 11.sp)
                }
            }
            if (showAiSetup) {
                AlertDialog(
                    onDismissRequest = { showAiSetup = false },
                    title = { Text("Give Dude a brain") },
                    text = {
                        Column {
                            Text("Paste your OpenAI API key here. It is kept only in this app session and is not saved when you close the app. API usage may cost money.")
                            Spacer(Modifier.height(10.dp))
                            OutlinedTextField(value = apiKey, onValueChange = { apiKey = it.trim() }, label = { Text("OpenAI API key") }, singleLine = true)
                            Spacer(Modifier.height(6.dp))
                            Text("Your chat history stays on this phone and recent messages are sent to OpenAI when you chat with AI enabled.", fontSize = 11.sp, color = Color.LightGray)
                        }
                    },
                    confirmButton = { TextButton(onClick = { showAiSetup = false }) { Text("SAVE FOR THIS SESSION") } },
                    dismissButton = { TextButton(onClick = { apiKey = ""; showAiSetup = false }) { Text("DISCONNECT") } }
                )
            }
            if (showStories) {
                Spacer(Modifier.height(6.dp))
                storyChapters.forEachIndexed { index, chapter ->
                    TextButton(
                        onClick = { addDudeReply(chapter); showStories = false },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("CHAPTER ${index + 1}: " + listOf("WAKING UP IN THE ROOF", "A HARD DAY'S ROOFING", "HOME SWEET ROOF")[index], color = Gold, fontSize = 11.sp) }
                }
            }
        }
    }
}

private fun dudeReply(message: String, previousTopic: String): String {
    val s = message.lowercase(Locale.UK)
    val replies = when {
        listOf("hello", "hi", "alright", "hiya", "morning").any { s.contains(it) } ->
            listOf("Alright, mate! Didn't expect a celebrity visit. What can I do ya for?", "Oh, hello! I was just having a little sit-down. Important business, sitting.", "Alright! You're talking to Dude. Good choice, that.")
        listOf("who are you", "introduce yourself", "about you").any { s.contains(it) } -> listOf(DUDE_INTRO)
        listOf("your name", "what's your name", "name").any { s.contains(it) } -> listOf("I'm Dude, mate. Pocket Dude if you're being posh about it. Don't call me Dave. I get confused.")
        listOf("how are you", "you alright", "how's it going").any { s.contains(it) } -> listOf("I'm tickety-boo, cheers! Bit wobbly round the edges, mind.", "Can't complain. Well, I can, but nobody listens. Me roof's leaking again.")
        listOf("joke", "make me laugh", "funny").any { s.contains(it) } -> listOf("I tried to organise a hide-and-seek tournament. Good players are really hard to find.", "What's a roofer's favourite music? Anything with a good roof-beat. Ha! I'll get me coat.", "I lost me hammer. Found it in me hand. Nearly reported it missing.")
        listOf("story", "tell me").any { s.contains(it) } -> listOf("I've got three chapters of me life story in that STORIES button. Proper literature, that. Nearly won a prize. Might've been a biscuit.")
        listOf("roof", "roofer", "tile", "hammer", "ladder", "gutter").any { s.contains(it) } -> listOf("Now you're talking me language. Roofing! Lovely trade. Bit high up for my liking, but that's where the roofs are.", "I know a thing or two about roofs. Mainly where the holes are. Seen a ladder anywhere?", "Loose tile, you say? Sounds serious. Best have a cup of tea and assess the situation.")
        listOf("drink", "beer", "alcohol", "pub", "drunk").any { s.contains(it) } -> listOf("Can't drink, mate. One sniff and I'm seeing two roofs. Makes the job twice as difficult.", "I don't touch the stuff. Last time I had a drink I tried to put a chimney on me head.")
        listOf("gay", "gays", "housemates", "home").any { s.contains(it) } -> listOf("The lot I live with up in the roof? Lovely bunch. Keep borrowing me stuff and putting it back in sensible places. Can't have that.")
        listOf("work", "job", "busy").any { s.contains(it) } -> listOf("Been flat out, mate. Well, not flat out. Up on a roof. Different thing entirely.", "Work's going well. Customer says I need to finish the job. Always putting pressure on a bloke.")
        listOf("thank", "cheers").any { s.contains(it) } -> listOf("No worries, mate. Always happy to help. Unless it involves carrying me ladder.")
        listOf("bye", "see you", "goodnight").any { s.contains(it) } -> listOf("See ya later, alligator! Don't forget where you put me.", "Right, I'm off. Got a date with a loose tile and a missing sandwich.")
        s.contains("?") -> listOf("That's a good question, that. Let me have a think. I had an answer a minute ago. Where's it gone?", "Well, I reckon… hang on. What were we talking about? Oh yeah. Tell me a bit more, mate.", "You ask some difficult ones. Have you tried asking someone who knows? Only joking. Probably.")
        else -> listOf("Blimey, that's got me thinking. I'm listening, mate. Tell me a bit more.", "Right, right. I hear what you're saying. Not sure I understand all of it, but I'm nodding.", "That's interesting, that. Reminds me of a roof I once saw. Or was it a shed? Anyway, carry on.", "I was just about to say something clever then. Gone. Carry on, mate.")
    }
    return replies[Random.nextInt(replies.size)]
}
