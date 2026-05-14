package com.example.channapatnanamma.activities

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.channapatnanamma.R
import com.google.firebase.database.*

class VerifyToyActivity : AppCompatActivity() {

    private lateinit var toyIdEdit: EditText
    private lateinit var verifyButton: Button
    private lateinit var resultText: TextView
    private lateinit var toyImage: ImageView

    private lateinit var database: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_verify_toy)

        toyIdEdit = findViewById(R.id.editToyId)
        verifyButton = findViewById(R.id.btnVerify)
        resultText = findViewById(R.id.textResult)
        toyImage = findViewById(R.id.toyImage)

        database = FirebaseDatabase
            .getInstance("https://channapatnanamma-ee799-default-rtdb.asia-southeast1.firebasedatabase.app/")
            .getReference("toys")

        verifyButton.setOnClickListener {

            val toyId = toyIdEdit.text.toString().trim()

            if (toyId.isEmpty()) {
                resultText.text = "Please enter Toy ID"
                return@setOnClickListener
            }

            database.child(toyId)
                .addListenerForSingleValueEvent(object : ValueEventListener {

                    override fun onDataChange(snapshot: DataSnapshot) {

                        if (snapshot.exists()) {

                            val artisan =
                                snapshot.child("artisanName").value.toString()

                            val toy =
                                snapshot.child("toyName").value.toString()

                            resultText.text =
                                "✅ Authentic Channapatna Toy\n\nToy: $toy\nArtisan: $artisan"

                            toyImage.visibility = ImageView.VISIBLE

                            if (toy == "Wooden Elephant") {
                                toyImage.setImageResource(R.drawable.elephant)
                            }
                            else if (toy == "Rocking Horse") {
                                toyImage.setImageResource(R.drawable.horse)
                            }

                        } else {

                            resultText.text =
                                "❌ Invalid Toy ID\n\nThis product may not be authentic."

                            toyImage.visibility = ImageView.GONE
                        }
                    }

                    override fun onCancelled(error: DatabaseError) {

                        resultText.text = "Database Error"
                    }
                })
        }
    }
}
