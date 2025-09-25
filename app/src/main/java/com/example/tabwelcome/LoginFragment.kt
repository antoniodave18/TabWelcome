package com.example.tabwelcome

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.example.tabwelcome.databinding.FragmentLoginBinding
import com.google.android.material.tabs.TabLayoutMediator

class LoginFragment : Fragment() {
    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnLogin.setOnClickListener {
            val username = binding.edtUsernameLogin.text.toString()
            val password = binding.edtPasswordLogin.text.toString()

            if (username.isNotEmpty() && password.isNotEmpty()) {
                // For practice purpose, no actual authentication
                (activity as? MainActivity)?.setLoggedIn(username)
            } else {
                Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }

        binding.txtRegister.setOnClickListener {
            // Switch to Register tab
            val tabLayout = (activity as MainActivity).findViewById<com.google.android.material.tabs.TabLayout>(R.id.tab_layout)
            val viewPager = (activity as MainActivity).findViewById<androidx.viewpager2.widget.ViewPager2>(R.id.view_pager)
            viewPager.currentItem = 0
        }

        // Add checkbox functionality
        binding.cbRememberMe.setOnCheckedChangeListener { _, _ ->
            // No implementation for practice app
        }

        binding.txtForgotPassword.setOnClickListener {
            Toast.makeText(context, "Forgot password clicked", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}