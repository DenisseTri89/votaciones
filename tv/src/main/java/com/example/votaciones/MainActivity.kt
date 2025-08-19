package com.example.votaciones

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.votaciones.shared.Vote
import android.animation.ObjectAnimator


class MainActivity : AppCompatActivity() {

    private lateinit var txtPadrino: TextView
    private lateinit var txtTitanic: TextView
    private lateinit var txtInception: TextView
    private lateinit var progressPadrino: ProgressBar
    private lateinit var progressTitanic: ProgressBar
    private lateinit var progressInception: ProgressBar
    private lateinit var percentPadrino: TextView
    private lateinit var percentTitanic: TextView
    private lateinit var percentInception: TextView

    private lateinit var bg: ImageView

    private val handler = Handler(Looper.getMainLooper())
    private val updateTask = object : Runnable {
        override fun run() {
            updateVotes()
            handler.postDelayed(this, 700)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txtPadrino = findViewById(R.id.txtPadrino)
        txtTitanic = findViewById(R.id.txtTitanic)
        txtInception = findViewById(R.id.txtInception)
        progressPadrino = findViewById(R.id.progressPadrino)
        progressTitanic = findViewById(R.id.progressTitanic)
        progressInception = findViewById(R.id.progressInception)
        percentPadrino = findViewById(R.id.percentPadrino)
        percentTitanic = findViewById(R.id.percentTitanic)
        percentInception = findViewById(R.id.percentInception)

        bg = findViewById(R.id.bgImage)

        Vote.resetVotes() // reset when opening TV app
    }

    override fun onResume() {
        super.onResume()
        handler.post(updateTask)
    }

    override fun onPause() {
        super.onPause()
        handler.removeCallbacks(updateTask)
    }

    private fun updateVotes() {
        val (padrino, titanic, inception) = VoteData.getVotes()
        val total = (padrino + titanic + inception).takeIf { it > 0 } ?: 1

        txtPadrino.text = "El Padrino $padrino votos"
        txtTitanic.text = "Titanic $titanic votos"
        txtInception.text = "Inception $inception votos"

        val progressPadrinoValue = (padrino * 100 / total)
        val progressTitanicValue = (titanic * 100 / total)
        val progressInceptionValue = (inception * 100 / total)

        // Animar barras de progreso
        ObjectAnimator.ofInt(progressPadrino, "progress", progressPadrino.progress, progressPadrinoValue)
            .setDuration(500).start()
        ObjectAnimator.ofInt(progressTitanic, "progress", progressTitanic.progress, progressTitanicValue)
            .setDuration(500).start()
        ObjectAnimator.ofInt(progressInception, "progress", progressInception.progress, progressInceptionValue)
            .setDuration(500).start()

        // Actualizar los porcentajes de texto
        percentPadrino.text = "$progressPadrinoValue%"
        percentTitanic.text = "$progressTitanicValue%"
        percentInception.text = "$progressInceptionValue%"
    }