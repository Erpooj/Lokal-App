package com.example.sem6.activity

import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.sem6.R
import com.example.sem6.adapterclass.postgandler
import com.example.sem6.adapterclass.reqriementhandler
import com.example.sem6.adapterclass.reviewhandler
import com.example.sem6.dataclass.reviewdataclass
import com.example.sem6.dataclass.serviceproviderposting
import com.example.sem6.dataclass.userposting
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import java.util.ArrayList

class accountdetailsthrurecycle2 : AppCompatActivity() {
    private lateinit var database: FirebaseDatabase
    private lateinit var auth : FirebaseAuth
    private lateinit var id: FirebaseUser
    private lateinit var name : TextView
    private lateinit var phone : TextView
    private lateinit var field : TextView
    private lateinit var address : TextView
    private lateinit var review : EditText
    private lateinit var recyclereview : RecyclerView
    private lateinit var submitbtnreview : Button
    private lateinit var btncall : Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_accountdetailsthrurecycle2)
        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()
        id = auth.currentUser!!
        val tech2 = intent.getParcelableExtra<userposting>("account")
        name = findViewById(R.id.acccompanyname2)
        address = findViewById(R.id.accaddress2)
        field = findViewById(R.id.accfield2)
        recyclereview = findViewById(R.id.accrecomdation)


        name.text = tech2!!.name
        address.text = tech2!!.address
        field.text = tech2!!.requirement
        val call = tech2!!.phone
        btncall = findViewById(R.id.btn_call)
        btncall.setOnClickListener {
            calldetails(call!!)
        }
        displayUserRequirements()




    }

    private fun displayUserRequirements() {
        val userRequirementsRef = database.getReference("Users").child("Requirement")
        userRequirementsRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                val userRequirementsList = ArrayList<userposting>()
                userRequirementsList.clear()
                for (snapshot in dataSnapshot.children) {
                    val userRequirement = snapshot.getValue(userposting::class.java)
                    userRequirement?.let { userRequirementsList.add(it) }
                }
                // Display user requirements using a RecyclerView adapter
                val adapter = reqriementhandler(userRequirementsList)
                recyclereview.adapter = adapter
            }

            override fun onCancelled(databaseError: DatabaseError) {
                Log.e("Homescreen", "Error retrieving user requirements: $databaseError")
            }
        })
    }
    private fun calldetails(phoneString: String) {

        val intent = Intent(Intent.ACTION_DIAL).apply {
            // Set the data (phone number) for the intent
            data = Uri.parse("tel:$phoneString")
        }

        // Verify that the intent can be resolved to avoid crashes
        if (intent.resolveActivity(packageManager) != null) {
            // Start the intent
            startActivity(intent)
        } else {
            // Handle the case where no app is available to handle the intent
            // For example, display a toast or log a message
        }

    }

}


