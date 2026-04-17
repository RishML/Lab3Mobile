package com.maksimova.lab3mobile

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.maksimova.lab3mobile.data.Tip

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TipAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val tipsList = generateTipsList()
        adapter = TipAdapter(tipsList) { tip ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("tip", tip)
            startActivity(intent)
        }
        recyclerView.adapter = adapter
    }

    private fun generateTipsList(): List<Tip> {
        return listOf(
            Tip(1, getString(R.string.tip1_title), getString(R.string.tip1_short), getString(R.string.tip1_full), R.drawable.workspace),
            Tip(2, getString(R.string.tip2_title), getString(R.string.tip2_short), getString(R.string.tip2_full), R.drawable.schedule),
            Tip(3, getString(R.string.tip3_title), getString(R.string.tip3_short), getString(R.string.tip3_full), R.drawable.workoutfit),
            Tip(4, getString(R.string.tip4_title), getString(R.string.tip4_short), getString(R.string.tip4_full), R.drawable.morning),
            Tip(5, getString(R.string.tip5_title), getString(R.string.tip5_short), getString(R.string.tip5_full), R.drawable.tasklist),
            Tip(6, getString(R.string.tip6_title), getString(R.string.tip6_short), getString(R.string.tip6_full), R.drawable.pomodoro),
            Tip(7, getString(R.string.tip7_title), getString(R.string.tip7_short), getString(R.string.tip7_full), R.drawable.focus),
            Tip(8, getString(R.string.tip8_title), getString(R.string.tip8_short), getString(R.string.tip8_full), R.drawable.stretch),
            Tip(9, getString(R.string.tip9_title), getString(R.string.tip9_short), getString(R.string.tip9_full), R.drawable.lunch),
            Tip(10, getString(R.string.tip10_title), getString(R.string.tip10_short), getString(R.string.tip10_full), R.drawable.communication),
            Tip(11, getString(R.string.tip11_title), getString(R.string.tip11_short), getString(R.string.tip11_full), R.drawable.digitaldetox),
            Tip(12, getString(R.string.tip12_title), getString(R.string.tip12_short), getString(R.string.tip12_full), R.drawable.weeklyplan),
            Tip(13, getString(R.string.tip13_title), getString(R.string.tip13_short), getString(R.string.tip13_full), R.drawable.zoom),
            Tip(14, getString(R.string.tip14_title), getString(R.string.tip14_short), getString(R.string.tip14_full), R.drawable.notes),
            Tip(15, getString(R.string.tip15_title), getString(R.string.tip15_short), getString(R.string.tip15_full), R.drawable.learning),
            Tip(16, getString(R.string.tip16_title), getString(R.string.tip16_short), getString(R.string.tip16_full), R.drawable.exercise),
            Tip(17, getString(R.string.tip17_title), getString(R.string.tip17_short), getString(R.string.tip17_full), R.drawable.email),
            Tip(18, getString(R.string.tip18_title), getString(R.string.tip18_short), getString(R.string.tip18_full), R.drawable.deepwork),
            Tip(19, getString(R.string.tip19_title), getString(R.string.tip19_short), getString(R.string.tip19_full), R.drawable.files),
            Tip(20, getString(R.string.tip20_title), getString(R.string.tip20_short), getString(R.string.tip20_full), R.drawable.social),
            Tip(21, getString(R.string.tip21_title), getString(R.string.tip21_short), getString(R.string.tip21_full), R.drawable.sleep),
            Tip(22, getString(R.string.tip22_title), getString(R.string.tip22_short), getString(R.string.tip22_full), R.drawable.automation),
            Tip(23, getString(R.string.tip23_title), getString(R.string.tip23_short), getString(R.string.tip23_full), R.drawable.mentalhealth),
            Tip(24, getString(R.string.tip24_title), getString(R.string.tip24_short), getString(R.string.tip24_full), R.drawable.feedback),
            Tip(25, getString(R.string.tip25_title), getString(R.string.tip25_short), getString(R.string.tip25_full), R.drawable.flexibility),
            Tip(26, getString(R.string.tip26_title), getString(R.string.tip26_short), getString(R.string.tip26_full), R.drawable.tracking),
            Tip(27, getString(R.string.tip27_title), getString(R.string.tip27_short), getString(R.string.tip27_full), R.drawable.plants),
            Tip(28, getString(R.string.tip28_title), getString(R.string.tip28_short), getString(R.string.tip28_full), R.drawable.tools),
            Tip(29, getString(R.string.tip29_title), getString(R.string.tip29_short), getString(R.string.tip29_full), R.drawable.celebration),
            Tip(30, getString(R.string.tip30_title), getString(R.string.tip30_short), getString(R.string.tip30_full), R.drawable.reflection)
        )
    }
}