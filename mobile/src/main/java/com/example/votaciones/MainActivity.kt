package com.example.votaciones

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnMovie1: Button = findViewById(R.id.btnMovie1)
        val btnMovie2: Button = findViewById(R.id.btnMovie2)
        val btnMovie3: Button = findViewById(R.id.btnMovie3)

        btnMovie1.setOnClickListener { vote("El Padrino") }
        btnMovie2.setOnClickListener { vote("Titanic") }
        btnMovie3.setOnClickListener { vote("Inception") }
    }

    private fun vote(movie: String) {
        VoteData.addVote(movie)
        Toast.makeText(this, "Voto registrado para $movie", Toast.LENGTH_SHORT).show()
    }
}
