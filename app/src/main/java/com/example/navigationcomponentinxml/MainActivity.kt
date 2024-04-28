package com.example.navigationcomponentinxml

import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController

class MainActivity : AppCompatActivity(R.layout.activity_main) {

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.app_nav)
        return navController.navigateUp() || super.onSupportNavigateUp()
    }

}