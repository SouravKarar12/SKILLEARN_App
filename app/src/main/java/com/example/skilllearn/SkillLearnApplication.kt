package com.example.skilllearn

import android.app.Application
import com.example.skilllearn.data.local.AppDatabase

class SkillLearnApplication : Application() {
            // Lazy initialization of Database
            val database by lazy { AppDatabase.getDatabase(this) }
}
