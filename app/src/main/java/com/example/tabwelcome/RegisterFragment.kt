package com.example.tabwelcome

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.example.tabwelcome.databinding.FragmentRegisterBinding

class RegisterFragment : Fragment() {
    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRegisterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnRegister.setOnClickListener {
            val username = binding.edtUsername.text.toString()
            val email = binding.edtEmail.text.toString()
            val phone = binding.edtPhone.text.toString()
            val password = binding.edtPassword.text.toString()

            if (username.isNotEmpty() && email.isNotEmpty() &&
                phone.isNotEmpty() && password.isNotEmpty()) {

                if (binding.cbTerms.isChecked) {
                    // Registration successful, switch to login tab
                    Toast.makeText(context, "Registration successful!", Toast.LENGTH_SHORT).show()
                    (activity as MainActivity).findViewById<androidx.viewpager2.widget.ViewPager2>(R.id.view_pager).currentItem = 1
                } else {
                    Toast.makeText(context, "Please agree to the terms and conditions", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }

        binding.txtLogin.setOnClickListener {
            // Switch to Login tab
            (activity as MainActivity).findViewById<androidx.viewpager2.widget.ViewPager2>(R.id.view_pager).currentItem = 1
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}