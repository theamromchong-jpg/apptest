package com.example.data.model

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "vocabulary",
    indices = [
        Index(value = ["word"], unique = true)
    ]
)
data class VocabularyEntity(
    @PrimaryKey
    val id: String,
    val word: String,
    val cefr: String, // "A1", "A2", "B1", "B2", "C1", "C2"
    val partOfSpeech: String, // "noun", "verb", "adjective", "adverb", "phrase"
    val ipaUs: String,
    val ipaUk: String,
    val khmer: String,
    val simpleMeaning: String,
    val advancedMeaning: String,
    val khmerExplanation: String,
    val simpleExample: String,
    val intermediateExample: String,
    val advancedExample: String,
    val academicExample: String,
    val scholarshipExample: String,
    val khmerExample: String,
    val synonyms: String, // comma-separated
    val antonyms: String, // comma-separated
    val wordFamily: String,
    val collocations: String,
    val ielts: Boolean = false,
    val toefl: Boolean = false,
    val scholarship: Boolean = false,
    val progressionGroup: String = "", // e.g. "help_progression"
    val progressionOrder: Int = 0,    // 1 for A1, 2 for A2, 3 for B1, etc.
    val category: String = "General", // "Scholarship", "IELTS", "TOEFL", "Academic", "Daily Routine", etc.
    val usPronounceGuide: String = "", // e.g. "SKED-jool"
    val ukPronounceGuide: String = "", // e.g. "SHED-yool"
    
    // Learning & Spaced Repetition (SRS) fields
    val status: String = "NEW", // "NEW", "LEARNING", "WEAK", "MASTERED"
    val srsLevel: Int = 0, // 0 = 0d, 1 = 1d, 2 = 3d, 3 = 7d, 4 = 14d, 5 = 30d
    val nextReviewTimestamp: Long = 0L,
    val correctCount: Int = 0,
    val incorrectCount: Int = 0,
    val lastPracticedTimestamp: Long = 0L,
    val isFavorite: Boolean = false
)
