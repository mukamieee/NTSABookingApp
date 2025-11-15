package com.example.ntsabookingapp.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.ntsabookingapp.R
import com.example.ntsabookingapp.data.model.TimeSlot

class SlotAdapter(private val clickListener: ((TimeSlot) -> Unit)? = null) : RecyclerView.Adapter<SlotAdapter.SlotViewHolder>() {

    private var slots = emptyList<TimeSlot>()

    class SlotViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textDate: TextView = itemView.findViewById(R.id.textDate)
        val textTime: TextView = itemView.findViewById(R.id.textTime)
        val textCentreId: TextView = itemView.findViewById(R.id.textCentreId)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SlotViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_slot, parent, false)
        return SlotViewHolder(view)
    }

    override fun onBindViewHolder(holder: SlotViewHolder, position: Int) {
        val slot = slots[position]
        holder.textDate.text = slot.date
        holder.textTime.text = slot.time
        holder.textCentreId.text = "Centre ID: ${slot.centreId}"

        holder.itemView.setOnClickListener {
            clickListener?.invoke(slot)
        }
    }

    override fun getItemCount(): Int = slots.size

    fun setSlots(list: List<TimeSlot>) {
        slots = list
        notifyDataSetChanged()
    }
}