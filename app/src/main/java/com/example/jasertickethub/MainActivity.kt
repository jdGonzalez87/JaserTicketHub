package com.example.jasertickethub

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// Jaser Daniel Gonzalez
// Ticket Hub App
// 11/29/2026
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val spinner = findViewById<Spinner>(R.id.spnEvents)
        val events = arrayOf(
            "Pop Music Festival",
            "Jazz Music Festival",
            "Country Music Festival"
        )
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            events
        )
        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )
        spinner.adapter = adapter
        val btnCalculate =
            findViewById<Button>(R.id.btnCalculate)
        btnCalculate.setOnClickListener {
            val txtTickets =
                findViewById<EditText>(R.id.txtTickets)
            val txtResult =
                findViewById<TextView>(R.id.txtResult)
            val input =
                txtTickets.text.toString()
            if (input.isEmpty()) {
                Toast.makeText(
                    this,
                    "Please enter the number of tickets.",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }
            val tickets = input.toInt()
            val pricePerTicket =
                when (spinner.selectedItem.toString()) {
                    "Pop Music Festival" -> 49.99
                    "Jazz Music Festival" -> 45.99
                    else -> 42.99
                }
            val totalCost =
                tickets * pricePerTicket
            txtResult.text =
                String.format(
                "Total Cost: $%.2f",
                    totalCost
                )
        }
    }
}