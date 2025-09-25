package com.example.tabwelcome

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.tabwelcome.databinding.ActivityMainBinding
import com.google.android.material.tabs.TabLayoutMediator
import com.example.tabwelcome.RegisterFragment
import com.example.tabwelcome.LoginFragment

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val loginState = "LOGIN_STATE"
    private var isLoggedIn = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Restore login state if available
        if (savedInstanceState != null) {
            isLoggedIn = savedInstanceState.getBoolean(loginState, false)
        }

        updateUI()
    }

    private fun updateUI() {
        if (isLoggedIn) {
            // Show welcome screen
            binding.tabLayout.visibility = View.GONE
            binding.viewPager.visibility = View.GONE
            binding.welcomeLayout.visibility = View.VISIBLE
            binding.tvAppTitle.text = "Welcome"

            // Show options menu
            setSupportActionBar(binding.toolbar)
            supportActionBar?.setDisplayShowTitleEnabled(false)
        } else {
            // Show login/register tabs
            binding.tabLayout.visibility = View.VISIBLE
            binding.viewPager.visibility = View.VISIBLE
            binding.welcomeLayout.visibility = View.GONE
            binding.tvAppTitle.text = "TabWelcome"

            setupTabs()
        }
    }

    private fun setupTabs() {
        val adapter = AuthPagerAdapter(this)
        binding.viewPager.adapter = adapter

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = when(position) {
                0 -> "Register"
                1 -> "Login"
                else -> null
            }
        }.attach()
    }

    fun setLoggedIn(username: String) {
        isLoggedIn = true
        binding.tvUsername.text = "Hello, $username!"
        updateUI()
    }

    fun logout() {
        isLoggedIn = false
        updateUI()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        if (isLoggedIn) {
            menuInflater.inflate(R.menu.main_menu, menu)
        }
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_logout -> {
                logout()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putBoolean(loginState, isLoggedIn)
        super.onSaveInstanceState(outState)
    }

    private class AuthPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
        override fun getItemCount(): Int = 2

        override fun createFragment(position: Int): Fragment {
            return when (position) {
                0 -> RegisterFragment()
                1 -> LoginFragment()
                else -> throw IllegalStateException("Invalid position $position")
            }
        }
    }
}