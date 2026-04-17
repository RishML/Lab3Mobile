package com.maksimova.lab3mobile

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.maksimova.lab3mobile.data.Tip

class DetailActivity : AppCompatActivity() {
    @Suppress("DEPRECATION")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val tip = intent.getSerializableExtra("tip") as Tip

        val dayNumber: TextView = findViewById(R.id.tvDetailDay)
        val title: TextView = findViewById(R.id.tvDetailTitle)
        val image: ImageView = findViewById(R.id.ivDetailImage)
        val fullDescription: TextView = findViewById(R.id.tvFullDescription)

        val dayPrefix = getString(R.string.day_prefix)
        dayNumber.text = "$dayPrefix ${tip.dayNumber}"
        title.text = tip.title
        image.setImageResource(tip.imageResId)
        fullDescription.text = tip.fullDescription

        // Показываем стрелку "Назад"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setTitle(tip.title)
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}