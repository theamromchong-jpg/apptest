package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfile(
    @PrimaryKey
    val id: String = "local_user_01",
    val email: String = "theam.romchong@gmail.com",
    val name: String = "Romchong Theam",
    val username: String = "romchong",
    val avatarId: String = "👨‍🎓",
    val country: String = "Cambodia",
    val countryFlag: String = "🇰🇭",
    val currentCefr: String = "B1",
    val targetCefr: String = "C1",
    val ieltsTarget: String = "7.5",
    val toeflTarget: String = "100",
    val scholarshipGoal: String = "Fulbright / Chevening Scholarship",
    val preferredAccent: String = "US", // "US" or "UK" only
    val appLanguage: String = "EN", // "EN" or "KM"
    val dailyGoalWords: Int = 20,
    val dailyQuizGoal: Int = 10,
    val todayWordsLearned: Int = 16,
    val totalWordsLearned: Int = 85,
    val totalWordsMastered: Int = 42,
    val streakDays: Int = 7,
    val lastActiveDate: String = "2026-08-22",
    val xp: Int = 8420,
    val level: Int = 24,
    val globalRank: Int = 14,
    val countryRank: Int = 3,
    val weeklyScore: Int = 12450,
    
    // Audio Preferences
    val autoPlayWord: Boolean = false,
    val autoPlayExample: Boolean = false,
    
    // Additional Learning & Goal Preferences
    val studyAbroadDestination: String = "United States",
    val academicInterest: String = "Computer Science",
    
    // Notification Preferences
    val notifDailyReminder: Boolean = true,
    val notifDailyTime: String = "20:00",
    val notifStreakReminder: Boolean = true,
    val notifMissionReminder: Boolean = true,
    val notifCompetitionReminder: Boolean = true,
    val notifScholarshipReminder: Boolean = true,
    
    // Privacy Preferences
    val privacyLeaderboardVisibility: String = "Public", // "Public", "Friends only", "Private"
    val privacyShowCountry: Boolean = true,
    val privacyShowUsername: Boolean = true,
    val privacyShowAvatar: Boolean = true,
    
    // Daily Mission Progress
    val missionWordsLearned: Int = 10,
    val missionQuestionsDone: Int = 10,
    val missionPronunciations: Int = 5,
    val missionSentenceChallenge: Boolean = false,
    val missionClaimed: Boolean = false,
    
    val isOnboarded: Boolean = true
)

data class Badge(
    val id: String,
    val title: String,
    val titleKhmer: String,
    val description: String,
    val descriptionKhmer: String,
    val iconEmoji: String,
    val category: String, // "STREAK", "WORDS", "CEFR", "SPECIAL"
    val isUnlocked: Boolean = false,
    val unlockedDate: String = "",
    val requirementText: String = ""
)

data class Certificate(
    val id: String,
    val certificateId: String,
    val studentName: String,
    val title: String,
    val titleKhmer: String,
    val levelCode: String, // "A1", "A2", "B1", "B2", "C1", "C2", "SCHOLARSHIP", "IELTS", "TOEFL", "ALL_MASTER"
    val wordsMastered: Int,
    val assessmentScore: Int,
    val issueDate: String,
    val issuer: String = "English Mastery Global Academy",
    val isUnlocked: Boolean = false
)

data class LeaderboardUser(
    val rank: Int,
    val name: String,
    val country: String,
    val countryFlag: String,
    val avatarEmoji: String,
    val level: Int,
    val xp: Int,
    val weeklyScore: Int,
    val isCurrentUser: Boolean = false
)

data class CountryLeaderboard(
    val rank: Int,
    val countryName: String,
    val countryFlag: String,
    val activeLearners: Int,
    val totalXp: Long,
    val avgWeeklyScore: Int
)

data class FriendItem(
    val id: String,
    val name: String,
    val avatarEmoji: String,
    val countryFlag: String,
    val level: Int,
    val xp: Int,
    val streak: Int,
    val status: String // "Online", "Studying B2", "In Quiz"
)
