package com.inavi.maps.androiddemo.view.option

import android.graphics.PointF
import android.view.View
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ActivityMapOptionPaddingBinding
import com.inavi.maps.androiddemo.utils.extension.dpToPx
import com.inavi.maps.androiddemo.utils.extension.setCheckListener
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.maps.CameraUpdate
import com.inavi.mapsdk.maps.InaviMap
import com.inavi.mapsdk.style.shapes.InvMarker
import com.inavi.mapsdk.style.shapes.InvMarkerIcons

class MapPaddingActivity : InvMapFragmentActivity<ActivityMapOptionPaddingBinding>(R.layout.activity_map_option_padding) {

    override fun onMapReady(inaviMap: InaviMap?) {
        val marker = InvMarker().apply {
            position = inaviMap?.cameraPosition?.target
            iconImage = InvMarkerIcons.RED
            anchor = PointF(0.5f, 0.5f)
            map = inaviMap
        }

        binding.chkPadding.setCheckListener { isChecked ->
            when (isChecked) {
                true -> {
                    inaviMap?.setPadding(25.dpToPx(), 25.dpToPx(), 100.dpToPx(), 100.dpToPx())
                    binding.clContentOverlay.visibility = View.VISIBLE
                }

                false -> {
                    inaviMap?.setPadding(0, 0, 0, 0)
                    binding.clContentOverlay.visibility = View.GONE
                }
            }

            inaviMap?.moveCamera(CameraUpdate.targetTo(marker.position))
        }
    }
}
