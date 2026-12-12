package com.example.data.remote

import android.util.Log
import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

class GeminiTutorService {
    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(20, TimeUnit.SECONDS)
        .build()

    suspend fun askTutor(userPrompt: String, contextWord: String? = null): String = withContext(Dispatchers.IO) {
        val apiKey = try {
            val field = BuildConfig::class.java.getField("GEMINI_API_KEY")
            field.get(null) as? String ?: ""
        } catch (e: Throwable) {
            ""
        }

        if (apiKey.isNullOrBlank() || apiKey == "MY_GEMINI_API_KEY") {
            return@withContext getLocalEducationalResponse(userPrompt, contextWord)
        }

        try {
            val url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=$apiKey"
            
            val systemInstruction = """
                You are an expert, encouraging AI English Tutor for "English Mastery". 
                Target audience: English learners from A1 to C2, especially Cambodian students preparing for IELTS, TOEFL, and international scholarships (Fulbright, Chevening, Australia Awards).
                Always include English explanations and natural Khmer (ខ្មែរ) translations/explanations when relevant.
                Give clear pronunciation tips (US 🇺🇸 vs UK 🇬🇧), academic sentence upgrades, and scholarship interview advice.
                Keep responses concise, well-structured, formatted with emojis, and highly motivating.
            """.trimIndent()

            val fullPrompt = if (contextWord != null) {
                "Focus word: [$contextWord]\nLearner question: $userPrompt"
            } else {
                userPrompt
            }

            val jsonBody = JSONObject().apply {
                val contents = JSONArray().apply {
                    put(JSONObject().apply {
                        put("role", "user")
                        put("parts", JSONArray().apply {
                            put(JSONObject().put("text", "$systemInstruction\n\nLearner: $fullPrompt"))
                        })
                    })
                }
                put("contents", contents)
            }

            val mediaType = "application/json; charset=utf-8".toMediaType()
            val request = Request.Builder()
                .url(url)
                .post(jsonBody.toString().toRequestBody(mediaType))
                .build()

            val response = client.newCall(request).execute()
            if (response.isSuccessful) {
                val responseBody = response.body?.string() ?: ""
                val rootJson = JSONObject(responseBody)
                val candidates = rootJson.optJSONArray("candidates")
                if (candidates != null && candidates.length() > 0) {
                    val candidate = candidates.getJSONObject(0)
                    val content = candidate.getJSONObject("content")
                    val parts = content.getJSONArray("parts")
                    if (parts.length() > 0) {
                        return@withContext parts.getJSONObject(0).getString("text")
                    }
                }
            }
            return@withContext getLocalEducationalResponse(userPrompt, contextWord)
        } catch (e: Exception) {
            Log.e("GeminiTutorService", "Error querying Gemini API", e)
            return@withContext getLocalEducationalResponse(userPrompt, contextWord)
        }
    }

    suspend fun evaluateScholarshipInterviewAnswer(
        question: String,
        userAnswer: String
    ): String = withContext(Dispatchers.IO) {
        val prompt = """
            Evaluate this scholarship interview response:
            Question: "$question"
            Student Answer: "$userAnswer"
            
            Provide structured practice feedback:
            1. 📊 Overall Assessment & Score (/10)
            2. 🌟 Strong Points (Vocabulary, Clarity, Passion)
            3. 💡 Academic & Vocabulary Upgrades (suggest B2/C1/C2 terms)
            4. 🇰🇭 Khmer Summary & Tips (ការណែនាំជាភាសាខ្មែរ)
            5. 🏆 Exemplary Answer (A polished, high-impact version for top scholarships)
            
            Note: Clarify this is practice guidance, not an official scholarship decision.
        """.trimIndent()

        return@withContext askTutor(prompt)
    }

