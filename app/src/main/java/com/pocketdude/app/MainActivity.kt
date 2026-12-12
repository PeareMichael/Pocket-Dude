package com.pocketdude.app

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import java.util.Locale

class MainActivity : ComponentActivity(), TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = null
    private var speech: SpeechRecognizer? = null
    private var speechReady = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tts = TextToSpeech(this, this)
        if (SpeechRecognizer.isRecognitionAvailable(this)) speech = SpeechRecognizer.createSpeechRecognizer(this)
        setContent {
            PocketDudeScreen(
                onSpeak = { speak(it) },
                onListen = { onResult, onError -> listen(onResult, onError) }
            )
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            speechReady = true
            tts?.language = Locale.UK
            tts?.setPitch(1.28f)
            tts?.setSpeechRate(0.88f)
        }
    }

    private fun speak(text: String) {
        if (speechReady) tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "pocket-dude")
    }

    private fun listen(onResult: (String) -> Unit, onError: (String) -> Unit) {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            onError("Please allow microphone access to talk to me.")
            return
        }
        val recognizer = speech ?: run { onError("Speech recognition isn't available on this device."); return }
        recognizer.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {}
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() {}
            override fun onError(error: Int) { onError("Didn't catch that. Have another go!") }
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

private const val DUDE_STORY = "CHAPTER ONE: WAKING UP IN THE ROOF\n\nRight, so there I was, waking up in me little bit of roof. Lovely morning, that was. Well, I say lovely. There was a draught coming through the tiles, something scratching about near me foot, and I couldn't find me other slipper. I sat up too quick and banged me head on a beam. That's how I knew it was morning. Anyway, I shouted, \"Who's nicked me pillow?\" Nobody answered, which was rude, because I was clearly talking to someone. I made myself a cup of tea and put the kettle on before I'd even found the mug. Very organised, me. Then I remembered I was supposed to be going to work. Couldn't find me boots. Couldn't find me keys. Found a sandwich from yesterday, though. Breakfast sorted. I told everyone I was leaving. Then I realised I was still wearing me slippers. Off to a flying start.\n\nCHAPTER TWO: A HARD DAY'S ROOFING\n\nGot to the job eventually. I'm a roofer, you see. Professional. Skilled. Highly trained. Well, trained enough to know which end of the hammer to hold. The customer asked me to look at a loose tile, so I stood there looking at it for a good while. \"Yep,\" I said. \"That's loose, that is.\" Didn't want to rush into anything. First I needed me hammer. Couldn't find it. Asked the lads if they'd seen it. One of them pointed at me hand. Cheeky sod. Then I climbed up, put the tile back, climbed down, and realised I'd left me tool bag on the roof. Back up I went. By lunchtime I'd done about ten minutes of actual work and three hours of explaining how busy I was. I dropped a biscuit, blamed the wind, and told everyone the roof was behaving strangely. Still, job done. Mostly. I think.\n\nCHAPTER THREE: HOME SWEET ROOF\n\nWhen work was finished, I headed back to me home in the roof. Lovely place. Bit cramped, bit dusty, but the neighbours are friendly enough. The gays were in, having a chat, and I told them all about me hard day. They asked how work went. \"Brilliant,\" I said. \"Absolutely smashed it.\" Then they asked where me tool bag was. Oh. Left that on the roof, hadn't I? Anyway, I settled down, made another cup of tea and decided I'd earned a rest. Couldn't find the remote, so I used me phone. Couldn't find me phone, so I asked everyone if they'd seen it. It was in me hand. Happens all the time, that. Then I heard a funny noise above me head. I looked up. Another loose tile. Honestly, you can't get a minute's peace. I sighed, stood up, and announced, \"Don't worry, everyone. Dude's on the case.\" Nobody looked reassured. And that, mate, is a day in the life of Dude. Now, if you'll excuse me, I've got a roof to inspect and absolutely no idea where me ladder's gone."

private data class ChatLine(val fromDude: Boolean, val text: String)

