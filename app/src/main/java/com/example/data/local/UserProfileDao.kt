package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.UserProfile
import kotlinx.coroutines.flow.Flow

@Dao
interface UserProfileDao {
    @Query("SELECT * FROM user_profile WHERE id = :id LIMIT 1")
    fun getUserProfileFlow(id: String = "local_user_01"): Flow<UserProfile?>

    @Query("SELECT * FROM user_profile WHERE id = :id LIMIT 1")
    suspend fun getUserProfile(id: String = "local_user_01"): UserProfile?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProfile(profile: UserProfile)

    @Update
    suspend fun updateProfile(profile: UserProfile)

    @Query("UPDATE user_profile SET xp = xp + :gainedXp, level = (xp + :gainedXp) / 400 + 1, weeklyScore = weeklyScore + :gainedXp WHERE id = :id")
    suspend fun addXp(gainedXp: Int, id: String = "local_user_01")

    @Query("UPDATE user_profile SET todayWordsLearned = todayWordsLearned + 1, totalWordsLearned = totalWordsLearned + 1, missionWordsLearned = missionWordsLearned + 1 WHERE id = :id")
    suspend fun incrementWordsLearned(id: String = "local_user_01")

    @Query("UPDATE user_profile SET missionQuestionsDone = missionQuestionsDone + 1 WHERE id = :id")
    suspend fun incrementQuestionsDone(id: String = "local_user_01")

    @Query("UPDATE user_profile SET missionPronunciations = missionPronunciations + 1 WHERE id = :id")
    suspend fun incrementPronunciationsDone(id: String = "local_user_01")

    @Query("UPDATE user_profile SET missionSentenceChallenge = 1 WHERE id = :id")
    suspend fun completeSentenceChallenge(id: String = "local_user_01")

    @Query("UPDATE user_profile SET missionClaimed = 1, xp = xp + 150 WHERE id = :id")
    suspend fun claimDailyMission(id: String = "local_user_01")

    @Query("UPDATE user_profile SET missionClaimed = 1, xp = xp + :xpGained, level = (xp + :xpGained) / 400 + 1, weeklyScore = weeklyScore + :xpGained WHERE id = :id AND missionClaimed = 0")
    suspend fun claimDailyMissionWithXp(xpGained: Int = 150, id: String = "local_user_01"): Int

    @Query("UPDATE user_profile SET preferredAccent = :accent WHERE id = :id")
    suspend fun setPreferredAccent(accent: String, id: String = "local_user_01")

    @Query("UPDATE user_profile SET appLanguage = :lang WHERE id = :id")
    suspend fun setAppLanguage(lang: String, id: String = "local_user_01")

    @Query("UPDATE user_profile SET xp = 0, level = 1, streakDays = 0, todayWordsLearned = 0, totalWordsLearned = 0, totalWordsMastered = 0, weeklyScore = 0, missionWordsLearned = 0, missionQuestionsDone = 0, missionPronunciations = 0, missionSentenceChallenge = 0, missionClaimed = 0 WHERE id = :id")
    suspend fun resetLearningProgress(id: String = "local_user_01")

    @Query("DELETE FROM user_profile WHERE id = :id")
    suspend fun deleteProfileData(id: String = "local_user_01")
}
