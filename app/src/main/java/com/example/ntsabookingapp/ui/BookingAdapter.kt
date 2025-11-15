package com.example.ntsabookingapp.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.ntsabookingapp.R
import com.example.ntsabookingapp.data.model.Booking

class BookingAdapter : RecyclerView.Adapter<BookingAdapter.BookingViewHolder>() {

    private var bookings = listOf<Booking>()

    fun setBookings(newBookings: List<Booking>) {
        bookings = newBookings
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookingViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_booking, parent, false)
        return BookingViewHolder(view)
    }

    override fun onBindViewHolder(holder: BookingViewHolder, position: Int) {
        val booking = bookings[position]
        holder.bind(booking)
    }

    override fun getItemCount(): Int = bookings.size

    class BookingViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvName: TextView = itemView.findViewById(R.id.tvFullName)
        private val tvUsername: TextView = itemView.findViewById(R.id.tvUsername)
        private val tvVehicle: TextView = itemView.findViewById(R.id.tvVehicleType)
        private val tvCentre: TextView = itemView.findViewById(R.id.tvCentreId)
        private val tvSlot: TextView = itemView.findViewById(R.id.tvSlotId)
        private val tvBookedAt: TextView = itemView.findViewById(R.id.tvBookedAt)

        fun bind(booking: Booking) {
            tvName.text = "Name: ${booking.fullName}"
            tvUsername.text = "Username: ${booking.applicantUsername}"
            tvVehicle.text = "Vehicle: ${booking.vehicleType}"
            tvCentre.text = "Centre ID: ${booking.centreId}"
            tvSlot.text = "Slot ID: ${booking.slotId}"
            tvBookedAt.text = "Booked At: ${booking.bookedAt}"
        }
    }
}