package com.inavi.maps.androiddemo.view.camera

import android.view.View
import android.widget.Toast
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ActivityCameraEventsBinding
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.geometry.LatLng
import com.inavi.mapsdk.maps.CameraAnimationType
import com.inavi.mapsdk.maps.CameraPosition
import com.inavi.mapsdk.maps.CameraUpdate
import com.inavi.mapsdk.maps.InaviMap
import com.inavi.mapsdk.style.shapes.InvMarker
import com.inavi.mapsdk.style.shapes.InvMarkerIcons

class CameraEventsActivity : InvMapFragmentActivity<ActivityCameraEventsBinding>(R.layout.activity_camera_events),
    InaviMap.OnCameraChangeListener,
    InaviMap.OnCameraIdleListener {

    private var inaviMap: InaviMap? = null
    private var isInitPosition = true
    private var isMovingByButton = false

    override fun onMapReady(inaviMap: InaviMap?) {
        this.inaviMap = inaviMap

        InvMarker().apply {
            position = CAMERA_POSITION1.target
            iconImage = InvMarkerIcons.RED
            map = inaviMap
        }

        InvMarker().apply {
            position = CAMERA_POSITION2.target
            iconImage = InvMarkerIcons.BLUE
            map = inaviMap
        }

        inaviMap?.addOnCameraChangeListener(this)
        inaviMap?.addOnCameraIdleListener(this)

        binding.textCameraInfo.visibility = View.VISIBLE
        showCameraPositionInfo(false)

        binding.fab.setOnClickListener(this::onClickFloatingButton)
    }

    private fun showCameraPositionInfo(isMoving: Boolean) {
        val statusText = when (isMoving) {
            true -> "이동"
            false -> "대기"
        }

        inaviMap?.cameraPosition?.let {
            binding.textCameraInfo.text = getString(R.string.inv_format_camera_info,
                statusText, it.target.latitude, it.target.longitude, it.zoom, it.tilt, it.bearing)
        }
    }

    override fun onCameraChange(p0: Int) {
        showCameraPositionInfo(true)
    }

    override fun onCameraIdle() {
        showCameraPositionInfo(false)
    }

    private fun onClickFloatingButton(v: View) {
        if (isMovingByButton) {
            inaviMap?.cancelTransitions()
            return
        }

        val newCameraPosition = CameraUpdate.newCameraPosition(
            when (isInitPosition) {
                true -> CAMERA_POSITION2
                else -> CAMERA_POSITION1
            }
        ).setAnimationType(CameraAnimationType.Fly, 3000)
            .setCancelCallback {
                isMovingByButton = false
                binding.fab.setImageResource(R.drawable.ic_play_arrow_black_24dp)
                Toast.makeText(this@CameraEventsActivity, R.string.inv_toast_camera_update_cancelled, Toast.LENGTH_SHORT).show()
            }
            .setFinishCallback {
                isMovingByButton = false
                binding.fab.setImageResource(R.drawable.ic_play_arrow_black_24dp)
                Toast.makeText(this@CameraEventsActivity, R.string.inv_toast_camera_update_finished, Toast.LENGTH_SHORT).show()
            }

        inaviMap?.moveCamera(newCameraPosition)

        isMovingByButton = true
        binding.fab.setImageResource(R.drawable.ic_stop_black_24dp)

        isInitPosition = !isInitPosition
    }

    companion object {
        private val CAMERA_POSITION1 = CameraPosition(LatLng(37.40219, 127.11077), 14.0, 0.0, 0.0)
        private val CAMERA_POSITION2 = CameraPosition(LatLng(36.99473, 127.81832), 14.0, 0.0, 0.0)
    }
}
