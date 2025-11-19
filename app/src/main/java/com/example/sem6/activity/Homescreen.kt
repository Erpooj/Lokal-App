package com.example.sem6.activity

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.SearchView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager.widget.ViewPager
import com.example.sem6.R
import com.example.sem6.adapterclass.postgandler
import com.example.sem6.adapterclass.reqriementhandler
import com.example.sem6.dataclass.*
import com.google.android.material.appbar.CollapsingToolbarLayout
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.search.SearchBar
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import java.text.SimpleDateFormat
import java.util.*


class Homescreen : AppCompatActivity() {
    lateinit var User: ArrayList<userposting>
    lateinit var Provider: ArrayList<serviceproviderposting>
    private lateinit var auth: FirebaseAuth
    private lateinit var id: FirebaseUser
    private lateinit var toolbar: Toolbar
    private lateinit var collapsingToolbarLayout : CollapsingToolbarLayout
    private lateinit var account: ImageView
    private lateinit var username : TextView
    private lateinit var profile : ImageView
    private lateinit var database : FirebaseDatabase
    private lateinit var musicpg : FloatingActionButton
    private lateinit var techpg : FloatingActionButton
    private lateinit var notepg : FloatingActionButton
    private lateinit var calenderpg : FloatingActionButton
    private lateinit var appinfopg : FloatingActionButton
    private lateinit var addpost : FloatingActionButton
    private lateinit var viewPager: ViewPager
    private lateinit var grid2:RecyclerView
    private lateinit var imagePagerAdapter: imageadpater
    private lateinit var serachbar : EditText
    private lateinit var serachbtn : ImageView
    private val imageUrls = listOf(
        R.drawable.connection2,
        R.drawable.connection3


        // Add more image URLs as needed
    )
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_homescreen)

        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()
        id = auth.currentUser!!
        if (auth.currentUser == null) {
            val intent = Intent(this, Registerpage::class.java)
            startActivity(intent)
            finish()
        } else {
            getUserTypeAndDisplayData()



            toolbar = findViewById(R.id.toolbar)
            setSupportActionBar(toolbar)
//            // Set the title for the CollapsingToolbarLayout
//            collapsingToolbarLayout.title = "Lokal"
            grid2 = findViewById(R.id.home2)
//            profile = findViewById(R.id.userprofilehomepage)
            grid2.setNestedScrollingEnabled(false);
            addpost = findViewById(R.id.add_btn)
            serachbar = findViewById(R.id.searchbaredit)
            serachbtn = findViewById(R.id.searchbtn)
            addpost.setOnClickListener {
                val intent = Intent(this, addlayout::class.java)
                startActivity(intent)
            }
            viewPager = findViewById(R.id.viewPagarer)
            imagePagerAdapter = imageadpater(this, imageUrls)
            viewPager.adapter = imagePagerAdapter









            serachbtn.setOnClickListener {
                val query = serachbar.text.toString()
                getUserTypeAndDisplayData2(query)
            }


            val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottombarnav)
            bottomNavigationView.setOnNavigationItemSelectedListener { item ->
                // Handle item clicks here
                when (item.itemId) {
                    R.id.nav_home -> {
                        // Already on Home page, do nothing
                        true
                    }
                    R.id.nav_account -> {
                        // Handle navigation to Account page
                        val intent = Intent(this, accountdetailsofuser::class.java)
                        startActivity(intent)
                        finish()
                        true
                    }
                    else -> false
                }
            }

            // Select the "Home" menu item programmatically
            bottomNavigationView.selectedItemId = R.id.nav_home
        }


        // Automatically slide images every 5 seconds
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
    }



        private fun getUserTypeAndDisplayData() {
            val userId = id.uid
            val userDocRef =
                database.getReference("Users").child("Customer").child(userId).child("Details")
            userDocRef.addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(dataSnapshot: DataSnapshot) {
                    if (dataSnapshot.exists()) {
                        val userType = dataSnapshot.child("usertype").value.toString()

                        // Retrieve and display requirements/posts based on user type
                        if (userType == "Customer") {
                            displayProviderPosts2(userId)
                        }
                    } else {
                        displayUserRequirements2(userId)
                        Log.e("Homescreen", "User details not found")
                    }
                }

                override fun onCancelled(databaseError: DatabaseError) {
                    Log.e("Homescreen", "Error retrieving user details: $databaseError")
                }
            })
        }

        private fun getUserTypeAndDisplayData2(search: String?) {
            val userId = id.uid
            val userDocRef =
                database.getReference("Users").child("Customer").child(userId).child("Details")
            userDocRef.addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(dataSnapshot: DataSnapshot) {
                    if (dataSnapshot.exists()) {
                        val userType = dataSnapshot.child("usertype").value.toString()

                        // Retrieve and display requirements/posts based on user type
                        if (userType == "Customer") {
                            displayProviderPosts(userId, search)
                        }
                    } else {
                        displayUserRequirements(userId, search)
                        Log.e("Homescreen", "User details not found")
                    }
                }

                override fun onCancelled(databaseError: DatabaseError) {
                    Log.e("Homescreen", "Error retrieving user details: $databaseError")
                }
            })
        }

        private fun displayUserRequirements(userId: String, serachbar: String?) {
            val userRequirementsRef = database.getReference("Users").child("Requirement")
            val query = userRequirementsRef.orderByChild("requirement").equalTo(serachbar)
            if (serachbar == "") {
                userRequirementsRef.addValueEventListener(object : ValueEventListener {
                    override fun onDataChange(dataSnapshot: DataSnapshot) {
                        val userRequirementsList = ArrayList<userposting>()
                        for (snapshot in dataSnapshot.children) {
                            val userRequirement = snapshot.getValue(userposting::class.java)
                            userRequirement?.let { userRequirementsList.add(it) }
                        }
                        // Display user requirements using a RecyclerView adapter
                        val adapter = reqriementhandler(userRequirementsList)
                        grid2.adapter = adapter
                        adapter.notifyDataSetChanged()

                        adapter.onItemClick = { clickedNote ->
                            val intent =
                                Intent(this@Homescreen, accountdetailsthrurecycle2::class.java)
                            intent.putExtra("account", clickedNote)
                            startActivity(intent)
                        }
                    }

                    override fun onCancelled(databaseError: DatabaseError) {
                        Log.e("Homescreen", "Error retrieving user requirements: $databaseError")
                    }
                })
            } else {
                query.addValueEventListener(object : ValueEventListener {
                    override fun onDataChange(dataSnapshot: DataSnapshot) {
                        val userRequirementsList = ArrayList<userposting>()
                        for (snapshot in dataSnapshot.children) {
                            val userRequirement = snapshot.getValue(userposting::class.java)
                            userRequirement?.let { userRequirementsList.add(it) }
                        }
                        // Display user requirements using a RecyclerView adapter
                        val adapter = reqriementhandler(userRequirementsList)
                        grid2.adapter = adapter
                        adapter.notifyDataSetChanged()

                        adapter.onItemClick = { clickedNote ->
                            val intent =
                                Intent(this@Homescreen, accountdetailsthrurecycle2::class.java)
                            intent.putExtra("account", clickedNote)
                            startActivity(intent)
                        }
                    }

                    override fun onCancelled(databaseError: DatabaseError) {
                        Log.e("Homescreen", "Error retrieving user requirements: $databaseError")
                    }
                })

            }

        }


        private fun displayProviderPosts(userId: String, serachbar: String?) {
            val userRequirementsRef = database.getReference("Users").child("Post")
            val query = userRequirementsRef.orderByChild("field").equalTo(serachbar)
            if (serachbar == "") {
                userRequirementsRef.addValueEventListener(object : ValueEventListener {
                    override fun onDataChange(dataSnapshot: DataSnapshot) {
                        val providerPostsList = ArrayList<serviceproviderposting>()
                        providerPostsList.clear()
                        for (snapshot in dataSnapshot.children) {
                            val providerPost = snapshot.getValue(serviceproviderposting::class.java)
                            providerPost?.let { providerPostsList.add(it) }
                        }
                        // Display provider posts using a RecyclerView adapter
                        val adapter = postgandler(providerPostsList)
                        grid2.adapter = adapter
                        adapter.notifyDataSetChanged()
                        adapter.onItemClick = { clickedNote ->
                            val intent =
                                Intent(this@Homescreen, accountdetailsthrurecycle::class.java)
                            intent.putExtra("accountthrupost", clickedNote)
                            startActivity(intent)
                        }
                    }

                    override fun onCancelled(databaseError: DatabaseError) {
                        Log.e("Homescreen", "Error retrieving provider posts: $databaseError")
                    }
                })
            } else {
                query.addValueEventListener(object : ValueEventListener {
                    override fun onDataChange(dataSnapshot: DataSnapshot) {
                        val providerPostsList = ArrayList<serviceproviderposting>()
                        providerPostsList.clear()
                        for (snapshot in dataSnapshot.children) {
                            val providerPost = snapshot.getValue(serviceproviderposting::class.java)
                            providerPost?.let { providerPostsList.add(it) }
                        }
                        // Display provider posts using a RecyclerView adapter
                        val adapter = postgandler(providerPostsList)
                        grid2.adapter = adapter
                        adapter.notifyDataSetChanged()
                        adapter.onItemClick = { clickedNote ->
                            val intent =
                                Intent(this@Homescreen, accountdetailsthrurecycle::class.java)
                            intent.putExtra("accountthrupost", clickedNote)
                            startActivity(intent)
                        }
                    }

                    override fun onCancelled(databaseError: DatabaseError) {
                        Log.e("Homescreen", "Error retrieving provider posts: $databaseError")
                    }
                })
            }

        }


        private fun displayUserRequirements2(userId: String) {
            val userRequirementsRef = database.getReference("Users").child("Requirement")
            userRequirementsRef.addValueEventListener(object : ValueEventListener {
                override fun onDataChange(dataSnapshot: DataSnapshot) {
                    val userRequirementsList = ArrayList<userposting>()
                    userRequirementsList.clear()
                    for (snapshot in dataSnapshot.children) {
                        val field = dataSnapshot.child("field").value.toString()
                        val userRequirement = snapshot.getValue(userposting::class.java)
                        userRequirement?.let { userRequirementsList.add(it) }
                    }
                    // Display user requirements using a RecyclerView adapter
                    val adapter = reqriementhandler(userRequirementsList)
                    grid2.adapter = adapter
                    adapter.notifyDataSetChanged()
                    adapter.onItemClick = { clickedNote ->
                        val intent = Intent(this@Homescreen, accountdetailsthrurecycle2::class.java)
                        intent.putExtra("account", clickedNote)
                        startActivity(intent)
                    }
                }

                override fun onCancelled(databaseError: DatabaseError) {
                    Log.e("Homescreen", "Error retrieving user requirements: $databaseError")
                }
            })
        }

        private fun displayProviderPosts2(userId: String) {
            val providerPostsRef = database.getReference("Users").child("Post")
            providerPostsRef.addValueEventListener(object : ValueEventListener {
                override fun onDataChange(dataSnapshot: DataSnapshot) {
                    val providerPostsList = ArrayList<serviceproviderposting>()
                    providerPostsList.clear()
                    for (snapshot in dataSnapshot.children) {
                        val providerPost = snapshot.getValue(serviceproviderposting::class.java)
                        providerPost?.let { providerPostsList.add(it) }
                    }
                    // Display provider posts using a RecyclerView adapter
                    val adapter = postgandler(providerPostsList)
                    grid2.adapter = adapter
                    adapter.notifyDataSetChanged()
                    adapter.onItemClick = { clickedNote ->
                        val intent = Intent(this@Homescreen, accountdetailsthrurecycle::class.java)
                        intent.putExtra("accountthrupost", clickedNote)
                        startActivity(intent)
                    }
                }

                override fun onCancelled(databaseError: DatabaseError) {
                    Log.e("Homescreen", "Error retrieving provider posts: $databaseError")
                }
            })
        }
    }




