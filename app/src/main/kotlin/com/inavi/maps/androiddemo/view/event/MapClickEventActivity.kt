package com.inavi.maps.androiddemo.view.event

import android.graphics.PointF
import android.widget.Toast
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ActivityClickMapBinding
import com.inavi.maps.androiddemo.utils.extension.setCheckListener
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.geometry.LatLng
import com.inavi.mapsdk.maps.InaviMap

class MapClickEventActivity : InvMapFragmentActivity<ActivityClickMapBinding>(R.layout.activity_click_map),
    InaviMap.OnMapClickListener,
    InaviMap.OnMapLongClickListener,
    InaviMap.OnMapDoubleClickListener {

    override fun onMapReady(inaviMap: InaviMap?) {
        binding.chkClickMapClick.setCheckListener { isChecked ->
            when (isChecked) {
                true -> inaviMap?.onMapClickListener = this
                false -> inaviMap?.onMapClickListener = null
            }
        }

        binding.chkClickMapLongClick.setCheckListener { isChecked ->
            when (isChecked) {
                true -> inaviMap?.onMapLongClickListener = this
                false -> inaviMap?.onMapLongClickListener = null
            }
        }

        binding.chkClickMapDoubleClick.setCheckListener { isChecked ->
            when (isChecked) {
                true -> inaviMap?.onMapDoubleClickListener = this
                false -> inaviMap?.onMapDoubleClickListener = null
            }

            binding.chkClickMapConsumeDoubleClick.isEnabled = isChecked
        }

        binding.chkClickMapConsumeDoubleClick.setCheckListener()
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

    override fun onMapLongClick(
        pointF: PointF?,
        latLng: LatLng?
    ) {
        Toast.makeText(
            this,
            getString(
                R.string.inv_format_event_map_click,
                "롱 클릭",
                pointF?.x,
                pointF?.y,
                latLng?.latitude,
                latLng?.longitude
            ),
            Toast.LENGTH_SHORT
        ).show()
    }

    override fun onMapDoubleClick(
        pointF: PointF?,
        latLng: LatLng?
    ): Boolean {
        Toast.makeText(
            this,
            getString(
                R.string.inv_format_event_map_click,
                "더블 클릭",
                pointF?.x,
                pointF?.y,
                latLng?.latitude,
                latLng?.longitude
            ),
            Toast.LENGTH_SHORT
        ).show()

        return binding.chkClickMapConsumeDoubleClick.isChecked
    }
}
