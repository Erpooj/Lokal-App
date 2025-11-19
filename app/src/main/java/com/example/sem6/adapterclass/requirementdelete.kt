package com.example.sem6.adapterclass

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.sem6.R
import com.example.sem6.dataclass.userposting
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.FirebaseDatabase

class requirementdelete (private val reqiremnt:ArrayList<userposting>): RecyclerView.Adapter<requirementdelete.ViewHolder>() {
    private lateinit var database : FirebaseDatabase
    private lateinit var auth: FirebaseAuth
    private lateinit var id: FirebaseUser

    var onItemClick: ((userposting) -> Unit)? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val noteitem = LayoutInflater.from(parent.context).inflate(R.layout.requirementdlt, parent, false)
        return ViewHolder(noteitem)
    }

    override fun getItemCount(): Int {
        return reqiremnt.size

    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val currentimg = reqiremnt[position]


//        holder.itemView.setOnClickListener {
//            onItemClick?.invoke(currentimg)
//        }

//        holder.itemView.setOnClickListener {
//            onItemClick?.invoke(currentimg)
//        }

        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()
        id = auth.currentUser!!
        holder.name.text = currentimg.name
        holder.requirementadpater.text = currentimg.requirement
        holder.addressadapter.text = currentimg.address
        holder.priceadpater.text = currentimg.price
        holder.phoneadpater.text = currentimg.phone
        val userid = currentimg.uid.toString()
        val postId = currentimg.postid.toString()
        holder.delete.setOnClickListener {
            // Delete item from database
            deleteItemFromDatabase(userid, postId)
            // Remove item from the list
            reqiremnt.remove(currentimg)
            // Notify adapter about the item removal
            notifyDataSetChanged()
        }

    }

    class ViewHolder(noteitem: View) : RecyclerView.ViewHolder(noteitem) {
        val name: TextView = noteitem.findViewById(R.id.name)
        val addressadapter: TextView = noteitem.findViewById(R.id.address1)
        val requirementadpater: TextView = noteitem.findViewById(R.id.requirement)
        val priceadpater: TextView = noteitem.findViewById(R.id.priceuser)
        val phoneadpater: TextView = noteitem.findViewById(R.id.phone1)
        val delete : ImageView = noteitem.findViewById(R.id.delete1)





    }

    private fun deleteItemFromDatabase(itemId: String,postid:String) {

        val database = FirebaseDatabase.getInstance()
        val reference = database.getReference("Users").child("Customer").child(itemId).child("Requirement")
        val reference2 = database.getReference("Users").child("Requirement")// Replace "your_database_node" with your actual database node

        reference.child(postid).removeValue()
            .addOnSuccessListener {
                // Deletion successful
                Log.d("Delete", "Item deleted successfully")
            }
            .addOnFailureListener {
                // Deletion failed
                Log.e("Delete", "Failed to delete item: ${it.message}")
            }

        reference2.child(postid).removeValue()
            .addOnSuccessListener {
                // Deletion successful
                Log.d("Delete", "Item deleted successfully")
            }
            .addOnFailureListener {
                // Deletion failed
                Log.e("Delete", "Failed to delete item: ${it.message}")
            }

    }

}