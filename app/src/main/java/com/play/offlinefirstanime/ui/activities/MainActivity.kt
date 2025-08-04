package com.play.offlinefirstanime.ui.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.play.offlinefirstanime.R
import com.play.offlinefirstanime.databinding.ActivityMainBinding
import com.play.offlinefirstanime.ui.fragments.BookmarksFragment
import com.play.offlinefirstanime.ui.fragments.HomeFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        val navController =
            binding.fragmentContainerView.getFragment<NavHostFragment>().navController

        // Connect BottomNavigationView with NavController
        binding.btmNavView.setupWithNavController(navController)

        /** Why do we use btmNavView.setupWithNavController instead of manually setup fragment and begin transaction like traditionally?
         *  What it does: This is a Kotlin extension function that automatically:

        Syncs BottomNavigationView selection with current destination

        Handles navigation when items are clicked

        Maintains separate back stacks for each tab

        Preserves fragment state when switching tabs so no reload of API / local db when switched to and fro. **/
    }
}