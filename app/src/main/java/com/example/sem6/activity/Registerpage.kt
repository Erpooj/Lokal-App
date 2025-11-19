package com.example.sem6.activity

import android.content.ContentValues.TAG
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.sem6.R
import com.example.sem6.dataclass.Users
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.FirebaseDatabase
import kotlin.math.log


class Registerpage : AppCompatActivity() {
    private lateinit var useremail : TextInputEditText
    private lateinit var passowrd : TextInputEditText
    private lateinit var username : TextInputEditText
    private lateinit var phone : TextInputEditText
    private lateinit var Usertype : RadioGroup
    private lateinit var register : Button
    private lateinit var nav_loginpg : TextView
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
            val intent = Intent(this,Homescreen::class.java)
            startActivity(intent)
            finish()
        }


    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registerpage)
        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()
        useremail = findViewById(R.id.user_resemail)
        passowrd = findViewById(R.id.user_respassword)
        phone = findViewById(R.id.user_rephone)
        Usertype = findViewById(R.id.Selecteddata)
        nav_loginpg = findViewById(R.id.nav_logppg)
        register = findViewById(R.id.btn_register)
        username = findViewById(R.id.user_rename)




        register.setOnClickListener {
            val email = useremail.text.toString()
            val passwrd = passowrd.text.toString()
            val name = username.text.toString()
            val phone = phone.text.toString()
            val selectedRadioButtonId: Int = Usertype.checkedRadioButtonId
            if (selectedRadioButtonId == -1) {
                // Handle error: no user type selected
                Toast.makeText(this, "Please select a user type", Toast.LENGTH_SHORT).show()
            }
            val selectedRadioButton: RadioButton = findViewById(selectedRadioButtonId)
            val UserType :String = selectedRadioButton.text.toString()
            Log.d("Usertype before database","this is the UserTYpe $UserType")


            if (name.isEmpty()||email.isEmpty()||passwrd.isEmpty()){
                if (name.isEmpty()){
                    username.error ="Confirm Your Password"
                }
                if (email.isEmpty()){
                    useremail.error ="User name is empty"
                }
                if (passwrd.isEmpty()){
                    passowrd.error ="Password  is empty"
                }

            }else if (!email.matches(emailvalid.toRegex())){
                useremail.error = "Enter Valid Email Address"
            }else{
                auth.createUserWithEmailAndPassword(email,passwrd).addOnCompleteListener{
                    if(it.isSuccessful){
                        Log.d("Usetype in database","this is the UserTYpe $UserType")
                        val databaseref = database.reference.child("Users").child(UserType).child(auth.currentUser!!.uid).child("Details")
                        val users = Users(email,name,auth.currentUser!!.uid,phone,UserType) // here the data is define in the dataclass
                        databaseref.setValue(users).addOnCompleteListener { // here you can see thet user is put in bracket which means that that user value is put into the database
                            if (it.isSuccessful){
                                Toast.makeText(this, "You are successfully Register", Toast.LENGTH_SHORT).show()
                                val intent = Intent(this, Homescreen::class.java)
                                startActivity(intent)
                                finish()
                            }else{
                                Toast.makeText(this, "Something Went Wrong", Toast.LENGTH_SHORT).show()
                            }
                        }
                    }else{
                        Toast.makeText(this, "Something Went Wrong", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }


        nav_loginpg.setOnClickListener {
            var intent = Intent(this, loginuser::class.java)
            startActivity(intent)
            finish()
        }



    }
}