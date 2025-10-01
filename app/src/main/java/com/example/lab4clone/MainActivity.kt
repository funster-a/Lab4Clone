package com.example.lab4clone

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var tvGreeting: TextView
    private lateinit var btnGreet: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etName = findViewById(R.id.etName)
        tvGreeting = findViewById(R.id.tvGreeting)
        btnGreet = findViewById(R.id.btnGreet)

        btnGreet.setOnClickListener {
            val name = etName.text?.toString()?.trim().orEmpty()

            if (name.isEmpty()) {
                Toast.makeText(
                    this,
                    getString(R.string.enter_name_msg),
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                tvGreeting.text = getString(R.string.greeting_format, name)
            }
        }
    }
}