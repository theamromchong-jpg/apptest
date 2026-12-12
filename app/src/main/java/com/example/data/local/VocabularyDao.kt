package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.data.model.VocabularyEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface VocabularyDao {
    @Query("SELECT COUNT(*) FROM vocabulary")
    fun getTotalCountFlow(): Flow<Int>

    @Query("SELECT COUNT(*) FROM vocabulary")
    suspend fun getTotalCount(): Int

    @Query("SELECT COUNT(DISTINCT LOWER(TRIM(word))) FROM vocabulary")
    suspend fun getUniqueWordCount(): Int

    @Query("SELECT COUNT(*) FROM vocabulary WHERE status = 'MASTERED'")
    fun getMasteredCountFlow(): Flow<Int>

    @Query("SELECT COUNT(*) FROM vocabulary WHERE status != 'NEW'")
    fun getLearnedCountFlow(): Flow<Int>

    @Query("SELECT COUNT(*) FROM vocabulary WHERE status = 'WEAK'")
    fun getWeakCountFlow(): Flow<Int>

    @Query("SELECT COUNT(*) FROM vocabulary WHERE cefr = :cefr")
    fun getCountByCefrFlow(cefr: String): Flow<Int>

    @Query("SELECT COUNT(*) FROM vocabulary WHERE cefr = :cefr AND status = 'MASTERED'")
    fun getMasteredCountByCefrFlow(cefr: String): Flow<Int>

    @Query("SELECT * FROM vocabulary ORDER BY cefr ASC, word ASC")
    fun getAllVocabularyFlow(): Flow<List<VocabularyEntity>>

    @Query("SELECT * FROM vocabulary ORDER BY id ASC")
    suspend fun getAllWordsList(): List<VocabularyEntity>

    @Query("SELECT word FROM vocabulary")
    suspend fun getAllWordsRaw(): List<String>

    @Query("SELECT * FROM vocabulary WHERE id = :id LIMIT 1")
    suspend fun getWordById(id: String): VocabularyEntity?

    @Query("SELECT * FROM vocabulary WHERE LOWER(TRIM(word)) = LOWER(TRIM(:word)) LIMIT 1")
    suspend fun getWordByName(word: String): VocabularyEntity?

    @Query("SELECT * FROM vocabulary WHERE cefr = :cefr ORDER BY word ASC")
    fun getVocabularyByCefr(cefr: String): Flow<List<VocabularyEntity>>

    @Query("SELECT * FROM vocabulary WHERE progressionGroup = :groupName ORDER BY progressionOrder ASC")
    fun getProgressionGroup(groupName: String): Flow<List<VocabularyEntity>>

    @Query("SELECT DISTINCT progressionGroup FROM vocabulary WHERE progressionGroup != '' ORDER BY progressionGroup ASC")
    fun getAllProgressionGroups(): Flow<List<String>>

    @Query("SELECT * FROM vocabulary WHERE scholarship = 1 ORDER BY word ASC")
    fun getScholarshipVocabulary(): Flow<List<VocabularyEntity>>

    @Query("SELECT * FROM vocabulary WHERE ielts = 1 ORDER BY word ASC")
    fun getIeltsVocabulary(): Flow<List<VocabularyEntity>>

    @Query("SELECT * FROM vocabulary WHERE toefl = 1 ORDER BY word ASC")
    fun getToeflVocabulary(): Flow<List<VocabularyEntity>>

    @Query("SELECT * FROM vocabulary WHERE status = 'WEAK' ORDER BY lastPracticedTimestamp DESC")
    fun getWeakWords(): Flow<List<VocabularyEntity>>

    @Query("SELECT * FROM vocabulary WHERE status = 'MASTERED' ORDER BY lastPracticedTimestamp DESC")
    fun getMasteredWords(): Flow<List<VocabularyEntity>>

    @Query("SELECT * FROM vocabulary WHERE nextReviewTimestamp > 0 AND nextReviewTimestamp <= :currentTimestamp ORDER BY nextReviewTimestamp ASC")
    fun getDueForReview(currentTimestamp: Long): Flow<List<VocabularyEntity>>

    @Query("""
        SELECT * FROM vocabulary 
        WHERE word LIKE '%' || :query || '%' 
           OR khmer LIKE '%' || :query || '%' 
           OR simpleMeaning LIKE '%' || :query || '%'
           OR category LIKE '%' || :query || '%'
        ORDER BY word ASC
    """)
    fun searchVocabulary(query: String): Flow<List<VocabularyEntity>>

    @Query("SELECT * FROM vocabulary WHERE cefr = :cefr ORDER BY RANDOM() LIMIT :limit")
    suspend fun getRandomWordsByCefr(cefr: String, limit: Int): List<VocabularyEntity>

    @Query("SELECT * FROM vocabulary ORDER BY RANDOM() LIMIT :limit")
    suspend fun getRandomWords(limit: Int): List<VocabularyEntity>

    @Query("SELECT * FROM vocabulary ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomWord(): VocabularyEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(words: List<VocabularyEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(word: VocabularyEntity)

    @Update
    suspend fun update(word: VocabularyEntity)

    @Query("DELETE FROM vocabulary WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("DELETE FROM vocabulary WHERE id IN (:ids)")
    suspend fun deleteByIds(ids: List<String>)

    @Query("SELECT * FROM vocabulary WHERE status != 'MASTERED' ORDER BY id ASC LIMIT :limit")
    suspend fun getUnmasteredWords(limit: Int): List<VocabularyEntity>

    @Query("UPDATE vocabulary SET status = :status, srsLevel = :srsLevel, nextReviewTimestamp = :nextReview, correctCount = correctCount + 1, lastPracticedTimestamp = :now WHERE id = :id")
    suspend fun markCorrect(id: String, status: String, srsLevel: Int, nextReview: Long, now: Long)

    @Query("UPDATE vocabulary SET status = 'WEAK', srsLevel = 0, nextReviewTimestamp = :nextReview, incorrectCount = incorrectCount + 1, lastPracticedTimestamp = :now WHERE id = :id")
    suspend fun markIncorrect(id: String, nextReview: Long, now: Long)

    @Query("UPDATE vocabulary SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun toggleFavorite(id: String, isFavorite: Boolean)

    @Query("UPDATE vocabulary SET status = 'NEW', srsLevel = 0, nextReviewTimestamp = 0, correctCount = 0, incorrectCount = 0, lastPracticedTimestamp = 0")
    suspend fun resetAllProgress()

    /**
     * Strict Database Guard & Cleanup:
     * 1. Removes case/space duplicates.
     * 2. Trims excess records if count > maxCapacity (20,481).
     */
    @Transaction
    suspend fun enforceCapacityAndCleanup(maxCapacity: Int = 20481): Int {
        val all = getAllWordsList()
        val seenWords = mutableSetOf<String>()
        val idsToDelete = mutableListOf<String>()
        val validRecords = mutableListOf<VocabularyEntity>()

        for (item in all) {
            val normalized = item.word.lowercase().trim().replace(Regex("\\s+"), " ")
            if (seenWords.contains(normalized)) {
                // Duplicate entry: mark for deletion
                idsToDelete.add(item.id)
            } else {
                seenWords.add(normalized)
                validRecords.add(item)
            }
        }

        // If unique records still exceed maxCapacity (e.g. 24,026), remove excess records
        if (validRecords.size > maxCapacity) {
            val excess = validRecords.subList(maxCapacity, validRecords.size)
            excess.forEach { idsToDelete.add(it.id) }
        }

        if (idsToDelete.isNotEmpty()) {
            // Delete in batches of 500
            idsToDelete.chunked(500).forEach { batch ->
                deleteByIds(batch)
            }
        }

        return getTotalCount()
    }

    /**
     * Safe Import Function:
     * - Normalizes words (lowercase, trim, remove redundant whitespace).
     * - Discards duplicates of existing words and within the batch.
     * - Strictly limits insert count to remaining capacity (20,481 - currentCount).
     */
    @Transaction
    suspend fun safeInsertUniqueWords(
        newWords: List<VocabularyEntity>,
        maxCapacity: Int = 20481
    ): Int {
        val currentCount = getTotalCount()
        if (currentCount >= maxCapacity) {
            return 0
        }

        val remainingCapacity = maxCapacity - currentCount
        val existingWords = getAllWordsRaw().map { it.lowercase().trim().replace(Regex("\\s+"), " ") }.toSet()

        val normalizedToInsert = mutableListOf<VocabularyEntity>()
        val seenInBatch = mutableSetOf<String>()

        for (candidate in newWords) {
            val normalized = candidate.word.lowercase().trim().replace(Regex("\\s+"), " ")
            if (normalized.isNotBlank() && !existingWords.contains(normalized) && !seenInBatch.contains(normalized)) {
                seenInBatch.add(normalized)
                normalizedToInsert.add(candidate.copy(word = normalized))
                if (normalizedToInsert.size >= remainingCapacity) {
                    break
                }
            }
        }

        if (normalizedToInsert.isNotEmpty()) {
            insertAll(normalizedToInsert)
        }

        return normalizedToInsert.size
    }
}
