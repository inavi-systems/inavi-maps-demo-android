package com.inavi.maps.androiddemo.view.location

import android.graphics.Color
import android.graphics.PointF
import android.os.Bundle
import android.widget.SeekBar
import android.widget.Toast
import androidx.core.graphics.ColorUtils
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ActivityLocationIconBinding
import com.inavi.maps.androiddemo.utils.extension.dpToPx
import com.inavi.maps.androiddemo.utils.extension.setCheckListener
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.geometry.LatLng
import com.inavi.mapsdk.maps.InaviMap
import com.inavi.mapsdk.maps.LocationIcon
import com.inavi.mapsdk.style.shapes.InvImage
import com.inavi.mapsdk.style.shapes.InvShape

class LocationIconActivity : InvMapFragmentActivity<ActivityLocationIconBinding>(R.layout.activity_location_icon),
    SeekBar.OnSeekBarChangeListener,
    InvShape.OnClickListener,
    InaviMap.OnMapClickListener {

    private var inaviMap: InaviMap? = null
    private var locationIcon: LocationIcon? = null

    override fun init(savedInstanceState: Bundle?) {
        super.init(savedInstanceState)

        binding.seekbarBearing.setOnSeekBarChangeListener(this)
    }

    override fun onMapReady(inaviMap: InaviMap?) {
        this.inaviMap = inaviMap
        this.locationIcon = inaviMap?.locationIcon

        locationIcon?.position = inaviMap?.cameraPosition?.target
        locationIcon?.onClickListener = this
        inaviMap?.onMapClickListener = this

        binding.optionVisible.setCheckListener { isChecked ->
            locationIcon?.isVisible = isChecked
            binding.optionImage.isEnabled = isChecked
            binding.optionScale.isEnabled = isChecked
            binding.optionCircleRadius.isEnabled = isChecked
            binding.optionCircleColor.isEnabled = isChecked

            for (i in 0 until binding.optionBearing.childCount) {
                binding.optionBearing.getChildAt(i)?.isEnabled = isChecked
            }
        }

        binding.optionImage.setCheckListener { isChecked ->
            locationIcon?.image = when (isChecked) {
                true -> CUSTOM_LOCATION_ICON_IMAGE
                else -> LocationIcon.DEFAULT_IMAGE
            }
        }

        binding.optionScale.setCheckListener { isChecked ->
            locationIcon?.scale = when (isChecked) {
                true -> 2.0f
                else -> 1.0f
            }
        }

        binding.optionCircleRadius.setCheckListener { isChecked ->
            locationIcon?.circleRadius = when (isChecked) {
                true -> 48.dpToPx()
                else -> LocationIcon.DEFAULT_CIRCLE_RADIUS.dpToPx()
            }
        }

        binding.optionCircleColor.setCheckListener { isChecked ->
            locationIcon?.circleColor = when (isChecked) {
                true -> ColorUtils.setAlphaComponent(Color.YELLOW, 128)
                else -> LocationIcon.DEFAULT_CIRCLE_COLOR
            }
        }
    }

    override fun onProgressChanged(
        seekBar: SeekBar?,
        progress: Int,
        fromUser: Boolean
    ) {
        locationIcon?.bearing = progress.toFloat()
        binding.tvBearingValue.text = getString(R.string.inv_format_location_icon_bearing_value, progress)
    }

    override fun onStartTrackingTouch(seekBar: SeekBar?) {}

    override fun onStopTrackingTouch(seekBar: SeekBar?) {}

    override fun onClick(p0: InvShape?): Boolean {
        Toast.makeText(this, getString(R.string.inv_toast_location_icon_click), Toast.LENGTH_SHORT).show()
        return true
    }

    override fun onMapClick(
        p0: PointF?,
        latLng: LatLng?
    ) {
        locationIcon?.position = latLng
    }

    companion object {
        private val CUSTOM_LOCATION_ICON_IMAGE = InvImage(R.drawable.baseline_directions_run_black_36dp)
    }
}
