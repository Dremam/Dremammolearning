package com.basic.dremo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SubjectsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_subject)

        // 1. استقبال اسم النظام وحالة التجربة من الشاشة الرئيسية
        val system = intent.getStringExtra("SYSTEM_NAME") ?: "General"
        val isTrial = intent.getBooleanExtra("IS_TRIAL", false) // استلام حالة التجربة

        findViewById<TextView>(R.id.systemTitle).text = "$system System"

        val subjects = mapOf(
            R.id.btnPatho to "Pathology",
            R.id.btnPhysio to "Physiology",
            R.id.btnPharma to "Pharmacology",
            R.id.btnAnatomy to "Anatomy"
        )

        subjects.forEach { (id, name) ->
            findViewById<Button>(id).setOnClickListener {
                val intent = Intent(this, QuizActivity::class.java)

                // 2. تكوين اسم الملف (تأكد أن الملفات في الـ assets بنفس هذا الاسم بالضبط)
                // مثال: Renal_Pathology.html
                intent.putExtra("FILE_NAME", "${system}_${name}.html")

                // 3. تمرير حالة التجربة للـ QuizActivity لتشغيل التايمر إذا لزم الأمر
                intent.putExtra("IS_TRIAL", isTrial)

                startActivity(intent)
            }
        }
    }
}