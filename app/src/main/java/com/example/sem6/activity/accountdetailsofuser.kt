package com.example.sem6.activity

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.sem6.R
import com.example.sem6.adapterclass.postdelete
import com.example.sem6.adapterclass.postgandler
import com.example.sem6.adapterclass.reqriementhandler
import com.example.sem6.adapterclass.requirementdelete
import com.example.sem6.dataclass.Users
import com.example.sem6.dataclass.providerdata
import com.example.sem6.dataclass.serviceproviderposting
import com.example.sem6.dataclass.userposting
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import java.util.ArrayList

class accountdetailsofuser : AppCompatActivity() {
    private lateinit var database : FirebaseDatabase
    private lateinit var auth: FirebaseAuth
    private lateinit var id: FirebaseUser
    private lateinit var companynamedata: TextInputEditText
    private lateinit var addressdata: TextInputEditText
    private lateinit var emaildata: TextView
    private lateinit var phonedata: TextInputEditText
    private lateinit var Usertypedata: TextView
    private lateinit var savebtn: Button
    private lateinit var logoutbtn: Button
    private lateinit var ownpost : RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_accountdetailsofuser)
        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()
        id = auth.currentUser!!
        companynamedata = findViewById(R.id.accountname)
        phonedata = findViewById(R.id.accountphone)
        emaildata = findViewById(R.id.accountemailid)
        Usertypedata = findViewById(R.id.usertypedisplay)
        savebtn = findViewById(R.id.btn_save)
        logoutbtn = findViewById(R.id.btn_logout)
        ownpost = findViewById(R.id.home3)

        getUserTypeAndDisplayData()
        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottombarnav)
        bottomNavigationView.setOnNavigationItemSelectedListener { item ->
            // Handle item clicks here
            when (item.itemId) {
                R.id.nav_home -> {
                    // Handle navigation to Home page
                    val intent = Intent(this, Homescreen::class.java)
                    startActivity(intent)
                    finish()
                    true
                }
                R.id.nav_account -> {
                    // Already on Account page, do nothing
                    true
                }
                else -> false
            }
        }

        // Select the "Account" menu item programmatically
        bottomNavigationView.selectedItemId = R.id.nav_account



        savebtn.setOnClickListener {
            val email = emaildata.text.toString()
            val name = companynamedata.text.toString()
            val phone= phonedata.text.toString()
            val UserType = Usertypedata.text.toString()
            val databaseref = database.reference.child("Users").child(UserType).child(auth.currentUser!!.uid).child("Details")
            val users = Users(email,name,auth.currentUser!!.uid,phone,UserType) // here the data is define in the dataclass
            databaseref.setValue(users).addOnCompleteListener { // here you can see thet user is put in bracket which means that that user value is put into the database
                if (it.isSuccessful){
                    Toast.makeText(this, "Data is successfully Saved", Toast.LENGTH_SHORT).show()
                }else{
                    Toast.makeText(this, "Something Went Wrong", Toast.LENGTH_SHORT).show()
                }
            }
        }

        logoutbtn.setOnClickListener {
            FirebaseAuth.getInstance().signOut()
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()
        }


    }
    private fun getUserTypeAndDisplayData() {
        val userId = id.uid
        val userDocRef = database.getReference("Users").child("Customer").child(userId).child("Details")
        userDocRef.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                if (dataSnapshot.exists()) {
                    val userType = dataSnapshot.child("usertype").value.toString()

                    // Retrieve and display requirements/posts based on user type
                    if (userType == "Customer") {
                        displayUserdetails(userId)
                    }
                } else {
                    displayProviderdetails(userId)
                }
            }

            override fun onCancelled(databaseError: DatabaseError) {
                Log.e("Homescreen", "Error retrieving user details: $databaseError")
            }
        })
    }
    private fun displayUserdetails(userId: String) {
        val userRequirementsRef = database.getReference("Users").child("Customer")
            .child(userId).child("Details")
        userRequirementsRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                if (dataSnapshot.exists()) {
                    val username = dataSnapshot.child("name").value.toString()
                    val userphone = dataSnapshot.child("phone").value.toString()
                    val useremail = dataSnapshot.child("emailid").value.toString()
                    companynamedata.setText(username)
                    emaildata.setText(useremail)
                    phonedata.setText(userphone)
                    Usertypedata.setText("Customer")

                }
                // Display user requirements using a RecyclerView adapter

            }

            override fun onCancelled(databaseError: DatabaseError) {
                Log.e("Homescreen", "Error retrieving user requirements: $databaseError")
            }
        })
        val userRequirementsRef2 = database.getReference("Users").child("Customer")
            .child(userId).child("Requirement")
            userRequirementsRef2.addValueEventListener(object : ValueEventListener {
                override fun onDataChange(dataSnapshot: DataSnapshot) {
                    val userRequirementsList = ArrayList<userposting>()
                    for (snapshot in dataSnapshot.children) {
                        val userRequirement = snapshot.getValue(userposting::class.java)
                        userRequirement?.let { userRequirementsList.add(it) }
                    }
                    // Display user requirements using a RecyclerView adapter
                    val adapter = requirementdelete(userRequirementsList)
                    ownpost.adapter = adapter
                    adapter.notifyDataSetChanged()


                }
                // Display user requirements using a RecyclerView adapter



            override fun onCancelled(databaseError: DatabaseError) {
                Log.e("Homescreen", "Error retrieving user requirements: $databaseError")
            }
        })

    }

    private fun displayProviderdetails(userId: String) {
        val providerPostsRef = database.getReference("Users").child("Service Provider")
            .child(userId).child("Details")
        providerPostsRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                if (dataSnapshot.exists()) {
                    val username = dataSnapshot.child("name").value.toString()
                    val userphone = dataSnapshot.child("phone").value.toString()
                    val useremail = dataSnapshot.child("emailid").value.toString()
                    companynamedata.setText(username)
                    phonedata.setText(userphone)
                    emaildata.setText(useremail)
                    Usertypedata.setText("Service Provider")
                }
                // Display provider posts using a RecyclerView adapter

            }

            override fun onCancelled(databaseError: DatabaseError) {
                Log.e("Homescreen", "Error retrieving provider posts: $databaseError")
            }
        })
        val userRequirementsRef3 = database.getReference("Users").child("Service Provider")
            .child(userId).child("Post")
        userRequirementsRef3.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                val userRequirementsList = ArrayList<serviceproviderposting>()
                for (snapshot in dataSnapshot.children) {
                    val userRequirement = snapshot.getValue(serviceproviderposting::class.java)
                    userRequirement?.let { userRequirementsList.add(it) }
                }
                // Display user requirements using a RecyclerView adapter
                val adapter = postdelete(userRequirementsList)
                ownpost.adapter = adapter
                adapter.notifyDataSetChanged()


            }
            // Display user requirements using a RecyclerView adapter



            override fun onCancelled(databaseError: DatabaseError) {
                Log.e("Homescreen", "Error retrieving user requirements: $databaseError")
            }
        })
    }
}