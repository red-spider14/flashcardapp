package com.example.flashcardapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Récupérer les TextViews
        val questionTextView = findViewById<TextView>(R.id.question)
        val reponseTextView = findViewById<TextView>(R.id.reponse)

        // Quand on clique sur la question
        questionTextView.setOnClickListener {
            questionTextView.visibility = View.INVISIBLE   // cacher la question
            reponseTextView.visibility = View.VISIBLE     // afficher la réponse
        }

        // (Optionnel) Si tu veux aussi que cliquer sur la réponse ramène à la question
        reponseTextView.setOnClickListener {
            reponseTextView.visibility = View.INVISIBLE   // cacher la réponse
            questionTextView.visibility = View.VISIBLE    // réafficher la question
        }
    }
}
