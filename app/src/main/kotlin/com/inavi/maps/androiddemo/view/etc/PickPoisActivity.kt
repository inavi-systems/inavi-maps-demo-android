package com.inavi.maps.androiddemo.view.etc

import android.annotation.SuppressLint
import android.graphics.PointF
import android.graphics.RectF
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.constraintlayout.widget.ConstraintSet
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ActivityPickPoisMapBinding
import com.inavi.maps.androiddemo.utils.extension.dpToPx
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.geometry.LatLng
import com.inavi.mapsdk.maps.InaviMap
import com.inavi.mapsdk.style.shapes.InvMarker
import com.inavi.mapsdk.style.shapes.InvMarkerIcons

class PickPoisActivity : InvMapFragmentActivity<ActivityPickPoisMapBinding>(R.layout.activity_pick_pois_map),
    InaviMap.OnCameraChangeListener,
    InaviMap.OnMapClickListener {
    private var inaviMap: InaviMap? = null

    private val languageLabels: Array<String> by lazy {
        resources.getStringArray(R.array.inv_option_array_map_language_labels)
    }
    private val languageCodes: Array<String> by lazy {
        resources.getStringArray(R.array.inv_option_array_map_language_codes)
    }

    override fun init(savedInstanceState: Bundle?) {
        super.init(savedInstanceState)

        binding.spinPickPoisLanguage.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, languageLabels)
        binding.spinPickPoisLanguage.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val code = languageCodes.getOrNull(position) ?: return
                this@PickPoisActivity.inaviMap?.language = code
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    override fun onMapReady(inaviMap: InaviMap?) {
        this.inaviMap = inaviMap
        inaviMap?.addOnCameraChangeListener(this)
        inaviMap?.onMapClickListener = this

        val initialPosition = languageCodes.indexOf(inaviMap?.language).coerceAtLeast(0)
        binding.spinPickPoisLanguage.setSelection(initialPosition)
    }

    @SuppressLint("StringFormatMatches")
    override fun onMapClick(
        pointF: PointF,
        latLng: LatLng
    ) {
        val touchSize = 20.dpToPx()
        val touchRect = RectF(
            pointF.x - touchSize / 2,
            pointF.y - touchSize / 2,
            pointF.x + touchSize / 2,
            pointF.y + touchSize / 2,
        )
        drawPickRect(touchSize, pointF)

        inaviMap?.clearShapes()

        val pois = inaviMap?.pickPois(touchRect) ?: return
        when (pois.isNotEmpty()) {
            true -> {
                val message = pois.joinToString("\n") { poi ->
                    String.format(getString(R.string.inv_text_poi_info, poi.name, poi.poiId))
                }

                Toast.makeText(this, message, Toast.LENGTH_SHORT).show()

                pois.forEach { poi ->
                    InvMarker(poi.position, InvMarkerIcons.RED).apply {
                        isAllowOverlapMarkers = true
                        isAllowOverlapSymbols = true
                        iconScale = 0.5f
                        map = inaviMap
                    }
                }
            }
            else -> Toast.makeText(this, getString(R.string.inv_text_no_poi), Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCameraChange(p0: Int) {
        binding.viewPickRect.visibility = View.GONE
        inaviMap?.clearShapes()
    }

    private fun drawPickRect(
        touchSize: Int,
        pointF: PointF,
    ) {
        ConstraintSet().apply {
            clone(binding.clActivityClickMap)
            constrainWidth(binding.viewPickRect.id, touchSize)
            constrainHeight(binding.viewPickRect.id, touchSize)
            connect(
                binding.viewPickRect.id,
                ConstraintSet.START,
                binding.clActivityClickMap.id,
                ConstraintSet.START,
                pointF.x.toInt() - touchSize / 2
            )
            connect(
                binding.viewPickRect.id,
                ConstraintSet.TOP,
                binding.clActivityClickMap.id,
                ConstraintSet.TOP,
                pointF.y.toInt() - touchSize / 2
            )
        }.also { it.applyTo(binding.clActivityClickMap) }

        binding.viewPickRect.visibility = View.VISIBLE
    }
}
