package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.data.model.UserProfile
import com.example.data.model.VocabularyEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [VocabularyEntity::class, UserProfile::class],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun vocabularyDao(): VocabularyDao
    abstract fun userProfileDao(): UserProfileDao

    companion object {
        const val MAX_VOCABULARY_CAPACITY = 20481

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "english_mastery.db"
                )
                .fallbackToDestructiveMigration(dropAllTables = true)
                .addCallback(object : Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        CoroutineScope(Dispatchers.IO).launch {
                            val database = getInstance(context)
                            // Initialize default user profile
                            database.userProfileDao().insertProfile(UserProfile())
                            // Prepopulate rich authentic starter vocabulary
                            database.vocabularyDao().insertAll(PreloadedVocabularyData.getInitialVocabulary())
                            // Ensure strict capacity and clean state
                            database.vocabularyDao().enforceCapacityAndCleanup(MAX_VOCABULARY_CAPACITY)
                        }
                    }

                    override fun onOpen(db: SupportSQLiteDatabase) {
                        super.onOpen(db)
                        // On every DB open, verify that capacity never exceeds 20,481 and no duplicates exist
                        CoroutineScope(Dispatchers.IO).launch {
                            val database = getInstance(context)
                            database.vocabularyDao().enforceCapacityAndCleanup(MAX_VOCABULARY_CAPACITY)
                        }
                    }
                })
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
