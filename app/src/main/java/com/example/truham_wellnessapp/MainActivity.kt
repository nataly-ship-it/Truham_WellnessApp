package com.example.truham_wellnessapp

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

class MainActivity : AppCompatActivity() {

//    creating a variable to store the interstitial ad and it should begin when empty
    private var mInterstitialAd: InterstitialAd? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        MobileAds.initialize(this)
        val adView = findViewById<AdView>(R.id.adview)
        val adRequest = AdRequest.Builder().build()
        adView.loadAd(adRequest)

//        loading the interstitial ad
        loadInterstitialAd()



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        adding functionality for healthy recipes button
        val healthy_recipes = findViewById<Button>(R.id.recipes)
        healthy_recipes.setOnClickListener{
            val intent = Intent(applicationContext, HealthyRecipes::class.java)
            startActivity(intent)

            showInterstitialAd()
        }

        val nutrition_advice = findViewById<Button>(R.id.advice)
        nutrition_advice.setOnClickListener {
            val intent = Intent(applicationContext, NutritionAdvice::class.java)
            startActivity(intent)
        }

        val meditation = findViewById<Button>(R.id.meditation)
        meditation.setOnClickListener {
            val intent = Intent(applicationContext, Meditation::class.java)
            startActivity(intent)
        }

        val hydration_alert = findViewById<Button>(R.id.hydration)
        hydration_alert.setOnClickListener {
            val intent = Intent(applicationContext, HydrationAlert::class.java)
            startActivity(intent)
        }

        val start_exercise = findViewById<Button>(R.id.exercise)
        start_exercise.setOnClickListener {
            val intent = Intent(applicationContext, StartExercise::class.java)
            startActivity(intent)
        }

        val daily_motivation = findViewById<Button>(R.id.motivation)
        daily_motivation.setOnClickListener {
            val intent = Intent(applicationContext, DailyMotivation::class.java)
            startActivity(intent)
        }

        val weekly_goals = findViewById<Button>(R.id.goals)
        weekly_goals.setOnClickListener {
            val intent = Intent(applicationContext, WeeklyGoals::class.java)
            startActivity(intent)
        }

        val check_progress = findViewById<Button>(R.id.check_progress)
        check_progress.setOnClickListener {
            val intent = Intent(applicationContext, CheckProgress::class.java)
            startActivity(intent)
        }
    }
//    function to request google for an interstitial ad
    fun loadInterstitialAd() {
        val adRequest = AdRequest.Builder().build()
    InterstitialAd.load(
        this,
        "ca-app-pub-3940256099942544/1033173712",
        adRequest,
        object : InterstitialAdLoadCallback(){
            override fun onAdLoaded(ad: InterstitialAd) {
                mInterstitialAd = ad
            }

            override fun onAdFailedToLoad(error: LoadAdError) {
              mInterstitialAd = null
            }
        }
    )
}
//    function to check if the ad is already running preventing another one from running
fun showInterstitialAd(){
    if (mInterstitialAd != null) {
        mInterstitialAd?.show(this)
    }
}

}