@Composable
private fun PocketDudeScreen(
    onSpeak: (String) -> Unit,
    onListen: ((String) -> Unit, (String) -> Unit) -> Unit
) {
    var input by remember { mutableStateOf("") }
    var listening by remember { mutableStateOf(false) }
    val messages = remember { mutableStateListOf(ChatLine(true, "Alright, mate! I'm Pocket Dude. What's all this then?")) }
    val context = androidx.compose.ui.platform.LocalContext.current
    val micPermission = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) onListen({ words -> messages.add(ChatLine(false, words)); val reply = dudeReply(words); messages.add(ChatLine(true, reply)); onSpeak(reply); listening = false }, { err -> messages.add(ChatLine(true, err)); listening = false })
        else { messages.add(ChatLine(true, "I need microphone permission if we're going to have a proper natter.")); listening = false }
    }

    val transition = rememberInfiniteTransition(label = "dude")
    val bob by transition.animateFloat(0.97f, 1.03f, infiniteRepeatable(tween(850, easing = FastOutSlowInEasing), RepeatMode.Reverse), label = "bob")
    val tilt by transition.animateFloat(-3f, 3f, infiniteRepeatable(tween(1200), RepeatMode.Reverse), label = "tilt")

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Color(0xFFFFC857), secondary = Color(0xFF8ED6C5),
        background = Color(0xFF10151D), surface = Color(0xFF1C2633)
    )) {
        Column(Modifier.fillMaxSize().background(Color(0xFF10151D)).padding(18.dp)) {
            Text("POCKET DUDE", color = Color(0xFFFFC857), fontSize = 14.sp, fontWeight = FontWeight.Bold, letterSpacing = 3.sp)
            Text("Your daft little sidekick", color = Color.LightGray, fontSize = 13.sp)
            Spacer(Modifier.height(14.dp))
            Box(Modifier.fillMaxWidth().weight(0.43f), contentAlignment = Alignment.Center) {
                Canvas(Modifier.size(190.dp).scale(bob).rotate(tilt)) {
                    val c = center
                    drawCircle(Color(0xFF26384A), radius = size.minDimension * .48f)
                    drawCircle(Color(0xFFFFD7A0), radius = size.minDimension * .39f)
                    drawCircle(Color(0xFF202631), radius = size.minDimension * .39f, style = Stroke(width = 5f))
                    drawCircle(Color(0xFF202631), radius = 9f, center = c.copy(x = c.x - 28f, y = c.y - 12f))
                    drawCircle(Color(0xFF202631), radius = 9f, center = c.copy(x = c.x + 28f, y = c.y - 12f))
                    drawArc(Color(0xFF8A4538), 15f, 150f, false, topLeft = androidx.compose.ui.geometry.Offset(c.x - 31f, c.y + 2f), size = androidx.compose.ui.geometry.Size(62f, 42f), style = Stroke(width = 6f))
                    drawCircle(Color(0xFFFFE9C9), radius = 5f, center = c.copy(x = c.x - 39f, y = c.y + 16f))
                    drawCircle(Color(0xFFFFE9C9), radius = 5f, center = c.copy(x = c.x + 39f, y = c.y + 16f))
                }
            }
            Text(if (listening) "Listening... go on!" else "Tap the mic or type below", color = Color(0xFF8ED6C5), modifier = Modifier.align(Alignment.CenterHorizontally))
            Spacer(Modifier.height(10.dp))
            LazyColumn(Modifier.weight(0.34f).fillMaxWidth(), reverseLayout = true, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(messages.asReversed()) { line ->
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = if (line.fromDude) Arrangement.Start else Arrangement.End) {
                        Surface(color = if (line.fromDude) Color(0xFF26384A) else Color(0xFF315D58), shape = RoundedCornerShape(16.dp)) {
                            Text(line.text, color = Color.White, modifier = Modifier.padding(12.dp))
                        }
                    }
                }
            }
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = input, onValueChange = { input = it }, modifier = Modifier.weight(1f), placeholder = { Text("Say something...") }, singleLine = true)
                Button(onClick = {
                    if (input.isNotBlank()) {
                        val words = input.trim()
                        messages.add(ChatLine(false, words))
                        val reply = dudeReply(words)
                        messages.add(ChatLine(true, reply)); onSpeak(reply); input = ""
                    }
                }, contentPadding = PaddingValues(horizontal = 14.dp, vertical = 16.dp)) { Text("Send") }
            }
            Spacer(Modifier.height(8.dp))
            Button(
                onClick = {
                    listening = true
                    if (ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {
                        onListen({ words -> messages.add(ChatLine(false, words)); val reply = dudeReply(words); messages.add(ChatLine(true, reply)); onSpeak(reply); listening = false }, { err -> messages.add(ChatLine(true, err)); listening = false })
                    } else micPermission.launch(Manifest.permission.RECORD_AUDIO)
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFC857), contentColor = Color(0xFF202631))
            ) { Text(if (listening) "LISTENING..." else "🎙 TALK TO POCKET DUDE", fontWeight = FontWeight.Bold) }
            Spacer(Modifier.height(7.dp))
            OutlinedButton(onClick = { messages.add(ChatLine(true, DUDE_STORY)); onSpeak(DUDE_STORY) }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFFFC857))) { Text("📖 TELL ME A STORY", fontWeight = FontWeight.Bold) }
        }
    }
}

private fun dudeReply(message: String): String {
    val s = message.lowercase(Locale.UK)
    return when {
        "hello" in s || "hi" in s || "alright" in s -> "Alright! Didn't expect a celebrity visit. What can I do ya for?"
        "how are you" in s -> "I'm tickety-boo, cheers! Bit wobbly round the edges, mind."
        "who are you" in s || "introduce yourself" in s -> DUDE_INTRO
        "name" in s -> "I am Dude, mate. Pocket Dude if you are being posh about it."
        "joke" in s -> "I tried to organise a hide and seek tournament, but good players are really hard to find."
        "thank" in s -> "No worries, mate. I live to be mildly helpful."
        "bye" in s -> "See ya later, alligator! Don't forget where you put me."
        else -> "Blimey, that's got me thinking. I'm still learning, so tell me a bit more, would ya?"
    }
}
