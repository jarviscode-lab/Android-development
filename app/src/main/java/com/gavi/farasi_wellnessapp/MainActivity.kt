package com.gavi.farasi_wellnessapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// main activity - your app screen
class MainActivity : AppCompatActivity() {  // is an object that creates main screen
    override fun onCreate(savedInstanceState: Bundle?) {  // onCreate - runs when the app starts
        // override fun - used to modifies characters
        // savedInstanceState: allows AppCompatActivity to run first then follows the updates
        super.onCreate(savedInstanceState) // super - calls onCreate
        enableEdgeToEdge()   // allows app to use fullscreen, even behind status bar
        setContentView(R.layout.activity_main)  // connects Kotlin code with xml layout
        // setContentView
        // R - resource
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }  // ViewCompat... - makes sure everything fits in your app

//        finding the IDS from the layout
//        create a variable to store the buttons

        val recipes=findViewById<Button>(R.id.recipes)

//        calling the set onClick listener - function used to make the button to be clicakble

        recipes.setOnClickListener {
//            set your intent
//            applicationContext - shows directions to and from your app
            val recipesIntent=Intent(applicationContext,HealthyRecipes::class.java)

            startActivity(recipesIntent)
        }

//        Nutrition Intent

        val nutrition=findViewById<Button>(R.id.nutrition)

        nutrition.setOnClickListener {

            val nutritionIntent= Intent(applicationContext, NutritionAdvice::class.java)

            startActivity(nutritionIntent)

        }

//        Meditation Intent

        val meditation=findViewById<Button>(R.id.meditation)

        meditation.setOnClickListener {

            val meditationIntent= Intent(applicationContext, Meditation::class.java)

            startActivity(meditationIntent)

        }


    }
}