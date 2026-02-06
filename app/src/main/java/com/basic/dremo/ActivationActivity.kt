package com.basic.dremo

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.security.MessageDigest

class ActivationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("EMAM_PREFS", Context.MODE_PRIVATE)

        if (prefs.getBoolean("is_active", false)) {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        setContentView(R.layout.activity_activation)

        val tvDeviceId = findViewById<TextView>(R.id.tvDeviceId)
        val etKey = findViewById<EditText>(R.id.etActivationKey)
        val btnActivate = findViewById<Button>(R.id.btnActivate)
        val btnWhatsapp = findViewById<Button>(R.id.btnSendToWhatsapp)
        val btnTrial = findViewById<Button>(R.id.btnStartTrial)

        val androidId = Settings.Secure.getString(contentResolver, Settings.Secure.ANDROID_ID)
        tvDeviceId.text = "ID: $androidId"

        btnWhatsapp.setOnClickListener {
            val url = "https://api.whatsapp.com/send?phone=249966483642&text=" +
                    Uri.encode("دكتور إمام، أريد تفعيل تطبيق Emam medical.\nرقم جهازي هو: $androidId")
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        }
btnTrial.setOnClickListener {
    prefs.edit().putBoolean("trial_used",true).apply()
    val intent=Intent(this,MainActivity::class.java)
    startActivity(intent)
    finish()

        }

        btnActivate.setOnClickListener {
            val userKey = etKey.text.toString().trim()
            if (isValidKey(androidId, userKey)) {
                prefs.edit().putBoolean("is_active", true).apply()
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "الكود خطأ!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun isValidKey(deviceId: String, userKey: String): Boolean {
        val secretSalt = "EMAM_MED_2026"
        val hash = MessageDigest.getInstance("SHA-256").digest((deviceId + secretSalt).toByteArray()).joinToString("") { "%02x".format(it) }
        return userKey == "${hash.substring(0, 4)}-${hash.substring(8, 12)}-${hash.substring(16, 20)}".uppercase()
    }
}