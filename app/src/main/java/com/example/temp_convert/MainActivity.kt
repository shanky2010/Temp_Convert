package com.example.temp_convert

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val input = findViewById<EditText>(R.id.valueInput)
        val btnF = findViewById<Button>(R.id.toFBtn)
        val btnC = findViewById<Button>(R.id.toCBtn)
        val result = findViewById<TextView>(R.id.showResult)
        btnF.setOnClickListener {
            val txt = input.text.toString()
            if (txt == "") {
                Toast.makeText(this, "Enter value", Toast.LENGTH_SHORT).show()
            } else {
                val c = txt.toDouble()
                val f = (c * 9/5) + 32
                result.text = "F = " + f
            }
        }
        btnC.setOnClickListener {
            val txt = input.text.toString()
            if (txt == "") {
                Toast.makeText(this, "Enter value", Toast.LENGTH_SHORT).show()
            } else {
                val f = txt.toDouble()
                val c = (f - 32) * 5/9
                result.text = "C = " + c
            }
        }
    }
}