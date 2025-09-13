package com.example.flashcardapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import android.content.Intent

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Récupérer les TextViews
        val questionTextView = findViewById<TextView>(R.id.question)
        val reponseTextView = findViewById<TextView>(R.id.Answer)
        val option1TextView = findViewById<TextView>(R.id.option1)
        val option2TextView = findViewById<TextView>(R.id.option2)
        val option3TextView = findViewById<TextView>(R.id.option3)
        val voirImageView = findViewById<ImageView>(R.id.voir)
        val cacherImageView = findViewById<ImageView>(R.id.cacher)
        val fond = findViewById<RelativeLayout>(R.id.main)
        val buttonAddQuestion = findViewById<ImageView>(R.id.add)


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
        voirImageView.setOnClickListener {
            option1TextView.visibility=View.VISIBLE
            option2TextView.visibility=View.VISIBLE
            option3TextView.visibility=View.VISIBLE
            voirImageView.visibility = View.INVISIBLE
            cacherImageView.visibility = View.VISIBLE
        }
        cacherImageView.setOnClickListener {
            option1TextView.visibility=View.INVISIBLE
            option2TextView.visibility=View.INVISIBLE
            option3TextView.visibility=View.INVISIBLE
            voirImageView.visibility = View.VISIBLE
            cacherImageView.visibility = View.INVISIBLE
            option1TextView.setBackgroundDrawable(getResources().getDrawable(R.drawable.option_background))
            option2TextView.setBackgroundDrawable(getResources().getDrawable(R.drawable.option_background))
            option3TextView.setBackgroundDrawable(getResources().getDrawable(R.drawable.option_background))

        }
        option1TextView.setOnClickListener {
            option1TextView.setBackgroundDrawable(getResources().getDrawable(R.drawable.bonne_reponse_background))
            option2TextView.setBackgroundDrawable(getResources().getDrawable(R.drawable.option_background))
            option3TextView.setBackgroundDrawable(getResources().getDrawable(R.drawable.option_background))



        }
        option2TextView.setOnClickListener {
            option1TextView.setBackgroundDrawable(getResources().getDrawable(R.drawable.bonne_reponse_background))
            option2TextView.setBackgroundDrawable(getResources().getDrawable(R.drawable.mauvaise_reponse_background))
            option3TextView.setBackgroundDrawable(getResources().getDrawable(R.drawable.option_background))


        }
        option3TextView.setOnClickListener {
            option1TextView.setBackgroundDrawable(getResources().getDrawable(R.drawable.bonne_reponse_background))
            option3TextView.setBackgroundDrawable(getResources().getDrawable(R.drawable.mauvaise_reponse_background))
            option2TextView.setBackgroundDrawable(getResources().getDrawable(R.drawable.option_background))
        }

        fond.setOnClickListener {
            option1TextView.setBackgroundDrawable(getResources().getDrawable(R.drawable.option_background))
            option2TextView.setBackgroundDrawable(getResources().getDrawable(R.drawable.option_background))
            option3TextView.setBackgroundDrawable(getResources().getDrawable(R.drawable.option_background))

        }


            fun launchcomposeView() {
                val i = Intent (this, AddQuestion::class.java)
                startActivity(i)
            }
        buttonAddQuestion.setOnClickListener {
            launchcomposeView()
        }
    }
}
