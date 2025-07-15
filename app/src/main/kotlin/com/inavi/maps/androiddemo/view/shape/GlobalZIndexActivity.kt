package com.inavi.maps.androiddemo.view.shape

import android.graphics.Color
import androidx.core.graphics.ColorUtils
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ActivityGlobalZIndexBinding
import com.inavi.maps.androiddemo.utils.extension.setCheckListener
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.constants.InvConstants
import com.inavi.mapsdk.geometry.LatLng
import com.inavi.mapsdk.maps.CameraPosition
import com.inavi.mapsdk.maps.InaviMap
import com.inavi.mapsdk.maps.InvMapOptions
import com.inavi.mapsdk.style.shapes.InvCircle
import com.inavi.mapsdk.style.shapes.InvPolyline

class GlobalZIndexActivity : InvMapFragmentActivity<ActivityGlobalZIndexBinding>(
    layoutResId = R.layout.activity_global_z_index,
    options = InvMapOptions().camera(INIT_CAMERA),
) {

    override fun onMapReady(inaviMap: InaviMap?) {
        InvCircle().apply {
            center = INIT_CAMERA.target
            radius = 500.0
            fillColor = ColorUtils.setAlphaComponent(Color.RED, 127)
            strokeColor = Color.RED
            strokeWidth = resources.getDimensionPixelSize(R.dimen.shape_line_width).toFloat()
            map = inaviMap
        }

        val polyline = InvPolyline().apply {
            coords = POLYLINE_COORDS
            color = Color.BLUE
            width = resources.getDimensionPixelSize(R.dimen.shape_line_width)
            map = inaviMap
        }

        binding.polylineUnderCircle.setCheckListener { isChecked ->
            polyline.globalZIndex = when (!isChecked) {
                true -> InvCircle.DEFAULT_GLOBAL_Z_INDEX + 1
                else -> InvCircle.DEFAULT_GLOBAL_Z_INDEX - 1
            }
        }
    }

    companion object {
        private val INIT_CAMERA = CameraPosition(InvConstants.POSITION_INAVI.target, 14.0, 0.0, 0.0)

        private val POLYLINE_COORDS = listOf(
            LatLng(37.40872, 127.11401),
            LatLng(37.40429, 127.10986),
            LatLng(37.40052, 127.11595),
            LatLng(37.39930, 127.10840),
            LatLng(37.39486, 127.11122)
        )
    }
}
