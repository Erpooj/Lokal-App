package com.example.sem6.adapterclass

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.sem6.R
import com.example.sem6.dataclass.serviceproviderposting

class postgandler (private val note:ArrayList<serviceproviderposting>): RecyclerView.Adapter<postgandler.ViewHolder>() {

        var onItemClick: ((serviceproviderposting) -> Unit)? = null

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val noteitem = LayoutInflater.from(parent.context).inflate(R.layout.posthandle, parent, false)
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

            holder.itemView.setOnClickListener {
                onItemClick?.invoke(currentimg)
            }


            holder.company.text = currentimg.Companyname
//            holder.addressadapter.text = currentimg.address
            holder.fieldadpater.text = currentimg.field
            holder.priceadpater.setText(currentimg.price!!)
//            holder.phoneadpater.setText(currentimg.phone!!)
        }

        class ViewHolder(noteitem: View) : RecyclerView.ViewHolder(noteitem) {
            val company: TextView = noteitem.findViewById(R.id.companyname)
//            val addressadapter: TextView = noteitem.findViewById(R.id.address)
            val fieldadpater: TextView = noteitem.findViewById(R.id.field)
            val priceadpater: TextView = noteitem.findViewById(R.id.price)
//            val phoneadpater: TextView = noteitem.findViewById(R.id.phone)





        }

    }