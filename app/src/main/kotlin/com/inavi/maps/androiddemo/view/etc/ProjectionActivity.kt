package com.inavi.maps.androiddemo.view.etc

import android.graphics.PointF
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ActivityCoordsProjectionBinding
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.maps.InaviMap

class ProjectionActivity : InvMapFragmentActivity<ActivityCoordsProjectionBinding>(R.layout.activity_coords_projection),
    InaviMap.OnCameraChangeListener {

    private val crosshairPoint = PointF()

    private var inaviMap: InaviMap? = null

    override fun onMapReady(inaviMap: InaviMap?) {
        this.inaviMap = inaviMap

        inaviMap?.addOnCameraChangeListener(this)
        updateProjection()
    }

    override fun onCameraChange(p0: Int) {
        updateProjection()
    }

    private fun updateProjection() {
        val map = inaviMap ?: return

        crosshairPoint.set(binding.ivProjectionCross.x + binding.ivProjectionCross.width / 2, binding.ivProjectionCross.y + binding.ivProjectionCross.height / 2)
        binding.tvProjectionInfoScreen.text = getString(R.string.inv_format_misc_projection_coords_screen, crosshairPoint.x, crosshairPoint.y)

        val latLng = map.projection.getLatLngFromPoint(crosshairPoint)
        binding.tvProjectionInfoMap.text = getString(R.string.inv_format_misc_projection_coords_map, latLng.latitude, latLng.longitude)
    }
}
