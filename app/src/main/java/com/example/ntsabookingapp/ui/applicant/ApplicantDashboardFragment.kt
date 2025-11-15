package com.example.ntsabookingapp.ui.applicant

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Spinner
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.ntsabookingapp.R
import com.example.ntsabookingapp.data.model.Booking
import com.example.ntsabookingapp.data.model.TimeSlot
import com.example.ntsabookingapp.ui.SlotAdapter
import com.example.ntsabookingapp.viewmodel.BookingViewModel
import com.example.ntsabookingapp.viewmodel.TestCentreViewModel
import com.example.ntsabookingapp.viewmodel.TimeSlotViewModel
import com.example.ntsabookingapp.data.model.TestCentre
import androidx.lifecycle.lifecycleScope
import com.example.ntsabookingapp.utils.setupCentresSpinner
import kotlinx.coroutines.launch

class ApplicantDashboardFragment(private val username: String = "defaultUser") : Fragment() {

    private val slotViewModel: TimeSlotViewModel by viewModels()
    private val bookingViewModel: BookingViewModel by viewModels()
    private val testCentreViewModel: TestCentreViewModel by viewModels()
    private lateinit var adapter: SlotAdapter

    private var selectedCentreId: Int = 0
    private var selectedSlot: TimeSlot? = null  // added

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_applicant_dashboard, container, false)

        val fullNameInput = view.findViewById<EditText>(R.id.editTextFullName)
        val vehicleTypeInput = view.findViewById<EditText>(R.id.editTextVehicleType)
        val emailInput = view.findViewById<EditText>(R.id.editTextEmail)
        val licenseInput = view.findViewById<EditText>(R.id.editTextLicenseType)
        val centreSpinner = view.findViewById<Spinner>(R.id.spinnerTestCentre)
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewAvailableSlots)
        val submitButton = view.findViewById<Button>(R.id.buttonSubmitBooking)

        // Adapter: just selects a slot
        adapter = SlotAdapter { slot ->
            selectedSlot = slot
            Toast.makeText(
                requireContext(),
                "Selected slot: ${slot.date} ${slot.time}",
                Toast.LENGTH_SHORT
            ).show()
        }

        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // Populate test centres in spinner
        testCentreViewModel.allTestCentres.observe(viewLifecycleOwner) { centres ->
            centreSpinner.setupCentresSpinner(requireContext(), centres) { selectedCentre ->
                selectedCentreId = selectedCentre.id
                slotViewModel.getSlotsForCentre(selectedCentreId).observe(viewLifecycleOwner) { slots ->
                    adapter.setSlots(slots.filter { !it.isBooked })
                }
            }
        }

        // Submit button click
        submitButton.setOnClickListener {
            val fullName = fullNameInput.text.toString()
            val vehicleType = vehicleTypeInput.text.toString()
            val email = emailInput.text.toString()
            val licenseType = licenseInput.text.toString()

            if (fullName.isBlank() || vehicleType.isBlank() || selectedSlot == null) {
                Toast.makeText(requireContext(), "Fill all fields and select a slot", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewLifecycleOwner.lifecycleScope.launch {
                val existingBooking = bookingViewModel.getBookingForApplicant(username)
                if (existingBooking != null) {
                    Toast.makeText(requireContext(), "You already have a booking!", Toast.LENGTH_SHORT).show()
                    return@launch
                }

                val slot = selectedSlot!!
                val booking = Booking(
                    applicantUsername = username,
                    fullName = fullName,
                    vehicleType = vehicleType,
                    slotId = slot.id,
                    centreId = slot.centreId,
                    email = if (email.isBlank()) null else email,
                    licenseType = if (licenseType.isBlank()) null else licenseType
                )

                bookingViewModel.bookSlot(booking)
                slotViewModel.insert(slot.copy(isBooked = true))
                Toast.makeText(requireContext(), "Booking confirmed!", Toast.LENGTH_SHORT).show()

                // Clear inputs
                fullNameInput.text.clear()
                vehicleTypeInput.text.clear()
                emailInput.text.clear()
                licenseInput.text.clear()
                selectedSlot = null
            }
        }

        return view
    }
}