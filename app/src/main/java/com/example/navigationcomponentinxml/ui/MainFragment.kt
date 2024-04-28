package com.example.navigationcomponentinxml.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.findNavController
import com.example.navigationcomponentinxml.R
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainFragment : Fragment() {

    private lateinit var bottomNav: BottomNavigationView
    private lateinit var homeFragment: HomeFragment
    private lateinit var settingsFragment: SettingsFragment
    private lateinit var alarmFragment: AlarmFragment

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_main, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findNavController()

        initViews(view = view)

        loadFragment(homeFragment) // Load the home fragment initially
        bottomNav.setOnItemSelectedListener {
            try {
                when (it.itemId) {
                    R.id.home -> {
                        loadFragment(homeFragment)
                        true
                    }

                    R.id.search -> {
                        loadFragment(settingsFragment)
                        true
                    }

                    else -> {
                        loadFragment(alarmFragment)
                        true
                    }
                }
            } catch (e: Exception) {
                throw e
            }
        }
    }

    private fun loadFragment(fragment: Fragment) {
        val transaction = childFragmentManager.beginTransaction()
        transaction.replace(R.id.container, fragment)
        transaction.commit()
    }

    private fun initViews(view: View) {
        homeFragment = HomeFragment()
        settingsFragment = SettingsFragment()
        alarmFragment = AlarmFragment()
        bottomNav = view.findViewById(R.id.btmNavBar)
    }
}