package com.example.ntsabookingapp.ui.testcentre

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.ntsabookingapp.R
import com.example.ntsabookingapp.data.model.TestCentre

class TestCentreAdapter : RecyclerView.Adapter<TestCentreAdapter.TestCentreViewHolder>() {

    private var centres = emptyList<TestCentre>()

    class TestCentreViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textName: TextView = itemView.findViewById(R.id.textName)
        val textLocation: TextView = itemView.findViewById(R.id.textLocation)
        val textCapacity: TextView = itemView.findViewById(R.id.textCapacity)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TestCentreViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_test_centre, parent, false)
        return TestCentreViewHolder(view)
    }

    override fun onBindViewHolder(holder: TestCentreViewHolder, position: Int) {
        val centre = centres[position]
        holder.textName.text = centre.name
        holder.textLocation.text = centre.location
        holder.textCapacity.text = "Capacity: ${centre.capacity}"
    }

    override fun getItemCount(): Int = centres.size

    fun setCentres(list: List<TestCentre>) {
        centres = list
        notifyDataSetChanged()
    }
}