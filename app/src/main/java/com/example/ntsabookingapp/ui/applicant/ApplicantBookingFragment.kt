package com.example.ntsabookingapp.ui.applicant

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.ntsabookingapp.R
import com.example.ntsabookingapp.data.model.Booking
import com.example.ntsabookingapp.data.model.TimeSlot
import com.example.ntsabookingapp.ui.SlotAdapter
import com.example.ntsabookingapp.viewmodel.BookingViewModel
import com.example.ntsabookingapp.viewmodel.TestCentreViewModel
import com.example.ntsabookingapp.viewmodel.TimeSlotViewModel
import kotlinx.coroutines.launch
import com.example.ntsabookingapp.utils.setupCentresSpinner


class ApplicantBookingFragment(private val username: String = "defaultUser") : Fragment() {

    private val slotViewModel: TimeSlotViewModel by viewModels()
    private val bookingViewModel: BookingViewModel by viewModels()
    private val testCentreViewModel: TestCentreViewModel by viewModels()
    private lateinit var slotAdapter: SlotAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_applicant_booking, container, false)

        val fullNameInput = view.findViewById<EditText>(R.id.editTextFullName)
        val vehicleTypeInput = view.findViewById<EditText>(R.id.editTextVehicleType)
        val emailInput = view.findViewById<EditText>(R.id.editTextEmail)
        val licenseInput = view.findViewById<EditText>(R.id.editTextLicense)
        val centreSpinner = view.findViewById<Spinner>(R.id.spinnerCentres)
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewAvailableSlots)

        val bookButton = view.findViewById<Button>(R.id.buttonBookSlot)

        var selectedSlot: TimeSlot? = null

        slotAdapter = SlotAdapter { slot ->
            // Save selected slot temporarily
            selectedSlot = slot
        }

        recyclerView.adapter = slotAdapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())



        // Populate centres
        testCentreViewModel.allTestCentres.observe(viewLifecycleOwner) { centres ->
            val centreNames = centres.map { "${it.id}: ${it.name}" }
            val spinnerAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, centreNames)
            spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            centreSpinner.adapter = spinnerAdapter
        }

        // Load slots for selected centre
        testCentreViewModel.allTestCentres.observe(viewLifecycleOwner) { centres ->
            centreSpinner.setupCentresSpinner(requireContext(), centres) { selectedCentre ->
                val centreId = selectedCentre.id
                slotViewModel.getSlotsForCentre(centreId).observe(viewLifecycleOwner) { slots ->
                    slotAdapter.setSlots(slots.filter { !it.isBooked })
                }
            }
        }

        // Booking button
        bookButton.setOnClickListener {
            val fullName = fullNameInput.text.toString()
            val vehicleType = vehicleTypeInput.text.toString()
            val email = emailInput.text.toString()
            val license = licenseInput.text.toString()

            if (fullName.isEmpty() || vehicleType.isEmpty() || selectedSlot == null) {
                Toast.makeText(requireContext(), "Please fill all fields and select a slot", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                val canBook = bookingViewModel.canBook(username).value ?: true
                if (!canBook) {
                    Toast.makeText(requireContext(), "You already have a booking", Toast.LENGTH_SHORT).show()
                    return@launch
                }

                val slot = selectedSlot!!
                val booking = Booking(
                    applicantUsername = username,
                    fullName = fullName,
                    vehicleType = vehicleType,
                    slotId = slot.id,
                    centreId = slot.centreId,
                    email = email,
                    licenseType = license
                )

                bookingViewModel.bookSlot(booking)
                slotViewModel.insert(slot.copy(isBooked = true)) // mark slot as booked

                Toast.makeText(requireContext(), "Booking confirmed!", Toast.LENGTH_SHORT).show()

                // Clear fields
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