package com.inavi.maps.androiddemo.view.camera

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ActivityCameraMoveBinding
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.geometry.LatLng
import com.inavi.mapsdk.maps.CameraAnimationType
import com.inavi.mapsdk.maps.CameraUpdate
import com.inavi.mapsdk.maps.InaviMap
import com.inavi.mapsdk.style.shapes.InvMarker
import com.inavi.mapsdk.style.shapes.InvMarkerIcons

class CameraMoveActivity : InvMapFragmentActivity<ActivityCameraMoveBinding>(R.layout.activity_camera_move),
    AdapterView.OnItemSelectedListener {

    private var isInitPosition = true
    private var animationType = CameraAnimationType.Fly

    override fun init(savedInstanceState: Bundle?) {
        super.init(savedInstanceState)
        initUI()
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

        binding.startCameraMove.setOnClickListener {
            onClickStartCameraMove(inaviMap)
        }
    }

    override fun onItemSelected(
        parent: AdapterView<*>?,
        view: View?,
        position: Int,
        id: Long
    ) {
        animationType = when (position) {
            1 -> CameraAnimationType.Linear
            2 -> CameraAnimationType.Easing
            3 -> CameraAnimationType.Fly
            else -> CameraAnimationType.None
        }
    }

    override fun onNothingSelected(parent: AdapterView<*>?) {}

    private fun initUI() {
        val options = resources.getStringArray(R.array.inv_option_array_animation_type)

        with(binding.cameraAnimationType) {
            adapter = ArrayAdapter(this@CameraMoveActivity, android.R.layout.simple_list_item_1, options)
            onItemSelectedListener = this@CameraMoveActivity
            setSelection(CameraAnimationType.Fly.ordinal)
        }
    }

    private fun onClickStartCameraMove(inaviMap: InaviMap?) {
        val newCameraPosition = CameraUpdate.targetTo(
            when (isInitPosition) {
                true -> POSITION2
                else -> POSITION1
            }
        ).setAnimationType(animationType, 3000)

        inaviMap?.moveCamera(newCameraPosition)
        isInitPosition = !isInitPosition
    }

    companion object {
        private val POSITION1 = LatLng(37.40219, 127.11077)
        private val POSITION2 = LatLng(36.99473, 127.81832)
    }
}
