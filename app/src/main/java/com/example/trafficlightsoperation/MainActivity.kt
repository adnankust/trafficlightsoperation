package com.example.trafficlightsoperation

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var tvLight: TextView
    private lateinit var btnNext: Button

    private val lights = listOf(
        Light("Stop", Color.RED),
        Light("WAIT", Color.YELLOW),
        Light("Go", Color.GREEN)
    )

    private var currentIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        tvLight = findViewById(R.id.tvLight)
        btnNext = findViewById(R.id.btnNext)

        btnNext.setOnClickListener {
            currentIndex = (currentIndex + 1) % lights.size
            val light = lights[currentIndex]
            tvLight.text = light.colorName
            tvLight.setBackgroundColor(light.colorCode)
            if(light.colorCode == Color.GREEN || light.colorCode == Color.YELLOW) {
                tvLight.setTextColor(Color.BLACK)
            } else {
                tvLight.setTextColor(Color.WHITE)
            }
        }
    }
}