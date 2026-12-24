package com.prasanna.reelsblocker

import android.accessibilityservice.AccessibilityService
import android.os.SystemClock
import android.util.Log
import android.view.accessibility.AccessibilityEvent

class ReelsBlockerService : AccessibilityService() {

    private var cameFromSearch = false
    private var lastSuggestedSeen = 0L

    override fun onServiceConnected() {
        super.onServiceConnected()
        val info = serviceInfo
        info.eventTypes = AccessibilityEvent.TYPES_ALL_MASK
        info.packageNames = arrayOf("com.instagram.android")
        serviceInfo = info
        Log.d("ReelsBlocker", "Service connected!")
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null || !BlockerPrefs.isEnabled(this)) return

        val label = "${event.contentDescription} ${event.text}"
        val now = SystemClock.elapsedRealtime()

        val isTap = event.eventType == AccessibilityEvent.TYPE_VIEW_CLICKED
        val isSelect = event.eventType == AccessibilityEvent.TYPE_VIEW_SELECTED

        // Track which tab you're in
        if (isTap || isSelect) {
            if (label.contains("Search and explore", ignoreCase = true)) cameFromSearch = true
            if (label.trim().startsWith("Home", ignoreCase = true)) cameFromSearch = false
        }

        // Block the Reels tab only when you tap it
        if (isTap && label.contains("Reels", ignoreCase = true)) {
            goBack("Reels tab tapped")
            return
        }

        // Remember when a suggested post was on screen
        if (label.contains("Suggested for you", ignoreCase = true)) {
            lastSuggestedSeen = now
        }

        // Is a full-screen reel open?
        val reelOpen = label.contains("Reshare number is", ignoreCase = true) ||
                label.contains("Reposted", ignoreCase = true)
        if (!reelOpen) return

        if (cameFromSearch) {
            goBack("Reel opened from search")
        } else if (now - lastSuggestedSeen < 5000) {
            goBack("Suggested reel from feed")
        }
    }

    private fun goBack(reason: String) {
        Log.d("ReelsBlocker", reason)
        lastSuggestedSeen = 0L
        BlockerPrefs.incrementCount(this)
        performGlobalAction(GLOBAL_ACTION_BACK)
    }

    override fun onInterrupt() {}
}