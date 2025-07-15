package com.inavi.maps.androiddemo.view.shape

import android.widget.Checkable
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ActivityInvMarkerOverlapBinding
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.geometry.LatLng
import com.inavi.mapsdk.maps.InaviMap
import com.inavi.mapsdk.style.shapes.InvMarker
import com.inavi.mapsdk.style.shapes.InvMarkerIcons
import kotlin.random.Random

class InvMarkerOverlapActivity : InvMapFragmentActivity<ActivityInvMarkerOverlapBinding>(R.layout.activity_inv_marker_overlap) {

    override fun onMapReady(inaviMap: InaviMap?) {
        val markers = mutableListOf<InvMarker>()
        val bounds = inaviMap?.visibleBounds ?: return
        val markerIcons = mutableListOf(
            InvMarkerIcons.RED,
            InvMarkerIcons.GREEN,
            InvMarkerIcons.BLUE,
            InvMarkerIcons.YELLOW,
            InvMarkerIcons.GRAY,
        )

        for (i in 1..50) {
            InvMarker().apply {
                position = LatLng(
                    (bounds.northLatitude - bounds.southLatitude) * Math.random() + bounds.southLatitude,
                    (bounds.eastLongitude - bounds.westLongitude) * Math.random() + bounds.westLongitude
                )
                iconImage = markerIcons[Random.nextInt(markerIcons.size)]
                title = "마커 #$i"
                map = inaviMap
            }.let { markers.add(it) }
        }

        binding.allowOverlapMarkers.setOnClickListener { v ->
            if (v is Checkable) {
                val checked = v.isChecked
                v.isChecked = !checked
                for (marker in markers) {
                    marker.isAllowOverlapMarkers = !checked
                }
            }
        }

        binding.allowOverlapTitle.setOnClickListener { v ->
            if (v is Checkable) {
                val checked = v.isChecked
                v.isChecked = !checked
                for (marker in markers) {
                    marker.isAllowOverlapTitle = !checked
                }
            }
        }

        binding.allowOverlapSymbols.setOnClickListener { v ->
            if (v is Checkable) {
                val checked = v.isChecked
                v.isChecked = !checked
                for (marker in markers) {
                    marker.isAllowOverlapSymbols = !checked
                }
            }
        }

        binding.animationEnabled.setOnClickListener { v ->
            if (v is Checkable) {
                val checked = v.isChecked
                v.isChecked = !checked
                for (marker in markers) {
                    marker.isTransitionEnabled = !checked
                }
            }
        }
    }
}
