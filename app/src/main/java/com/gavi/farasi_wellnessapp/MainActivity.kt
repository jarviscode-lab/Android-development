package com.gavi.farasi_wellnessapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds

import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

// main activity - your app screen
class MainActivity : AppCompatActivity() { // is an object that creates main screen

//    declare a variable to store our interstitial ad

    private var mInterstitialAd: InterstitialAd?=null

    override fun onCreate(savedInstanceState: Bundle?) {  // onCreate - runs when the app starts
        // override fun - used to modifies characters
        // savedInstanceState: allows AppCompatActivity to run first then follows the updates
        super.onCreate(savedInstanceState) // super - calls onCreate
        enableEdgeToEdge()   // allows app to use fullscreen, even behind status bar
        setContentView(R.layout.activity_main)  // connects Kotlin code with XML layout
        // setContentView
        // R - resource


//        implementation of the Banner Ad
        MobileAds.initialize(this)
        val adView = findViewById<AdView>(R.id.adView)
        val adRequest = AdRequest.Builder().build()
        adView.loadAd(adRequest)


//        call the function to load the ad
        loadInterstitialAd()



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }  // ViewCompat... - makes sure everything fits in your app

//        finding the IDS from the layout
//        create a variable to store the buttons
//         recipe intent
        val recipes=findViewById<Button>(R.id.recipes)

//        calling the set onClick listener - function used to make the button to be clicakble

        recipes.setOnClickListener {
//            set your intent
//            applicationContext - shows directions to and from your app
            val recipesIntent=Intent(applicationContext,HealthyRecipes::class.java)

            startActivity(recipesIntent)
            showInterstitialAd()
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

//        Start exercise intent
        val exercise=findViewById<Button>(R.id.exercise)

        exercise.setOnClickListener {
            val exerciseIntent= Intent(applicationContext, StartExercise::class.java)

            startActivity((exerciseIntent))
        }
//      check progress intent
        val progress=findViewById<Button>(R.id.progress)

        progress.setOnClickListener {

            val progressIntent= Intent(applicationContext, CheckProgress::class.java)

            startActivity(progressIntent)
        }

//        weekly goals
        val goals=findViewById<Button>(R.id.goals)

        goals.setOnClickListener {
            val goalsIntent= Intent(applicationContext, WeeklyGoals::class.java)

            startActivity(goalsIntent)
        }

//        daily motivation
        val motivation=findViewById<Button>(R.id.motivation)

        motivation.setOnClickListener {
            val  motivationIntent= Intent(applicationContext, DailyMotivation::class.java)

            startActivity(motivationIntent)
        }

//        hydration intent
        val hydration=findViewById<Button>(R.id.hydration)

        hydration.setOnClickListener {
            val hydrationIntent= Intent(applicationContext, HydrationAlert::class.java)

            startActivity(hydrationIntent)
        }

    }


    fun loadInterstitialAd() {
        val adRequest = AdRequest.Builder().build()

        InterstitialAd.load(
            this,
            "ca-app-pub-3940256099942544/1033173712", // Test ID
            adRequest,
            object : InterstitialAdLoadCallback() {

                override fun onAdLoaded(ad: InterstitialAd) {
                    mInterstitialAd = ad
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    mInterstitialAd = null
                }
            }
        )
    }
    //Show Interstitial ad
    fun showInterstitialAd() {
        if (mInterstitialAd != null) {
            mInterstitialAd?.show(this)
        }
    }


}