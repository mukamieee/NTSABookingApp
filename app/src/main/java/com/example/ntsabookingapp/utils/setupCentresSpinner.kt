package com.example.ntsabookingapp.utils

import android.content.Context
import android.widget.ArrayAdapter
import android.widget.Spinner
import com.example.ntsabookingapp.data.model.TestCentre

/**
 * Populates a Spinner with TestCentre objects.
 * Returns the selected TestCentre when an item is selected.
 */
fun Spinner.setupCentresSpinner(
    context: Context,
    centres: List<TestCentre>,
    onSelected: (TestCentre) -> Unit
) {
    val centreNames = centres.map { "${it.id}: ${it.name}" }
    val adapter = ArrayAdapter(context, android.R.layout.simple_spinner_item, centreNames)
    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
    this.adapter = adapter

    this.setOnItemSelectedListener(object : android.widget.AdapterView.OnItemSelectedListener {
        override fun onItemSelected(parent: android.widget.AdapterView<*>, view: android.view.View?, position: Int, id: Long) {
            val selectedCentre = centres[position]
            onSelected(selectedCentre)
        }

        override fun onNothingSelected(parent: android.widget.AdapterView<*>) {}
    })
}