    private fun getLocalEducationalResponse(userPrompt: String, contextWord: String?): String {
        val word = contextWord ?: "opportunity"
        val lowerPrompt = userPrompt.lowercase()

        return when {
            lowerPrompt.contains("khmer") || lowerPrompt.contains("ខ្មែរ") -> {
                """
                🇰🇭 **ការពន្យល់ជាភាសាខ្មែរសម្រាប់ពាក្យ: "$word"**
                
                • **អត្ថន័យទូទៅ**: ឱកាសល្អ ឬកាលៈទេសៈអំណោយផលក្នុងការរីកចម្រើន។
                • **ឧទាហរណ៍សាមញ្ញ (A1-A2)**: "I have a great opportunity." (ខ្ញុំមានឱកាសដ៏ល្អមួយ។)
                • **ឧទាហរណ៍កម្រិតខ្ពស់ (C1 Scholarship)**: "This scholarship provides a monumental opportunity to empower rural education."
                
                💡 *គន្លឹះ*: ប្រើប្រាស់ពាក្យនេះនៅក្នុង Personal Statement ដើម្បីបង្ហាញពីការប្តេជ្ញាចិត្តរបស់អ្នក!
                """.trimIndent()
            }
            lowerPrompt.contains("c1") || lowerPrompt.contains("advanced") || lowerPrompt.contains("scholarship") -> {
                """
                🎓 **Academic & Scholarship Context for "$word":**
                
                • **C1 Level Sentence**: 
                  "The empirical research facilitates a monumental breakthrough in socioeconomic sustainability."
                  *(ការស្រាវជ្រាវបែបពិសោធជាក់ស្តែងបានជួយសម្រួលដល់របកគំហើញដ៏អស្ចារ្យក្នុងនិរន្តរភាពសេដ្ឋកិច្ចសង្គម។)*
                
                • **Scholarship Interview Usage**:
                  "Securing this fellowship will substantiate my research on renewable energy frameworks for ASEAN developing economies."
                
                🌟 **Pro Tip**: Upgrade simple verbs like *help* ➔ *facilitate*, *big* ➔ *substantial/monumental*.
                """.trimIndent()
            }
            lowerPrompt.contains("pronunciation") || lowerPrompt.contains("us") || lowerPrompt.contains("uk") -> {
                """
                🗣️ **US 🇺🇸 vs UK 🇬🇧 Pronunciation Guide for "$word":**
                
                • **US (American)**: Clear rhotic 'r' sounds and flapping 't' into a soft 'd'.
                • **UK (British)**: Non-rhotic 'r' (unless followed by vowel), crisp 't' articulation.
                
                🔊 Use the **🔊 US** and **🔊 UK** audio buttons on the card to listen and repeat at 0.75x speed!
                """.trimIndent()
            }
            lowerPrompt.contains("difference") || lowerPrompt.contains("help") || lowerPrompt.contains("assist") -> {
                """
                🔄 **Word Progression & Nuance Comparison:**
                
                1. **Help (A1)**: General everyday assistance.
                   *(e.g., "Can you help me carry this?")*
                2. **Support (B1)**: Emotional, financial, or institutional backing.
                   *(e.g., "My family supports my academic goals.")*
                3. **Assist (B2)**: Formal or professional cooperation.
                   *(e.g., "The lab technician assisted the lead researcher.")*
                4. **Facilitate (C1)**: Streamlining complex systems or removing obstacles.
                   *(e.g., "The treaty facilitates international student mobility.")*
                5. **Contribute to (C2)**: Being an instrumental factor in overarching transformation.
                """.trimIndent()
            }
            else -> {
                """
                🌍 **AI English Mastery Tutor:**
                
                Here is guidance for **"$word"**:
                • **CEFR Progression**: Learn how this word elevates your academic profile.
                • **Khmer Context (ខ្មែរ)**: យល់ដឹងឱ្យស៊ីជម្រៅអំពីការប្រើប្រាស់ពាក្យនេះក្នុងបរិបទប្រឡង IELTS & TOEFL។
                • **Practice Tip**: Try forming 2 sentences — one for daily conversation and one for your scholarship motivation letter!
                
                💬 Ask me anytime to:
                - *"Explain in Khmer"*
                - *"Give a C1 sentence"*
                - *"Practice scholarship interview"*
                """.trimIndent()
            }
        }
    }
}
