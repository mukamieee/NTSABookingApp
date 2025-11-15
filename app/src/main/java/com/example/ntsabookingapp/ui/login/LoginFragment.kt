package com.example.ntsabookingapp.ui.login

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.ntsabookingapp.R
import com.example.ntsabookingapp.data.model.User
import com.example.ntsabookingapp.viewmodel.UserViewModel
import kotlinx.coroutines.launch
import com.example.ntsabookingapp.ui.manager.ManagerDashboardFragment
import com.example.ntsabookingapp.ui.admin.AdminDashboardFragment
import com.example.ntsabookingapp.ui.applicant.ApplicantDashboardFragment

class LoginFragment : Fragment() {

    private val viewModel: UserViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_login, container, false)

        val usernameInput = view.findViewById<EditText>(R.id.editTextUsername)
        val passwordInput = view.findViewById<EditText>(R.id.editTextPassword)
        val loginButton = view.findViewById<Button>(R.id.buttonLogin)
        val registerButton = view.findViewById<Button>(R.id.buttonRegister)

        val roleSpinner = view.findViewById<Spinner>(R.id.spinnerRole)

// Populate dropdown
        val roles = listOf("applicant", "manager", "admin")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, roles)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        roleSpinner.adapter = adapter

        // Register a default role (for demo, applicant)
        registerButton.setOnClickListener {
            val username = usernameInput.text.toString()
            val password = passwordInput.text.toString()

            if (username.isNotEmpty() && password.isNotEmpty()) {
                val selectedRole = roleSpinner.selectedItem.toString()
                val user = User(username = username, password = password, role = selectedRole)
                viewModel.registerUser(user)
                Toast.makeText(requireContext(), "User registered!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(requireContext(), "Fill all fields", Toast.LENGTH_SHORT).show()
            }
        }

        // Login logic
        loginButton.setOnClickListener {
            val username = usernameInput.text.toString()
            val password = passwordInput.text.toString()

            if (username.isNotEmpty() && password.isNotEmpty()) {
                lifecycleScope.launch {
                    val user = viewModel.loginUser(username, password)
                    if (user != null) {
                        Toast.makeText(requireContext(), "Login success (${user.role})", Toast.LENGTH_SHORT).show()

                        when (user.role) {
                            "manager" -> navigateTo(ManagerDashboardFragment())
                            "admin" -> navigateTo(AdminDashboardFragment())
                            else -> navigateTo(ApplicantDashboardFragment(user.username))
                        }
                    } else {
                        Toast.makeText(requireContext(), "Invalid credentials", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }

        return view
    }

    private fun navigateTo(fragment: Fragment) {
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }
}