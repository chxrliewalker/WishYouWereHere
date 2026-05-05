package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val locations = listOf(
        Location("Fremantle Prison", "Fremantle, Western Australia", "12/03/2024", 3f, R.drawable.freotraino),
        Location("Cottesloe Beach", "Cottesloe, Western Australia", "28/01/2025", 5.0f, R.drawable.cottbeach),
        Location("Optus Stadium", "Perth, Western Australia", "06/07/2024", 4.0f, R.drawable.optusstadium),
        Location("Rottnest Island", "Rottnest Island, Western Australia", "15/12/2023", 4.3f, R.drawable.rotto)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        bindLocation(0, R.id.ivFremantle, R.id.tvFremantleName, R.id.rbFremantle)
        bindLocation(1, R.id.ivCottesloe, R.id.tvCottesloeName, R.id.rbCottesloe)
        bindLocation(2, R.id.ivOptusStadium, R.id.tvOptusStadiumName, R.id.rbOptusStadium)
        bindLocation(3, R.id.ivRottnest, R.id.tvRottnestName, R.id.rbRottnest)
    }

    private fun bindLocation(index: Int, imageId: Int, nameId: Int, ratingId: Int) {
        val location = locations[index]

        findViewById<ImageView>(imageId).apply {
            setImageResource(location.imageResId)
            setOnClickListener { launchDetail(location) }
        }

        findViewById<TextView>(nameId).apply {
            text = location.name
        }

        findViewById<RatingBar>(ratingId).apply {
            rating = location.rating
        }
    }

    private fun launchDetail(location: Location) {
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("location", location as android.os.Parcelable)
        startActivity(intent)
    }
}