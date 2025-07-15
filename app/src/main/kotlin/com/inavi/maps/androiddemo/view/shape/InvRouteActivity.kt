package com.inavi.maps.androiddemo.view.shape

import android.graphics.Color
import android.graphics.PointF
import android.widget.SeekBar
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ActivityRouteBinding
import com.inavi.maps.androiddemo.utils.extension.dpToPx
import com.inavi.maps.androiddemo.utils.extension.setCheckListener
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.geometry.LatLng
import com.inavi.mapsdk.maps.CameraAnimationType
import com.inavi.mapsdk.maps.CameraPosition
import com.inavi.mapsdk.maps.CameraUpdate
import com.inavi.mapsdk.maps.CameraUpdateBuilder
import com.inavi.mapsdk.maps.InaviMap
import com.inavi.mapsdk.maps.InvMapOptions
import com.inavi.mapsdk.style.shapes.InvImage
import com.inavi.mapsdk.style.shapes.InvMarker
import com.inavi.mapsdk.style.shapes.InvRoute

class InvRouteActivity : InvMapFragmentActivity<ActivityRouteBinding>(
    layoutResId = R.layout.activity_route,
    options = InvMapOptions().camera(INIT_CAMERA)
), SeekBar.OnSeekBarChangeListener {
    private val passMarker: InvMarker by lazy { InvMarker() }
    private val routeShape: InvRoute by lazy { InvRoute() }

    private val normalIcon by lazy { InvImage(R.drawable.inv_marker_route_normal) }
    private val flatIcon by lazy { InvImage(R.drawable.inv_marker_route_flat) }

    private var inaviMap: InaviMap? = null

    override fun onMapReady(inaviMap: InaviMap?) {
        this.inaviMap = inaviMap

        with (passMarker) {
            position = inaviMap?.cameraPosition?.target
            map = inaviMap
        }

        with(routeShape) {
            lineWidth = 12.dpToPx()
            strokeWidth = 2.dpToPx()
            links = LINKS
            passLineColor = Color.LTGRAY
            passStrokeColor = Color.WHITE
            patternImage = InvImage(R.drawable.inv_pattern_arrow)
            patternMargin = 15.dpToPx()
            patternScale = 0.8f
            map = inaviMap

            setOnRouteChangeListener { _, _, _ -> updatePassMarker() }
        }

        binding.optionVisible.setCheckListener { isChecked ->
            binding.optionFlat.isEnabled = isChecked
            passMarker.isVisible = isChecked
            updatePassMarker()
        }

        binding.optionFlat.setCheckListener { isChecked ->
            passMarker.isIconFlat = isChecked

            when (passMarker.isIconFlat) {
                true -> {
                    passMarker.iconImage = flatIcon
                    passMarker.isIconFlat = true
                    passMarker.anchor = PointF(0.5F, 0.5F)
                }

                false -> {
                    passMarker.iconImage = normalIcon
                    passMarker.isIconFlat = false
                    passMarker.anchor = PointF(0.5F, 1.0F)
                }
            }

            updatePassMarker()
        }

        binding.seekbarPassRatio.setOnSeekBarChangeListener(this)
    }

    override fun onProgressChanged(
        seekBar: SeekBar?,
        progress: Int,
        fromUser: Boolean
    ) {
        routeShape.passRatio = progress * 0.001
        binding.tvPassRatio.text = "${(progress * 0.1).toInt()}%"

        val newCameraPosition = CameraUpdate.from(CameraUpdateBuilder()
            .targetTo(routeShape.passPosition)
            .zoomTo(16.0)
            .tiltTo(40.0)
            .bearingTo(routeShape.passAngle))
            .apply {
                animationType = CameraAnimationType.Linear
                durationMs = 500
            }

        inaviMap?.moveCamera(newCameraPosition)
    }

    override fun onStartTrackingTouch(seekBar: SeekBar?) {}

    override fun onStopTrackingTouch(seekBar: SeekBar?) {}

    private fun updatePassMarker() {
        passMarker.position = routeShape.passPosition
        passMarker.angle = when (passMarker.isIconFlat) {
            true -> routeShape.passAngle.toFloat()
            false -> 0F
        }
    }

    companion object {

        private val LINKS: List<InvRoute.InvRouteLink> = listOf(
            InvRoute.InvRouteLink(
                listOf(
                    LatLng(37.39475, 127.11271),
                    LatLng(37.39606, 127.11274),
                    LatLng(37.39608, 127.11273),
                    LatLng(37.39611, 127.11270),
                    LatLng(37.39614, 127.11262),
                    LatLng(37.39614, 127.11141),
                    LatLng(37.39616, 127.11134),
                    LatLng(37.39620, 127.11127),
                    LatLng(37.39624, 127.11124),
                    LatLng(37.39629, 127.11122),
                    LatLng(37.39633, 127.11121)
                ),
                Color.RED, Color.WHITE),
            InvRoute.InvRouteLink(
                listOf(
                    LatLng(37.39633, 127.11121),
                    LatLng(37.39976, 127.11123)
                ),
                Color.GREEN, Color.WHITE),
            InvRoute.InvRouteLink(
                listOf(
                    LatLng(37.39976, 127.11123),
                    LatLng(37.40091, 127.11120)
                ),
                Color.BLUE, Color.WHITE),
            InvRoute.InvRouteLink(
                listOf(
                    LatLng(37.40091, 127.11120),
                    LatLng(37.40156, 127.11118),
                    LatLng(37.40160, 127.11116),
                    LatLng(37.40162, 127.11112),
                    LatLng(37.40162, 127.11085),
                    LatLng(37.40164, 127.11081),
                    LatLng(37.40167, 127.11078),
                    LatLng(37.40170, 127.11077),
                    LatLng(37.40217, 127.11077)
                ),
                Color.RED, Color.WHITE)
        )

        private val INIT_CAMERA = CameraPosition(LatLng(37.39797, 127.11120), 14.0, 0.0, 0.0)
    }
}
