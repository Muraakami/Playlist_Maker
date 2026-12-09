package com.example.playlistmaker

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.Switch
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val closeWindow = findViewById<ImageButton>(R.id.settingsCloseWindow)
        val switchTheme = findViewById<FrameLayout>(R.id.settingsSwitchThemeFrame)
        val shareButton = findViewById<FrameLayout>(R.id.settingsButtonShare)
        val supportButton = findViewById<FrameLayout>(R.id.settingsButtonSupport)
        val agreeButton = findViewById<FrameLayout>(R.id.settingsButtonUserAgreements)

        closeWindow.setOnClickListener { finish() }
        switchTheme.setOnClickListener {
            val switch = findViewById<Switch>(R.id.settingsSwitchTheme)
            switch.isChecked = !switch.isChecked
        }
        shareButton.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND)
            shareIntent.putExtra(Intent.EXTRA_TEXT, getString(R.string.yandex_practicum))
            shareIntent.type = getString(R.string.typeForShare)
            startActivity(Intent.createChooser(shareIntent, getString(R.string.titleForShare)))
        }
        supportButton.setOnClickListener {
            val supportIntent = Intent(Intent.ACTION_SENDTO)
            supportIntent.data = getString(R.string.typeForSupport).toUri()
            supportIntent.putExtra(Intent.EXTRA_EMAIL, arrayOf(getString(R.string.myEmail)))
            supportIntent.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.titleEmail))
            supportIntent.putExtra(Intent.EXTRA_TEXT, getString(R.string.textEmail))
            startActivity(supportIntent)
        }
        agreeButton.setOnClickListener {
            val agreeIntent = Intent(Intent.ACTION_VIEW, getString(R.string.userAgreements).toUri())
            startActivity(agreeIntent)
        }
    }
}