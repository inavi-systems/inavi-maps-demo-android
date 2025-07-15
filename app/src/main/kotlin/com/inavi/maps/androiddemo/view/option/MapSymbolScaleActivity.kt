package com.inavi.maps.androiddemo.view.option

import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ActivityMapOptionSymbolScaleBinding
import com.inavi.maps.androiddemo.utils.extension.setCheckListener
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.maps.InaviMap

class MapSymbolScaleActivity : InvMapFragmentActivity<ActivityMapOptionSymbolScaleBinding>(R.layout.activity_map_option_symbol_scale) {

    override fun onMapReady(inaviMap: InaviMap?) {
        binding.chkSymbolScale.setCheckListener { isChecked ->
            inaviMap?.symbolScale = when (isChecked) {
                true -> 1.6
                false -> 1.0
            }
        }
    }
}
