package com.example.ntsabookingapp.ui.admin

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.ntsabookingapp.R
import com.example.ntsabookingapp.data.model.Booking

class AdminBookingsAdapter : RecyclerView.Adapter<AdminBookingsAdapter.BookingViewHolder>() {

    private var bookings = listOf<Booking>()

    fun setBookings(newBookings: List<Booking>) {
        bookings = newBookings
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookingViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_booking_admin, parent, false)
        return BookingViewHolder(view)
    }

    override fun onBindViewHolder(holder: BookingViewHolder, position: Int) {
        holder.bind(bookings[position])
    }

    override fun getItemCount(): Int = bookings.size

    inner class BookingViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val applicantName = itemView.findViewById<TextView>(R.id.textApplicantName)
        private val vehicleType = itemView.findViewById<TextView>(R.id.textVehicleType)
        private val centreInfo = itemView.findViewById<TextView>(R.id.textCentreInfo)
        private val slotInfo = itemView.findViewById<TextView>(R.id.textSlotInfo)

        fun bind(booking: Booking) {
            applicantName.text = "Applicant: ${booking.fullName}"
            vehicleType.text = "Vehicle: ${booking.vehicleType}"
            centreInfo.text = "Centre ID: ${booking.centreId}"
            slotInfo.text = "Slot ID: ${booking.slotId}"
        }
    }
}