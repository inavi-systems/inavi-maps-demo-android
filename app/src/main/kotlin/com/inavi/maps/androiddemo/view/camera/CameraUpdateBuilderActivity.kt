package com.inavi.maps.androiddemo.view.camera

import android.view.View
import android.widget.Checkable
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ActivityCameraUpdateBuilderBinding
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.constants.InvConstants
import com.inavi.mapsdk.geometry.LatLng
import com.inavi.mapsdk.maps.CameraAnimationType
import com.inavi.mapsdk.maps.CameraUpdate
import com.inavi.mapsdk.maps.CameraUpdateBuilder
import com.inavi.mapsdk.maps.InaviMap
import com.inavi.mapsdk.style.shapes.InvMarker
import com.inavi.mapsdk.style.shapes.InvMarkerIcons

class CameraUpdateBuilderActivity : InvMapFragmentActivity<ActivityCameraUpdateBuilderBinding>(R.layout.activity_camera_update_builder) {

    private var isInitPosition = true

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

        binding.cameraUpdateTarget.setOnClickListener(this::onClickOptionClick)
        binding.cameraUpdateZoom.setOnClickListener(this::onClickOptionClick)
        binding.cameraUpdateTilt.setOnClickListener(this::onClickOptionClick)
        binding.cameraUpdateBearing.setOnClickListener(this::onClickOptionClick)

        binding.startCameraMove.setOnClickListener {
            onClickStartCameraMove(inaviMap)
        }
    }

    private fun onClickOptionClick(v: View) {
        if (v is Checkable) {
            val checked = v.isChecked
            v.isChecked = !checked
        }
    }

    private fun onClickStartCameraMove(inaviMap: InaviMap?) {
        var duration = 1000L

        val builder = CameraUpdateBuilder().apply {
            if (binding.cameraUpdateTarget.isChecked) {
                targetTo(
                    when (isInitPosition) {
                        true -> POSITION2
                        else -> POSITION1
                    }
                )
                isInitPosition = !isInitPosition
                duration = 5000L
            }

            inaviMap?.cameraPosition?.let { cameraPosition ->
                if (binding.cameraUpdateZoom.isChecked) {
                    var zoomDelta = 3.0

                    if (cameraPosition.zoom + zoomDelta >= InvConstants.MAXIMUM_ZOOM) {
                        zoomDelta *= -1
                    }

                    zoomBy(zoomDelta)
                }

                if (binding.cameraUpdateTilt.isChecked) {
                    var tiltDelta = 10.0

                    if (cameraPosition.tilt + tiltDelta >= InvConstants.MAXIMUM_TILT) {
                        tiltDelta *= -1
                    }

                    tiltBy(tiltDelta)
                }
            }

            if (binding.cameraUpdateBearing.isChecked) {
                bearingBy(30.0)
            }
        }

        val newCameraPosition = CameraUpdate.from(builder)
            .setAnimationType(CameraAnimationType.Fly, duration)

        inaviMap?.moveCamera(newCameraPosition)
    }

    companion object {
        private val POSITION1 = LatLng(37.40219, 127.11077)
        private val POSITION2 = LatLng(36.99473, 127.81832)
    }
}
