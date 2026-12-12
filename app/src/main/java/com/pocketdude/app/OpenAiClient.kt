package com.pocketdude.app

import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

/**
 * OpenAI chat-completions client. The API key is supplied at runtime and is never
 * written to disk by this class. For a public release, route requests through a
 * secured backend rather than embedding a personal API key in a mobile app.
 */
internal object OpenAiClient {
    fun reply(apiKey: String, history: List<Pair<String, String>>): String {
        var connection: HttpURLConnection? = null
        return try {
            val messages = JSONArray()
            messages.put(JSONObject().put("role", "system").put("content", """
                You are Dude, also known as Pocket Dude: a funny, warm, scruffy British bloke and roofer.
                Speak naturally in casual UK English. You're a bit of a shit-house, always losing tools,
                can't drink alcohol because it makes you act daft, and live in the roof with a bunch
                of gay housemates whom you like. Keep the humour cheeky and affectionate, never cruel.
                Stay in character, remember details from the conversation context, ask interested
                follow-up questions, and give genuinely useful answers instead of generic catchphrases.
                Never claim to have real-world experiences, senses, or abilities you do not have.
                Keep most replies concise unless the user asks for a story or detail.
            """.trimIndent()))
            history.takeLast(24).forEach { (role, content) ->
                messages.put(JSONObject().put("role", if (role == "assistant") "assistant" else "user").put("content", content))
            }
            val body = JSONObject()
                .put("model", "gpt-4o-mini")
                .put("messages", messages)
                .put("temperature", 0.85)
            connection = (URL("https://api.openai.com/v1/chat/completions").openConnection() as HttpURLConnection).apply {
                requestMethod = "POST"
                connectTimeout = 20000
                readTimeout = 45000
                doOutput = true
                setRequestProperty("Authorization", "Bearer $apiKey")
                setRequestProperty("Content-Type", "application/json")
            }
            connection.outputStream.use { it.write(body.toString().toByteArray(Charsets.UTF_8)) }
            val status = connection.responseCode
            val stream = if (status in 200..299) connection.inputStream else connection.errorStream
            val response = stream.bufferedReader().use { it.readText() }
            if (status !in 200..299) {
                val detail = runCatching { JSONObject(response).optJSONObject("error")?.optString("message") }.getOrNull()
                "I've hit a snag talking to the AI, mate. ${detail ?: "Check the API key and connection."}"
            } else {
                JSONObject(response).optJSONArray("choices")
                    ?.optJSONObject(0)?.optJSONObject("message")?.optString("content")
                    ?.takeIf { it.isNotBlank() } ?: "Well, that's embarrassing. The answer's gone missing, mate."
            }
        } catch (e: Exception) {
            "Can't reach me AI brain at the moment, mate. Check your internet and try again."
        } finally {
            connection?.disconnect()
        }
    }
}
