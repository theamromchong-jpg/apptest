package com.example.data.model

enum class QuizType {
    MEANING,            // What does this word mean?
    ENGLISH_TO_KHMER,   // English -> Khmer
    KHMER_TO_ENGLISH,   // Khmer -> English
    MULTIPLE_CHOICE,    // Choose the correct definition
    FILL_IN_THE_BLANK,  // Complete the sentence
    MATCHING,           // Match word with Khmer meaning
    LISTENING,          // Listen to US/UK audio and select word
    SPELLING,           // Listen and type the word
    ADVANCED_USAGE      // Choose the most appropriate academic/scholarship word
}

data class QuizQuestion(
    val id: String,
    val type: QuizType,
    val wordId: String,
    val prompt: String,
    val promptKhmer: String,
    val targetWord: String,
    val targetKhmer: String,
    val audioText: String = "",
    val accent: String = "US",
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val explanationKhmer: String,
    val cefr: String = "B1"
)

data class MatchingPair(
    val english: String,
    val khmer: String,
    val wordId: String
)

data class PlacementQuestion(
    val id: Int,
    val cefr: String, // A1, A2, B1, B2, C1, C2
    val question: String,
    val questionKhmer: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class ScholarshipInterviewQuestion(
    val id: String,
    val question: String,
    val questionKhmer: String,
    val category: String, // "Motivation", "Leadership", "Academic Goals", "Community Impact"
    val tips: String,
    val sampleIdealAnswer: String,
    val keyVocabulary: List<String>
)
