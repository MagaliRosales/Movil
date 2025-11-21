package com.example.movil

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class coordi : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_coordi)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnregtutores= findViewById<Button>(R.id.btnregtutores)

        btnregtutores.setOnClickListener{
            val intent= Intent(this, regtutores::class.java)
            startActivity(intent)
        }

        val btnregestuduantes= findViewById<Button>(R.id.btnregestuduantes)

        btnregestuduantes.setOnClickListener{
            val intent= Intent(this, regestudiantes::class.java)
            startActivity(intent)
        }
    }
}