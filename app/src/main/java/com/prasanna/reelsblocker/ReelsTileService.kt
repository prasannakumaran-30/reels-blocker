package com.prasanna.reelsblocker

import android.service.quicksettings.Tile
import android.service.quicksettings.TileService

class ReelsTileService : TileService() {

    override fun onStartListening() {
        super.onStartListening()
        updateTile()
    }

    override fun onClick() {
        super.onClick()
        BlockerPrefs.setEnabled(this, !BlockerPrefs.isEnabled(this))
        updateTile()
    }

    private fun updateTile() {
        val tile = qsTile ?: return
        val on = BlockerPrefs.isEnabled(this)
        tile.state = if (on) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
        tile.label = "Reels Blocker"
        tile.subtitle = if (on) "On" else "Off"
        tile.updateTile()
    }
}