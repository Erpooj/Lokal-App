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
import com.example.sem6.dataclass.Users
import com.example.sem6.dataclass.reviewdataclass
import com.example.sem6.dataclass.serviceproviderposting
import com.example.sem6.dataclass.userposting
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import java.util.*

class accountdetailsthrurecycle : AppCompatActivity() {
    private lateinit var database:FirebaseDatabase
    private lateinit var auth : FirebaseAuth
    private lateinit var id: FirebaseUser
    private lateinit var name : TextView
    private lateinit var phone : TextView
    private lateinit var field : TextView
    private lateinit var address : TextView
    private lateinit var review : EditText
    private lateinit var recyclereview : RecyclerView
    private lateinit var submitbtnreview :Button
    private lateinit var btncall : Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_accountdetailsthrurecycle)
        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()
        id = auth.currentUser!!
        val tech = intent.getParcelableExtra<serviceproviderposting>("accountthrupost")
        name = findViewById(R.id.acccompanyname)
        address = findViewById(R.id.accaddress)
        field = findViewById(R.id.accfield)
        review = findViewById(R.id.reviewid)
        recyclereview = findViewById(R.id.accreview)
        submitbtnreview = findViewById(R.id.submitbtnreview)
        val call = tech!!.phone
        btncall = findViewById(R.id.btn_call)
        btncall.setOnClickListener {
            calldetails(call!!)
        }
        fun generateNoteID(): String {
            val uniqueId = "${System.currentTimeMillis()}${UUID.randomUUID()}"
            return uniqueId
        }

        var uniqueid = generateNoteID()

        val uid = tech!!.uid // servicerid
        Log.d("Uid in variable","this is the UserTYpe $uid")
        name.text = tech.Companyname
        address.text = tech.address
        field.text = tech.field
        displayProviderreview(uid!!)
        submitbtnreview.setOnClickListener {
            val reviewdata = review.text.toString()
            fun addreview(name:String){
                val databaseref = database.reference.child("Users").child("Service Provider").child(uid!!).child("Review").child(uniqueid)
                val users = reviewdataclass(uid,uniqueid,name,reviewdata) // here the data is define in the dataclass
                databaseref.setValue(users).addOnCompleteListener { // here you can see thet user is put in bracket which means that that user value is put into the database
                    if (it.isSuccessful){
                        Toast.makeText(this, "Review is added", Toast.LENGTH_SHORT).show()
                        val intent = Intent(this, Homescreen::class.java)
                        startActivity(intent)
                        finish()
                    }else{
                        Toast.makeText(this, "Something Went Wrong", Toast.LENGTH_SHORT).show()
                    }
                }

            }
            val userRequirementsRef = database.getReference("Users").child("Customer")
                .child(auth.currentUser!!.uid).child("Details")
            userRequirementsRef.addValueEventListener(object : ValueEventListener {
                override fun onDataChange(dataSnapshot: DataSnapshot) {
                    if (dataSnapshot.exists()) {
                        val username = dataSnapshot.child("name").value.toString()
                        addreview(username)


                    }
                    // Display user requirements using a RecyclerView adapter

                }

                override fun onCancelled(databaseError: DatabaseError) {
                    Log.e("Homescreen", "Error retrieving user requirements: $databaseError")
                }
            })
            Log.d("uid in database","this is the UserTYpe $uid")




        }




    }
    private fun displayProviderreview(userId: String) {
        Log.d("uid in function","this is the uid $userId")
        val providerPostsRef = database.getReference("Users").child("Service Provider").child(userId).child("Review")
        providerPostsRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                val providerPostsList = ArrayList<reviewdataclass>()
                providerPostsList.clear()
                for (snapshot in dataSnapshot.children) {
                    val providerPost = snapshot.getValue(reviewdataclass::class.java)
                    providerPost?.let { providerPostsList.add(it) }
                }
                // Display provider posts using a RecyclerView adapter
                val adapter = reviewhandler(providerPostsList)
                recyclereview.adapter = adapter
                adapter.notifyDataSetChanged()

            }

            override fun onCancelled(databaseError: DatabaseError) {
                Log.e("Homescreen", "Error retrieving provider posts: $databaseError")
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