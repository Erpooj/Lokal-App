package com.example.sem6.adapterclass

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.sem6.R
import com.example.sem6.dataclass.reviewdataclass
import com.example.sem6.dataclass.serviceproviderposting
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class postdelete (private val note:ArrayList<serviceproviderposting>): RecyclerView.Adapter<postdelete.ViewHolder>() {
    private lateinit var database: FirebaseDatabase
    private lateinit var auth: FirebaseAuth
    private lateinit var id: FirebaseUser

    var onItemClick: ((serviceproviderposting) -> Unit)? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val noteitem = LayoutInflater.from(parent.context).inflate(R.layout.postdlt, parent, false)
        return ViewHolder(noteitem)
    }

    override fun getItemCount(): Int {
        return note.size

    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val currentimg = note[position]


//        holder.itemView.setOnClickListener {
//            onItemClick?.invoke(currentimg)
//        }


        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()
        id = auth.currentUser!!
        holder.company.text = currentimg.Companyname
        holder.addressadapter.text = currentimg.address
        holder.fieldadpater.text = currentimg.field
        holder.priceadpater.setText(currentimg.price!!)
        holder.phoneadpater.setText(currentimg.phone!!)
        val userid = currentimg.uid.toString()
        val postId = currentimg.postid.toString()

        holder.delete.setOnClickListener {
            // Delete item from database
            deleteItemFromDatabase(userid, postId)
            // Remove item from the list
            note.remove(currentimg)
            // Notify adapter about the item removal
            notifyDataSetChanged()
        }
    }

    class ViewHolder(noteitem: View) : RecyclerView.ViewHolder(noteitem) {
        val company: TextView = noteitem.findViewById(R.id.companyname)
        val addressadapter: TextView = noteitem.findViewById(R.id.address)
        val fieldadpater: TextView = noteitem.findViewById(R.id.field)
        val priceadpater: TextView = noteitem.findViewById(R.id.price)
        val phoneadpater: TextView = noteitem.findViewById(R.id.phone)
        val delete: ImageView = noteitem.findViewById(R.id.delete2)


    }

    private fun deleteItemFromDatabase(itemId: String, postid: String) {

        val database = FirebaseDatabase.getInstance()
        val reference =
            database.getReference("Users").child("Service Provider").child(itemId).child("Post")
        val reference2 = database.getReference("Users")
            .child("Post")// Replace "your_database_node" with your actual database node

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

