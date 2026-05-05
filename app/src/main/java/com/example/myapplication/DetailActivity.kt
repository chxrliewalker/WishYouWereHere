package com.example.myapplication

import android.os.Bundle
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Unpack the Location object from the intent
        val location = intent.getParcelableExtra<Location>("location")

        // Bind data to views
        location?.let {
            findViewById<ImageView>(R.id.detailImage).setImageResource(it.imageResId)
            findViewById<TextView>(R.id.detailName).text = it.name
            findViewById<TextView>(R.id.detailCity).text = it.city
            findViewById<TextView>(R.id.detailDate).text = it.dateLastVisit
            findViewById<RatingBar>(R.id.detailRating).apply {
                rating = it.rating
            }
        }
    }
}