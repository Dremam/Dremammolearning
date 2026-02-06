package com.basic.dremo

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences("EMAM_PREFS", Context.MODE_PRIVATE)
        val isActivated = prefs.getBoolean("is_active", false)
        val trialUsed = prefs.getBoolean("trial_used", false)

        if (!isActivated && trialUsed) {
            startActivity(Intent(this, ActivationActivity::class.java))
            finish()
            return
        }

        setContentView(R.layout.activity_main)

        val cards = mapOf(
            R.id.cardRepro to "Reproductive", R.id.cardCVS to "CVS",
            R.id.cardCNS to "CNS", R.id.cardResp to "Respiratory",
            R.id.cardGIT to "GIT", R.id.cardRenal to "Renal",
            R.id.cardMSK to "MSK", R.id.cardEndo to "Endocrine"
        )

        cards.forEach { (id, name) ->
            findViewById<CardView>(id).setOnClickListener {
                val intent = Intent(this, SubjectsActivity::class.java)
                intent.putExtra("SYSTEM_NAME", name)
                intent.putExtra("IS_TRIAL", !isActivated)
                startActivity(intent)
            }
        }
        findViewById<Button>(R.id.telegramBtn).setOnClickListener {
            val url = "https://t.me/kunseriespatho"
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        }

    }}
