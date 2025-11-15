package com.example.ntsabookingapp.ui.manager

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.ntsabookingapp.R
import com.example.ntsabookingapp.data.model.TestCentre
import com.example.ntsabookingapp.ui.testcentre.TestCentreAdapter
import com.example.ntsabookingapp.viewmodel.TestCentreViewModel

class ManagerDashboardFragment : Fragment() {

    private val viewModel: TestCentreViewModel by viewModels()
    private lateinit var adapter: TestCentreAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_manager_dashboard, container, false)

        val nameInput = view.findViewById<EditText>(R.id.editTextName)
        val locationInput = view.findViewById<EditText>(R.id.editTextLocation)
        val capacityInput = view.findViewById<EditText>(R.id.editTextCapacity)
        val addButton = view.findViewById<Button>(R.id.buttonAddCentre)
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewCentres)

        adapter = TestCentreAdapter()
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // Observe test centres from ViewModel
        viewModel.allTestCentres.observe(viewLifecycleOwner) { centres ->
            adapter.setCentres(centres)
        }

        // Add new centre
        addButton.setOnClickListener {
            val name = nameInput.text.toString()
            val location = locationInput.text.toString()
            val capacity = capacityInput.text.toString().toIntOrNull() ?: 0

            if (name.isNotEmpty() && location.isNotEmpty()) {
                val centre = TestCentre(name = name, location = location, capacity = capacity)
                viewModel.insert(centre)

                nameInput.text.clear()
                locationInput.text.clear()
                capacityInput.text.clear()
            }
        }

        return view
    }
}