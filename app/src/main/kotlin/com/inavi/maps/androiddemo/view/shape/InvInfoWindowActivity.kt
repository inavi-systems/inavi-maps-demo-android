package com.inavi.maps.androiddemo.view.shape

import android.widget.Checkable
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.adapter.CustomInfoWindowViewAdapter
import com.inavi.maps.androiddemo.adapter.InfoWindowAdapter
import com.inavi.maps.androiddemo.databinding.ActivityInvInfoWindowBinding
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.geometry.LatLng
import com.inavi.mapsdk.maps.InaviMap
import com.inavi.mapsdk.style.shapes.InvInfoWindow
import com.inavi.mapsdk.style.shapes.InvMarker
import com.inavi.mapsdk.style.shapes.InvMarkerIcons

class InvInfoWindowActivity : InvMapFragmentActivity<ActivityInvInfoWindowBinding>(R.layout.activity_inv_info_window) {

    override fun onMapReady(inaviMap: InaviMap?) {
        val defaultAdapter = InfoWindowAdapter(this)
        val customAdapter = CustomInfoWindowViewAdapter(this)

        val infoWindow = InvInfoWindow().apply {
            position = LatLng(37.40219, 127.11077)
            adapter = defaultAdapter
            setOnClickListener {
                map = null
                true
            }
        }
        infoWindow.map = inaviMap

        InvMarker().apply {
            position = LatLng(37.40465, 127.10986)
            iconImage = InvMarkerIcons.RED
            setOnClickListener {
                infoWindow.marker = this
                if (!infoWindow.isAttached) {
                    infoWindow.map = inaviMap
                }
                true
            }
            tag = "RED"
            map = inaviMap
        }

        InvMarker().apply {
            position = LatLng(37.40058, 127.11231)
            iconImage = InvMarkerIcons.BLUE
            setOnClickListener {
                infoWindow.marker = this
                if (!infoWindow.isAttached) {
                    infoWindow.map = inaviMap
                }
                true
            }
            tag = "BLUE"
            map = inaviMap
        }

        inaviMap?.setOnMapClickListener { _, coords ->
            infoWindow.position = coords
            if (!infoWindow.isAttached) {
                infoWindow.map = inaviMap
            }
        }

        binding.useCustomInfoWindowAdapter.setOnClickListener { v ->
            if (v is Checkable) {
                val checked = v.isChecked
                v.isChecked = !checked
                infoWindow.adapter = when (!checked) {
                    true -> customAdapter
                    else -> defaultAdapter
                }
            }
        }
    }
}
