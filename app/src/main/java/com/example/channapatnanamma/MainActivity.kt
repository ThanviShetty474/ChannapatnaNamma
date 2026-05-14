package com.example.channapatnanamma

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.example.channapatnanamma.activities.CatalogActivity
import com.example.channapatnanamma.activities.HowMadeActivity
import com.example.channapatnanamma.activities.MeetMakerActivity
import com.example.channapatnanamma.activities.VerifyToyActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val verifyCard = findViewById<CardView>(R.id.cardVerify)
        val howMadeCard = findViewById<CardView>(R.id.cardHowMade)
        val meetMakerCard = findViewById<CardView>(R.id.cardMeetMaker)
        val catalogCard = findViewById<CardView>(R.id.cardCatalog)

        verifyCard.setOnClickListener {
            startActivity(Intent(this, VerifyToyActivity::class.java))
        }

        howMadeCard.setOnClickListener {
            startActivity(Intent(this, HowMadeActivity::class.java))
        }

        meetMakerCard.setOnClickListener {
            startActivity(Intent(this, MeetMakerActivity::class.java))
        }

        catalogCard.setOnClickListener {
            startActivity(Intent(this, CatalogActivity::class.java))
        }
    }
}

