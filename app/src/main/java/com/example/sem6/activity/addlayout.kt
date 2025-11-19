package com.example.sem6.activity

import android.annotation.SuppressLint
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import com.example.sem6.R
import com.example.sem6.adapterclass.postgandler
import com.example.sem6.adapterclass.reqriementhandler
import com.example.sem6.dataclass.Users
import com.example.sem6.dataclass.serviceproviderposting
import com.example.sem6.dataclass.userposting
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import java.util.*

class addlayout : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var id: FirebaseUser
    private lateinit var database: FirebaseDatabase
    private lateinit var companynamedata: TextInputEditText
    private lateinit var addressdata: TextInputEditText
    private lateinit var fielddata: TextInputEditText
    private lateinit var priceadata: TextInputEditText
    private lateinit var phonedata: TextInputEditText
    private lateinit var submitbtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_addlayout)
        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()
        id = auth.currentUser!!
        if (auth.currentUser == null) {
            val intent = Intent(this, Registerpage::class.java)
            startActivity(intent)
            finish()
        } else {
            companynamedata = findViewById(R.id.user_companyname)
            addressdata = findViewById(R.id.user_address)
            fielddata = findViewById(R.id.user_field)
            priceadata = findViewById(R.id.user_price)
            phonedata = findViewById(R.id.user_phone)
            submitbtn = findViewById(R.id.btn_submit)
            fun generateNoteID(): String {
                val uniqueId = "${System.currentTimeMillis()}${UUID.randomUUID()}"
                return uniqueId
            }
            submitbtn.setOnClickListener {
                    var companyname = companynamedata.text.toString()
                    var addressdata = addressdata.text.toString()
                    var fielddata = fielddata.text.toString()
                    var pricedata = priceadata.text.toString()
                    var phonedata = phonedata.text.toString()
                    var postid = generateNoteID()


                    val databaseReference =
                        database.reference.child("Users").child("Customer").child(id.uid)
                            .child("Details")
                    databaseReference.addListenerForSingleValueEvent(object : ValueEventListener {
                        override fun onDataChange(dataSnapshot: DataSnapshot) {
                            if (dataSnapshot.exists()) {
                                val usertype = dataSnapshot.child("usertype").value.toString()
                                // Now you have the user type, you can proceed accordingly
                                if (usertype == "Customer") {
                                    // User type is "User", perform actions for User
                                    val databaseref =
                                        database.reference.child("Users").child("Customer").child(id.uid)
                                            .child("Requirement").child(postid)
                                    val users = userposting(
                                        companyname,
                                        fielddata,
                                        addressdata,
                                        pricedata,
                                        phonedata,
                                        auth.currentUser!!.uid,
                                        postid
                                    )
                                    databaseref.setValue(users)
                                        .addOnCompleteListener {
                                            if (it.isSuccessful){
                                                Toast.makeText(this@addlayout, "successfully Done", Toast.LENGTH_SHORT).show()
                                                val intent = Intent(this@addlayout, Homescreen::class.java)
                                                startActivity(intent)
                                                finish()
                                            }else{
                                                Toast.makeText(this@addlayout, "Something Went Wrong", Toast.LENGTH_SHORT).show()
                                            }
                                            // Handle completion
                                        }
                                    val databaseref3 =
                                        database.reference.child("Users").child("Requirement").child(postid)

                                    val users3 = userposting(
                                        companyname,
                                        fielddata,
                                        addressdata,
                                        pricedata,
                                        phonedata,
                                        auth.currentUser!!.uid,
                                        postid
                                    )
                                    databaseref3.setValue(users3)
                                        .addOnCompleteListener {

                                            // Handle completion
                                        }
                                }
                            } else {
                                // Handle case when user data doesn't exist or user type is not found
                                val databaseref =
                                    database.reference.child("Users").child("Service Provider")
                                        .child(id.uid).child("Post").child(postid)
                                val users = serviceproviderposting(
                                    companyname,
                                    addressdata,
                                    fielddata,
                                    pricedata,
                                    phonedata,
                                    auth.currentUser!!.uid,
                                    postid
                                )
                                databaseref.setValue(users)
                                    .addOnCompleteListener {
                                        if (it.isSuccessful){
                                            Toast.makeText(this@addlayout, "successfully Done", Toast.LENGTH_SHORT).show()
                                            val intent = Intent(this@addlayout, Homescreen::class.java)
                                            startActivity(intent)
                                            finish()
                                        }else{
                                            Toast.makeText(this@addlayout, "Something Went Wrong", Toast.LENGTH_SHORT).show()
                                        }
                                        // Handle completion
                                    }
                                val databaseref2 =
                                    database.reference.child("Users")
                                        .child("Post").child(postid)
                                val users2 = serviceproviderposting(
                                    companyname,
                                    addressdata,
                                    fielddata,
                                    pricedata,
                                    phonedata,
                                    auth.currentUser!!.uid,
                                    postid
                                )
                                databaseref2.setValue(users2)
                                    .addOnCompleteListener {

                                        // Handle completion
                                    }
                            }
                        }

                        override fun onCancelled(error: DatabaseError) {
                            // Handle potential database error
                            Log.e("addlayout", "Database error: $error")
                            Toast.makeText(this@addlayout, "Database error", Toast.LENGTH_SHORT)
                                .show()
                        }
                    })


//                    if (usertype == "User") {
//                        if (id != null) {
//                            Log.d("Usetype addlayout in database", "this is the UserTYpe $usertype")
//                            val databaseref =
//                                database.reference.child("User").child(auth.currentUser!!.uid)
//                                    .child("Requirement")
//                            val users = userposting(
//                                companyname,
//                                fielddata,
//                                addressdata,
//                                pricedata,
//                                phonedata
//                            ) // here the data is define in the dataclass
//                            databaseref.setValue(users)
//                                .addOnCompleteListener { // here you can see thet user is put in bracket which means that that user value is put into the database
//                                    if (it.isSuccessful) {
//                                        Toast.makeText(
//                                            this,
//                                            "You are successfully Register",
//                                            Toast.LENGTH_SHORT
//                                        ).show()
//                                        val intent = Intent(this, Homescreen::class.java)
//                                        startActivity(intent)
//                                        finish()
//                                    } else {
//                                        Toast.makeText(
//                                            this,
//                                            "Something Went Wrong",
//                                            Toast.LENGTH_SHORT
//                                        )
//                                            .show()
//                                    }
//
//
//                                }
//                        } else {
//                            Toast.makeText(this, "Something Went Wrong", Toast.LENGTH_SHORT).show()
//                        }
//
//                    } else {
//                        if (id != null) {
//                            Log.d("Usetype addlayout in database", "this is the UserTYpe $usertype")
//                            val databaseref =
//                                database.reference.child("Service Provider")
//                                    .child(auth.currentUser!!.uid)
//                                    .child("Post")
//                            val users =
//                                serviceproviderposting(
//                                    companyname,
//                                    addressdata,
//                                    fielddata,
//                                    pricedata,
//                                    phonedata
//                                ) // here the data is define in the dataclass
//                            databaseref.setValue(users)
//                                .addOnCompleteListener { // here you can see thet user is put in bracket which means that that user value is put into the database
//                                    if (it.isSuccessful) {
//                                        Toast.makeText(
//                                            this,
//                                            "You are successfully Register",
//                                            Toast.LENGTH_SHORT
//                                        ).show()
//                                        val intent = Intent(this, Homescreen::class.java)
//                                        startActivity(intent)
//                                        finish()
//                                    } else {
//                                        Toast.makeText(
//                                            this,
//                                            "Something Went Wrong",
//                                            Toast.LENGTH_SHORT
//                                        )
//                                            .show()
//                                    }
//
//
//                                }
//                        } else {
//                            Toast.makeText(this, "Something Went Wrong", Toast.LENGTH_SHORT).show()
//                        }
//
//                    }
//
//                }
//            }
//                val databaseReference = database.reference.child("Data").ch
//                databaseReference.addValueEventListener(object : ValueEventListener {
//                    override fun onDataChange(dataSnapshot: DataSnapshot) {
//                        // Check if the "name" field exists in the user's details
//                        for (datasnap in dataSnapshot.children) {
//                            val usertype = dataSnapshot.child("usertype").value.toString()
//
//                            if (usertype == "User") {
//                                val Usertype = "User"
//                                val data = "Requirement"
//                                getdetails(Usertype)
//
//                            } else {
//                                val Usertype = "Service Provider"
//                                val data = "Post"
//                                getdetails(Usertype)
////                val providerPostings = getUserRequirements(
////                    "Service Provider",
////                    auth.currentUser!!.uid
////                ) // Replace with your service provider posting retrieval method
////                // Display homepage with job postings section and options to manage providerPostings
//                            }
//
//                        }
//                    }
//
//                    override fun onCancelled(error: DatabaseError) {
//
//                    }
//                })
//
//
//            // Check if user exists in job seeker node
//
//                // Render homepage based on user type
//
//
//            }
                }

        }
    }
}
//    private fun getthedetails(name:String,address:String,fiels:String,price:String,phone:String){
//        val name = name
//        val address = address
//        val fields = fiels
//        val price = price
//        val phone = phone
//    }
//
//    private fun getUserRequirements(Usertype: String, userid: String) {
//        if (Usertype == "Users") {
//            if (id != null) {
//                val databaseref = database.reference.child("User").child(auth.currentUser!!.uid)
//                    .child("Requirement")
//                val users = userposting() // here the data is define in the dataclass
//                databaseref.setValue(users)
//                    .addOnCompleteListener { // here you can see thet user is put in bracket which means that that user value is put into the database
//                        if (it.isSuccessful) {
//                            Toast.makeText(
//                                this,
//                                "You are successfully Register",
//                                Toast.LENGTH_SHORT
//                            ).show()
//                            val intent = Intent(this, Homescreen::class.java)
//                            startActivity(intent)
//                            finish()
//                        } else {
//                            Toast.makeText(this, "Something Went Wrong", Toast.LENGTH_SHORT).show()
//                        }
//
//
//                    }
//            }else {
//                Toast.makeText(this, "Something Went Wrong", Toast.LENGTH_SHORT).show()
//            }
//
//        }else {
//
//            if (id != null) {
//                val databaseref =
//                    database.reference.child("Service Provider").child(auth.currentUser!!.uid)
//                        .child("Post")
//                val users = serviceproviderposting() // here the data is define in the dataclass
//                databaseref.setValue(users)
//                    .addOnCompleteListener { // here you can see thet user is put in bracket which means that that user value is put into the database
//                        if (it.isSuccessful) {
//                            Toast.makeText(
//                                this,
//                                "You are successfully Register",
//                                Toast.LENGTH_SHORT
//                            ).show()
//                            val intent = Intent(this, Homescreen::class.java)
//                            startActivity(intent)
//                            finish()
//                        } else {
//                            Toast.makeText(this, "Something Went Wrong", Toast.LENGTH_SHORT)
//                                .show()
//                        }
//
//
//                    }
//            }else {
//                Toast.makeText(this, "Something Went Wrong", Toast.LENGTH_SHORT).show()
//            }
//        }
//    }

