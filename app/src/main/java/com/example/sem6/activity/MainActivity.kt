package com.example.sem6.activity

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.viewpager.widget.ViewPager
import com.example.sem6.R
import com.example.sem6.dataclass.imageadpater
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.FirebaseDatabase
import java.util.*

class MainActivity : AppCompatActivity() {
    private lateinit var signup : Button
    private lateinit var navlog_pg : TextView
    private lateinit var auth : FirebaseAuth
    private lateinit var database : FirebaseDatabase
    private lateinit var viewPager: ViewPager
    private lateinit var imagePagerAdapter: imageadpater
    private val imageUrls = listOf(
        R.drawable.poster1,
        R.drawable.poster2,
        R.drawable.poster4,
        R.drawable.poster3,


        // Add more image URLs as needed
    )
    public override fun onStart() {
        super.onStart()
        // Check if user is signed in (non-null) and update UI accordingly.
        val currentUser = auth.currentUser
        updateUI(currentUser)
    }

    private fun updateUI(currentUser: FirebaseUser?) {
        if (currentUser!=null){
            val intent = Intent(this, Homescreen::class.java)
            startActivity(intent)
            finish()
        }


    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen()
        setContentView(R.layout.activity_main)
        signup = findViewById(R.id.singup)
        navlog_pg = findViewById(R.id.nav_loginp)
        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()
        viewPager = findViewById(R.id.viewPagarer2)
        imagePagerAdapter = imageadpater(this, imageUrls)
        viewPager.adapter = imagePagerAdapter

        val timer = Timer()
        timer.scheduleAtFixedRate(object : TimerTask() {
            override fun run() {
                runOnUiThread {
                    if (viewPager.currentItem < imageUrls.size - 1) {
                        viewPager.currentItem = viewPager.currentItem + 1
                    } else {
                        viewPager.currentItem = 0
                    }
                }
            }
        }, 0, 5000)
        signup.setOnClickListener {
            var intent = Intent(this, Registerpage::class.java)
            startActivity(intent)
            finish()
        }

        navlog_pg.setOnClickListener {
            var intent = Intent(this, loginuser::class.java)
            startActivity(intent)
            finish()
        }
    }
}