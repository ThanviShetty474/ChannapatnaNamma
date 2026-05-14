package com.example.channapatnanamma.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.channapatnanamma.R
import com.example.channapatnanamma.adapters.CatalogAdapter
import com.example.channapatnanamma.models.ToyModel

class CatalogActivity : AppCompatActivity() {

    private lateinit var recyclerCatalog: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_catalog)

        recyclerCatalog = findViewById(R.id.recyclerCatalog)

        recyclerCatalog.layoutManager =
            LinearLayoutManager(this)

        val toyList = listOf(

            ToyModel(
                "Wooden Elephant",
                "Ramesh Kumar",
                "₹799",
                R.drawable.elephant
            ),

            ToyModel(
                "Rocking Horse",
                "Lakshmi Devi",
                "₹1199",
                R.drawable.horse
            ),

            ToyModel(
                "Wooden Puzzle",
                "Suresh Crafts",
                "₹499",
                R.drawable.elephant
            )
        )

        val adapter = CatalogAdapter(toyList)

        recyclerCatalog.adapter = adapter
    }
}
