package com.example

import android.app.Application
import com.example.audio.AudioService
import com.example.data.local.AppDatabase
import com.example.data.remote.GeminiTutorService

class EnglishMasteryApp : Application() {
    lateinit var database: AppDatabase
        private set

    lateinit var audioService: AudioService
        private set

    lateinit var geminiTutorService: GeminiTutorService
        private set

    override fun onCreate() {
        super.onCreate()
        database = AppDatabase.getInstance(this)
        audioService = AudioService(this)
        geminiTutorService = GeminiTutorService()
    }

    override fun onTerminate() {
        super.onTerminate()
        audioService.shutdown()
    }
}
