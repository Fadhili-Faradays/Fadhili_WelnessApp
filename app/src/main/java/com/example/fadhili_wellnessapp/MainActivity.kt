package com.example.fadhili_wellnessapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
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
    private var myInterstitialAd : InterstitialAd? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom)
            insets
        }

//        code comes here

//        initialise mobile ads


        MobileAds.initialize(applicationContext)
//        call function to load interstitial ad
        loadInterstitialAd()

//        variable for the view to show ad

        val adView : AdView = findViewById(R.id.adview1)

        val adRequest = AdRequest.Builder().build()

        adView.loadAd(adRequest)


        val healthy_recipes_btn: Button= findViewById(R.id.healthy_recipes)

        healthy_recipes_btn.setOnClickListener {
            val intent = Intent(applicationContext, HealthyRecipesActivity::class.java)
            startActivity(intent)

            showInterstitialAd()
        }
//        end of healthy_recipes_btn
        val nutrition_advice_btn: Button=findViewById(R.id.nutrition_advice)

        nutrition_advice_btn.setOnClickListener {
            val intent = Intent(applicationContext, NutritionAdviceActivity::class.java)
            startActivity(intent)
        }
//        end of nutrition_advice_btn
        val contact_us_btn: Button=findViewById(R.id.contact_us)

        contact_us_btn.setOnClickListener {
            val intent = Intent(applicationContext, ContactUsActivity::class.java)
            startActivity(intent)
        }
//        rnd of contact_us_btn
        val meditationBtn : Button = findViewById(R.id.meditation)
        meditationBtn.setOnClickListener{
            val intent = Intent(applicationContext, MeditationActivity::class.java)
            startActivity(intent)
        }
//        end of meditationBtn
        val hydration_alert_btn : Button = findViewById(R.id.hydration_alert)
        hydration_alert_btn.setOnClickListener{
            val intent = Intent(applicationContext, HydrationAlertActivity::class.java)
            startActivity(intent)
        }
//        end of hydration_alert_btn
        val start_exercise_btn : Button = findViewById(R.id.start_exercise)
        start_exercise_btn.setOnClickListener{
            val intent = Intent(applicationContext, StartExerciseActivity::class.java)
            startActivity(intent)
        }
//        end of start_exercise_btn
        val daily_motivation_btn : Button = findViewById(R.id.daily_motivation)
        daily_motivation_btn.setOnClickListener{
            val intent = Intent(applicationContext, DailyMotivationActivity::class.java)
            startActivity(intent)

        }
//        end of daily_motivation_btn
        val weekly_goals_btn : Button = findViewById(R.id.weekly_goals)
        weekly_goals_btn.setOnClickListener{
            val intent = Intent(applicationContext, WeeklyGoalsActivity::class.java)
            startActivity(intent)

        }

        val check_progress_btn : Button = findViewById(R.id.check_progress)
        check_progress_btn.setOnClickListener{
            val intent = Intent(applicationContext, CheckProgressActivity::class.java)
            startActivity(intent)
        }

        val sign_in_btn : Button = findViewById(R.id.sign_in)
        sign_in_btn.setOnClickListener{
            val intent = Intent(applicationContext, SignInActivity::class.java)
            startActivity(intent)
        }
        val sign_up_btn : Button = findViewById(R.id.sign_up)
        sign_up_btn.setOnClickListener{
            val intent = Intent(applicationContext, SignUpActivity::class.java)
            startActivity(intent)
        }

        val our_services_btn : Button = findViewById(R.id.services)
        our_services_btn.setOnClickListener{
            val intent = Intent(applicationContext, OurServicesActivity::class.java)
            startActivity(intent)
        }

        val about_us_btn : Button = findViewById(R.id.about)
        about_us_btn.setOnClickListener{
            val intent = Intent(applicationContext, AboutUsActivity::class.java)
            startActivity(intent)
        }
    }

//    function to load intersitial add
    fun loadInterstitialAd(){
//    request ad from admob  server
        val adRequest = AdRequest.Builder().build()

    InterstitialAd.load(
        this,
        "ca-app-pub-3940256099942544/1033173712",
        adRequest,
        object : InterstitialAdLoadCallback() {
            override fun onAdLoaded(ad: InterstitialAd) {
                myInterstitialAd = ad
            }

            override fun onAdFailedToLoad(error: LoadAdError) {
                myInterstitialAd = null
            }
        }


    )
    }

    fun  showInterstitialAd(){
        if (myInterstitialAd != null){
            myInterstitialAd?.show(this)
        }else{
            Toast.makeText(this,"Ad not Loaded", Toast.LENGTH_SHORT).show()
        }

    }
}