package com.prasanna.reelsblocker

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.View
import android.widget.FrameLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var ring: FrameLayout
    private lateinit var ringText: TextView
    private lateinit var toggleButton: TextView
    private lateinit var statusLine: TextView
    private lateinit var statusSub: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        ring = findViewById(R.id.ring)
        ringText = findViewById(R.id.ringText)
        toggleButton = findViewById(R.id.toggleButton)
        statusLine = findViewById(R.id.statusLine)
        statusSub = findViewById(R.id.statusSub)

        val flip = View.OnClickListener {
            val newState = !BlockerPrefs.isEnabled(this)
            BlockerPrefs.setEnabled(this, newState)
            pop(ring)
            render(newState)
        }
        ring.setOnClickListener(flip)
        toggleButton.setOnClickListener(flip)

        val openSettings = View.OnClickListener {
            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        }
        findViewById<TextView>(R.id.permissionButton).setOnClickListener(openSettings)
        findViewById<TextView>(R.id.openSettingsButton).setOnClickListener(openSettings)
    }

    override fun onResume() {
        super.onResume()
        render(BlockerPrefs.isEnabled(this))
        findViewById<TextView>(R.id.statToday).text = BlockerPrefs.getTodayCount(this).toString()
        findViewById<TextView>(R.id.statWeek).text = BlockerPrefs.getWeekCount(this).toString()
        findViewById<TextView>(R.id.statTotal).text = BlockerPrefs.getTotalCount(this).toString()
    }

    private fun render(on: Boolean) {
        ring.setBackgroundResource(if (on) R.drawable.ring_on else R.drawable.ring_off)
        ringText.text = if (on) "ON" else "OFF"

        toggleButton.text = if (on) "Turn off" else "Turn on"
        toggleButton.setBackgroundResource(if (on) R.drawable.btn_grey else R.drawable.btn_blue)

        statusLine.text = if (on) "You're in focus mode" else "Reels are unlocked"
        statusSub.text = if (on) "Tap the ring anytime to switch" else "Turn it back on when you're ready"
    }

    private fun pop(v: View) {
        v.animate().scaleX(0.88f).scaleY(0.88f).setDuration(90).withEndAction {
            v.animate().scaleX(1f).scaleY(1f).setDuration(180).start()
        }.start()
    }
}