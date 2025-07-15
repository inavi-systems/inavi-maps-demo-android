package com.inavi.maps.androiddemo.adapter

import android.content.Context
import com.inavi.maps.androiddemo.R
import com.inavi.mapsdk.style.shapes.InvInfoWindow
import com.inavi.mapsdk.style.shapes.InvInfoWindowTextAdapter

class InfoWindowAdapter(
    private val context: Context,
) : InvInfoWindowTextAdapter(context) {

    override fun getText(infoWindow: InvInfoWindow): CharSequence {
        val marker = infoWindow.marker

        return when (marker != null) {
            true -> context.getString(R.string.inv_format_info_window_on_marker, marker.tag.toString())
            else -> context.getString(R.string.inv_format_info_window_on_map, infoWindow.position.latitude, infoWindow.position.longitude)
        }
    }
}
