package com.devzone.workoutapp

import android.app.Application

class WorkOutApp : Application() {
    val db: HistoryDatabase by lazy {
        HistoryDatabase.getDatabase(this)
    }
}