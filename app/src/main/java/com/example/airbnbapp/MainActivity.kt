package com.example.airbnbapp

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val searchBar = findViewById<LinearLayout>(R.id.searchBarPill)
        val btnReserve = findViewById<Button>(R.id.btnReserve)
        val btnExplore = findViewById<Button>(R.id.btnExplore)

        searchBar.setOnClickListener {
            Toast.makeText(this, "Search clicked", Toast.LENGTH_SHORT).show()
        }

        btnReserve.setOnClickListener {
            Toast.makeText(this, "Reservation started!", Toast.LENGTH_SHORT).show()
        }

        btnExplore.setOnClickListener {
            Toast.makeText(this, "Exploring all stays...", Toast.LENGTH_SHORT).show()
        }
    }
}
