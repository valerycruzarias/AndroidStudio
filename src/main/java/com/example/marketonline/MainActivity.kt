package com.example.marketonline

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Aquí cargas el layout que hiciste en XML
        setContentView(R.layout.activity_login)
    }
}
