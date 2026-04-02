package com.gavi.farasi_wellnessapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Meditation : AppCompatActivity() { // is an object that creates main screen
    override fun onCreate(savedInstanceState: Bundle?) { // runs when the app starts
        // override fun - used to modifies characters
        // savedInstanceState: allows AppCompatActivity to run first then follows the updates
        super.onCreate(savedInstanceState) // super - calls onCreate
        enableEdgeToEdge() // allows app to use fullscreen, even behind status bar
        setContentView(R.layout.activity_meditation) // connects Kotlin code with xml layout
        // setContentView
        // R - resource
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        } // ViewCompat... - makes sure everything fits in your app
    }
}