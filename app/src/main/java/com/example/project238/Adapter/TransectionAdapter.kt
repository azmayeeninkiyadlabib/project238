package com.example.project238.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.project238.Model.Transection
import com.example.project238.databinding.TransectionViewholderBinding
import com.example.project238.R

class TransectionAdapter(private val list: MutableList<Transection>):
        RecyclerView.Adapter<TransectionAdapter.Viewholder>()
{
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Viewholder {
        val binding = TransectionViewholderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return Viewholder(binding)
    }

    override fun onBindViewHolder(holder: Viewholder, position: Int) {
        holder.binding.dateTxt.text=list[position].date
        holder.binding.titleTxt.text=list[position].title
        holder.binding.priceTxt.text="$"+list[position].price

        if(list[position].price>=0.0){
            holder.binding.img.setImageResource(R.drawable.arrow_green)
            holder.binding.img.setBackgroundResource(R.drawable.light_green_bg)
            holder.binding.priceTxt.setTextColor(holder.itemView.context.resources.getColor(R.color.darkGreen))
        }else{
            holder.binding.img.setImageResource(R.drawable.arrow_ref)
            holder.binding.img.setBackgroundResource(R.drawable.light_red_bg)
            holder.binding.priceTxt.setTextColor(holder.itemView.context.resources.getColor(R.color.red))
        }
    }

    override fun getItemCount(): Int =list.size

    inner class Viewholder(val binding: TransectionViewholderBinding): RecyclerView.ViewHolder(binding.root)
}