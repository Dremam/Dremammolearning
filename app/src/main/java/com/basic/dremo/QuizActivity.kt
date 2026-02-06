package com.basic.dremo

import android.content.Context
import android.os.Bundle
import android.os.CountDownTimer
import android.view.View
import android.view.WindowManager
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class QuizActivity : AppCompatActivity() {
    private var trialTimer: CountDownTimer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE)
        setContentView(R.layout.activity_quiz)

        val webView = findViewById<WebView>(R.id.quizWebView)
        val fileName = intent.getStringExtra("FILE_NAME") ?: ""
        val isTrial = intent.getBooleanExtra("IS_TRIAL", false)

        webView.settings.javaScriptEnabled = true
        webView.webViewClient = WebViewClient()
        webView.loadUrl("file:///android_asset/$fileName")

        if (isTrial) {
            trialTimer = object : CountDownTimer(180000, 1000) { // 3 دقائق
                override fun onTick(p0: Long) {}
                override fun onFinish() {
                    webView.visibility = View.GONE
                    getSharedPreferences("EMAM_PREFS", Context.MODE_PRIVATE).edit().putBoolean("trial_used", true).apply()
                    showTrialEndedDialog()
                }
            }.start()
        }
    }

    private fun showTrialEndedDialog() {
        AlertDialog.Builder(this).setTitle("انتهت التجربة").setMessage("للمتابعة، يرجى تفعيل النسخة الكاملة.")
            .setPositiveButton("تفعيل") { _, _ -> finish() }.setCancelable(false).show()
    }

    override fun onDestroy() {
        trialTimer?.cancel()
        super.onDestroy()
    }
}