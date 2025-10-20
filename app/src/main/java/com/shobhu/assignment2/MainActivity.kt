package com.shobhu.assignment2

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.graphics.Color

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textview = findViewById<TextView>(R.id.textview)
        val button = findViewById<Button>(R.id.button)

        var counter = 0
        val array = arrayOf(Color.RED, Color.GREEN, Color.BLUE)
        button.setOnClickListener {
            textview.setTextColor(array[counter])
            counter = counter + 1
            if (counter == 3) {
                counter = 0
            }
        }
    }
}