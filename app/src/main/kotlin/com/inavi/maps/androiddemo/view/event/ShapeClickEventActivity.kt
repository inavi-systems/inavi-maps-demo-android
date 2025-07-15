package com.inavi.maps.androiddemo.view.event

import android.graphics.Color
import android.graphics.PointF
import android.widget.Toast
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ActivityClickShapeBinding
import com.inavi.maps.androiddemo.utils.extension.setCheckListener
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.geometry.LatLng
import com.inavi.mapsdk.maps.InaviMap
import com.inavi.mapsdk.style.shapes.InvMarker

class ShapeClickEventActivity : InvMapFragmentActivity<ActivityClickShapeBinding>(R.layout.activity_click_shape),
    InaviMap.OnMapClickListener {

    override fun onMapReady(inaviMap: InaviMap?) {
        val invMarker = InvMarker().apply {
            tag = 0
            position = inaviMap?.cameraPosition?.target
            titleColor = Color.rgb(255, 0, 0)
            titleSize = 14f
            map = inaviMap
        }

        inaviMap?.onMapClickListener = this

        binding.chkClickShapeClick.setCheckListener { isChecked ->
            when (isChecked) {
                true -> {
                    invMarker.setOnClickListener {
                        invMarker.tag = (invMarker.tag as Int) + 1
                        invMarker.title = "마커 ${invMarker.tag}회 클릭"
                        binding.chkClickShapeConsumeClick.isChecked
                    }
                }

                false -> {
                    invMarker.onClickListener = null
                }
            }

            binding.chkClickShapeConsumeClick.isEnabled = isChecked
        }

        binding.chkClickShapeConsumeClick.setCheckListener()
    }

    override fun onMapClick(
        pointF: PointF?,
        latLng: LatLng?
    ) {
        Toast.makeText(
            this,
            getString(
                R.string.inv_format_event_map_click,
                "클릭",
                pointF?.x,
                pointF?.y,
                latLng?.latitude,
                latLng?.longitude
            ),
            Toast.LENGTH_SHORT
        ).show()
    }
}
