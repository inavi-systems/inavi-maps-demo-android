package com.inavi.maps.androiddemo.view.camera

import android.os.Bundle
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ActivityFabBinding
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.constants.InvConstants
import com.inavi.mapsdk.geometry.LatLng
import com.inavi.mapsdk.geometry.LatLngBounds
import com.inavi.mapsdk.maps.CameraAnimationType
import com.inavi.mapsdk.maps.CameraUpdate
import com.inavi.mapsdk.maps.InaviMap
import com.inavi.mapsdk.style.shapes.InvMarker
import com.inavi.mapsdk.style.shapes.InvMarkerIcons

class CameraFitBoundsActivity : InvMapFragmentActivity<ActivityFabBinding>(R.layout.activity_fab),
    InaviMap.OnCameraChangeListener {
    private var isInitPosition = true

    override fun init(savedInstanceState: Bundle?) {
        super.init(savedInstanceState)
        binding.fab.setImageResource(R.drawable.ic_control_camera_24dp)
    }

    override fun onMapReady(inaviMap: InaviMap?) {
        InvMarker().apply {
            position = POSITION1
            iconImage = InvMarkerIcons.RED
            map = inaviMap
        }

        InvMarker().apply {
            position = POSITION2
            iconImage = InvMarkerIcons.BLUE
            map = inaviMap
        }

        binding.fab.setOnClickListener {
            onClickFloatingActionButton(inaviMap)
        }
    }

    override fun onCameraChange(reason: Int) {
        if (!isInitPosition) {
            return
        }

        if (reason != CameraUpdate.UPDATE_REASON_GESTURE) {
            return
        }

        isInitPosition = false
        binding.fab.setImageResource(R.drawable.ic_replay_24dp)
    }

    private fun onClickFloatingActionButton(inaviMap: InaviMap?) {
        val bounds = LatLngBounds(POSITION1, POSITION2)
        val padding = resources.getDimensionPixelSize(R.dimen.camera_bounds_padding)

        val newCameraPosition = when (isInitPosition) {
            true -> CameraUpdate.fitBounds(bounds, padding)
            else -> CameraUpdate.newCameraPosition(InvConstants.POSITION_INAVI)
        }.setAnimationType(CameraAnimationType.Fly, 3000)

        inaviMap?.moveCamera(newCameraPosition)

        binding.fab.setImageResource(
            when (isInitPosition) {
                true -> R.drawable.ic_replay_24dp
                else -> R.drawable.ic_control_camera_24dp
            }
        )

        isInitPosition = !isInitPosition
    }

    companion object {
        private val POSITION1 = LatLng(37.40219, 127.11077)
        private val POSITION2 = LatLng(36.99473, 127.81832)
    }
}
