package com.example.ntsabookingapp.ui.admin

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.ntsabookingapp.R
import com.example.ntsabookingapp.data.model.TimeSlot
import com.example.ntsabookingapp.ui.SlotAdapter
import com.example.ntsabookingapp.viewmodel.TestCentreViewModel
import com.example.ntsabookingapp.viewmodel.TimeSlotViewModel

class AdminDashboardFragment : Fragment() {

    private val viewModel: TimeSlotViewModel by viewModels()
    private val testCentreViewModel: TestCentreViewModel by viewModels()
    private lateinit var adapter: SlotAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_admin_dashboard, container, false)

        val dateInput = view.findViewById<EditText>(R.id.editTextDate)
        val timeInput = view.findViewById<EditText>(R.id.editTextTime)
        val centreSpinner = view.findViewById<Spinner>(R.id.spinnerCentres)
        val addButton = view.findViewById<Button>(R.id.buttonAddSlot)
        val viewBookingsButton = view.findViewById<Button>(R.id.buttonViewBookings)
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewSlots)

        adapter = SlotAdapter()
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // Show existing slots
        viewModel.getAvailableSlots().observe(viewLifecycleOwner) { slots ->
            adapter.setSlots(slots)
        }

        // Populate spinner with centres
        testCentreViewModel.allTestCentres.observe(viewLifecycleOwner) { centres ->
            val centreNames = centres.map { "${it.id}: ${it.name}" }
            val spinnerAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, centreNames)
            spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            centreSpinner.adapter = spinnerAdapter
        }

        // Add slot
        addButton.setOnClickListener {
            val date = dateInput.text.toString()
            val time = timeInput.text.toString()

            val pos = centreSpinner.selectedItemPosition
            val centre = testCentreViewModel.allTestCentres.value?.getOrNull(pos)
            val centreId = centre?.id ?: 0

            if (date.isNotEmpty() && time.isNotEmpty() && centreId > 0) {
                val slot = TimeSlot(centreId = centreId, date = date, time = time)
                viewModel.insert(slot)

                dateInput.text.clear()
                timeInput.text.clear()
            } else {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }

        // Navigate to admin bookings list
        viewBookingsButton.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, AdminBookingsFragment())
                .addToBackStack(null)
                .commit()
        }

        return view
    }
}