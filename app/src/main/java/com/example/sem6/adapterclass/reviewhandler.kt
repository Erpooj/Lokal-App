package com.example.sem6.adapterclass

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.sem6.R
import com.example.sem6.dataclass.reviewdataclass
import com.example.sem6.dataclass.serviceproviderposting

class reviewhandler (private val note:ArrayList<reviewdataclass>): RecyclerView.Adapter<reviewhandler.ViewHolder>() {


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val noteitem = LayoutInflater.from(parent.context).inflate(R.layout.reviewdesign, parent, false)
        return ViewHolder(noteitem)
    }

    override fun getItemCount(): Int {
        return note.size

    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val currentimg = note[position]






        holder.Nameofreviewer.text = currentimg.name
        holder.Reviewgiven.text = currentimg.review
    }

    class ViewHolder(noteitem: View) : RecyclerView.ViewHolder(noteitem) {
        val Nameofreviewer: TextView = noteitem.findViewById(R.id.reviewgivenname)
        val Reviewgiven: TextView = noteitem.findViewById(R.id.reviewgive)






    }
}