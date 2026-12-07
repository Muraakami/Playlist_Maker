package com.example.playlistmaker

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val closeWindow = findViewById<ImageButton>(R.id.settingsCloseWindow)
        val shareButton = findViewById<ImageButton>(R.id.settingsButtonShare)
        val supportButton = findViewById<ImageButton>(R.id.settingsButtonSupport)
        val agreeButton = findViewById<ImageButton>(R.id.settingsButtonUserAgreements)

        closeWindow.setOnClickListener { finish() }
        shareButton.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND)
            shareIntent.putExtra(Intent.EXTRA_TEXT, getString(R.string.yandex_practicum))
            shareIntent.type = "text/plain"
            startActivity(Intent.createChooser(shareIntent, "Поделиться с:"))
        }
        supportButton.setOnClickListener {
            val supportIntent = Intent(Intent.ACTION_SENDTO)
            supportIntent.data = "mailto:".toUri()
            supportIntent.putExtra(Intent.EXTRA_EMAIL, arrayOf(getString(R.string.myEmail)))
            supportIntent.putExtra(Intent.EXTRA_TITLE, getString(R.string.titleEmail))
            supportIntent.putExtra(Intent.EXTRA_TEXT, getString(R.string.textEmail))
            startActivity(supportIntent)
        }
        agreeButton.setOnClickListener {
            val agreeIntent = Intent(Intent.ACTION_VIEW, getString(R.string.userAgreements).toUri())
            startActivity(agreeIntent)
        }
    }
}