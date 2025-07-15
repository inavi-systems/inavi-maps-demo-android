package com.inavi.maps.androiddemo.view.option

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ActivityMapCustomStyleBinding
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.maps.InaviMap

class MapTypeActivity : InvMapFragmentActivity<ActivityMapCustomStyleBinding>(R.layout.activity_map_custom_style),
    AdapterView.OnItemSelectedListener {
    private var inaviMap: InaviMap? = null

    private val mapTypeNormal: String by lazy {
        getString(R.string.inv_text_normal_map)
    }
    private val mapTypeSatellite: String by lazy {
        getString(R.string.inv_text_satellite_map)
    }
    private val mapTypeHybrid: String by lazy {
        getString(R.string.inv_text_hybrid_map)
    }
    private val mapTypeNormalHillshade: String by lazy {
        getString(R.string.inv_text_normal_hillshade_map)
    }
    private val mapTypeSatelliteHillshade: String by lazy {
        getString(R.string.inv_text_satellite_hillshade_map)
    }
    private val mapTypeHybridHillshade: String by lazy {
        getString(R.string.inv_text_hybrid_hillshade_map)
    }

    override fun init(savedInstanceState: Bundle?) {
        super.init(savedInstanceState)

        binding.spinMapCustomStyle.onItemSelectedListener = this
        binding.tvMapStyle.text = getString(R.string.inv_text_map_type)
        val types = listOf(mapTypeNormal, mapTypeSatellite, mapTypeHybrid, mapTypeNormalHillshade, mapTypeSatelliteHillshade, mapTypeHybridHillshade)
        binding.spinMapCustomStyle.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, types)
    }

    override fun onMapReady(inaviMap: InaviMap?) {
        this.inaviMap = inaviMap
        changeMapType(binding.spinMapCustomStyle.selectedItemPosition)
    }

    private fun changeMapType(position: Int) {
        when (binding.spinMapCustomStyle.getItemAtPosition(position)) {
            mapTypeNormal -> inaviMap?.mapType = InaviMap.MapType.Normal
            mapTypeSatellite -> inaviMap?.mapType = InaviMap.MapType.Satellite
            mapTypeHybrid -> inaviMap?.mapType = InaviMap.MapType.Hybrid
            mapTypeNormalHillshade -> inaviMap?.mapType = InaviMap.MapType.NormalWithHillshade
            mapTypeSatelliteHillshade -> inaviMap?.mapType = InaviMap.MapType.SatelliteWithHillshade
            mapTypeHybridHillshade -> inaviMap?.mapType = InaviMap.MapType.HybridWithHillshade
        }
    }

    override fun onItemSelected(
        parent: AdapterView<*>?,
        view: View?,
        position: Int,
        id: Long
    ) {
        changeMapType(position)
    }

    override fun onNothingSelected(parent: AdapterView<*>?) {}
}
