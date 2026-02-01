package com.example.ex1
import android.widget.LinearLayout
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        var bfs : Float = 5.0f
        val font : TextView = findViewById<TextView>(R.id.font)
        val mainLayout = findViewById<LinearLayout>(R.id.main)
        val button = findViewById<Button>(R.id.button)
        val button2 = findViewById<Button>(R.id.button2)
        val button3 = findViewById<Button>(R.id.button3)
        button.setOnClickListener {
            mainLayout.setBackgroundColor(Color.CYAN)
        }
        button2.setOnClickListener {
            bfs = bfs+5
            font.setTextSize(bfs)
        }
        button3.setOnClickListener {
            font.setTextColor(Color.RED)
        }

    }
}