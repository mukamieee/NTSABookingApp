package com.example.ntsabookingapp.ui.admin

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.ntsabookingapp.R
import com.example.ntsabookingapp.data.model.Booking
import com.example.ntsabookingapp.ui.BookingAdapter
import com.example.ntsabookingapp.viewmodel.BookingViewModel

class AdminBookingsFragment : Fragment() {

    private val bookingViewModel: BookingViewModel by viewModels()
    private lateinit var adapter: BookingAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_admin_bookings, container, false)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewBookings)
        adapter = BookingAdapter()
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // Observe all bookings
        bookingViewModel.allBookings.observe(viewLifecycleOwner) { bookings ->
            adapter.setBookings(bookings)
        }

        return view
    }
}