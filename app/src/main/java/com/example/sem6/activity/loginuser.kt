package com.example.sem6.activity

import android.annotation.SuppressLint
import android.content.Intent
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.*
import com.example.sem6.R
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.FirebaseDatabase

class loginuser : AppCompatActivity() {
    private lateinit var username : TextInputEditText
    private lateinit var passowrd : TextInputEditText
    private lateinit var login : Button
    private lateinit var sf : SharedPreferences
    private lateinit var editor : SharedPreferences.Editor
    private lateinit var nav_sign : TextView
    private lateinit var auth : FirebaseAuth
    private lateinit var database : FirebaseDatabase
    private val emailvalid = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+"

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

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_loginuser)
        username = findViewById(R.id.user_email)
        passowrd = findViewById(R.id.user_password)
        login = findViewById(R.id.btn_login)
        sf=getSharedPreferences("Login", MODE_PRIVATE)
        editor=sf.edit()
        nav_sign = findViewById(R.id.nav_signuppg)
        val nav_forgot = findViewById<TextView>(R.id.nav_forgotpassword)
        auth = FirebaseAuth.getInstance()





        login.setOnClickListener {
            val email = username.text.toString()
            val pin = passowrd.text.toString()

            if (email.isEmpty()||pin.isEmpty()){
                if (email.isEmpty()){
                    username.error ="User name is empty"
                }
                if (pin.isEmpty()){
                    passowrd.error ="Password  is empty"
                }
            }else if (!email.matches(emailvalid.toRegex())){
                username.error = "Enter Valid Email Address"
            }else{
                auth.signInWithEmailAndPassword(email,pin).addOnCompleteListener {
                    if(it.isSuccessful){
                        Toast.makeText(this, "Login !!", Toast.LENGTH_SHORT).show()
                        val intent = Intent(this, MainActivity::class.java)
                        startActivity(intent)
                        finish()
                    }else{
                        Toast.makeText(this, "Email or Password is Incorrect,Try Again!", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }

        nav_sign.setOnClickListener {
            var intent = Intent(this, Registerpage::class.java)
            startActivity(intent)
            finish()
        }
        nav_forgot.setOnClickListener {
            var intent = Intent(this,forgotpassword::class.java)
            startActivity(intent)
            finish()
        }



    }



    override fun onPause() {
        super.onPause()
        Log.i("Mytag","App is Pause")
        val user = username.text.toString()

        editor.apply {
            putString("user",user)
            commit()
        }
    }

    override fun onResume() {
        super.onResume()
        Log.i("Mytag","App is Resume")
        var user = sf.getString("user", String.toString())

        if (user!=String()){
            username.setText(user.toString())
        }

    }
}