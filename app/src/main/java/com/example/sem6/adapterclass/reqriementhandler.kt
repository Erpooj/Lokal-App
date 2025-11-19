package com.example.sem6.adapterclass

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.sem6.R
import com.example.sem6.dataclass.serviceproviderposting
import com.example.sem6.dataclass.userposting

class reqriementhandler (private val reqiremnt:ArrayList<userposting>): RecyclerView.Adapter<reqriementhandler.ViewHolder>() {

    var onItemClick: ((userposting) -> Unit)? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val noteitem = LayoutInflater.from(parent.context).inflate(R.layout.requirementhandle, parent, false)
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

        holder.itemView.setOnClickListener {
            onItemClick?.invoke(currentimg)
        }


        holder.name.text = currentimg.name
        holder.requirementadpater.text = currentimg.requirement
//        holder.addressadapter.text = currentimg.address
        holder.priceadpater.text = currentimg.price
//        holder.phoneadpater.text = currentimg.phone

    }

    class ViewHolder(noteitem: View) : RecyclerView.ViewHolder(noteitem) {
        val name: TextView = noteitem.findViewById(R.id.name)
//        val addressadapter: TextView = noteitem.findViewById(R.id.address1)
        val requirementadpater: TextView = noteitem.findViewById(R.id.requirement)
        val priceadpater: TextView = noteitem.findViewById(R.id.priceuser)
//        val phoneadpater: TextView = noteitem.findViewById(R.id.phone1)





    }

}