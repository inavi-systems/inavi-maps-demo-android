package com.inavi.maps.androiddemo.view.option

import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ActivityMapOptionControllerBinding
import com.inavi.maps.androiddemo.utils.extension.setCheckListener
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.maps.InaviMap
import com.inavi.mapsdk.maps.InvMapOptions

class MapControllerActivity : InvMapFragmentActivity<ActivityMapOptionControllerBinding>(
    layoutResId = R.layout.activity_map_option_controller,
    options = InvMapOptions()
        .zoomControlVisible(true)
        .locationButtonVisible(true),
) {

    override fun onMapReady(inaviMap: InaviMap?) {
        binding.chkControllerVisibleCompass.setCheckListener { isChecked ->
            inaviMap?.uiSettings?.isCompassVisible = isChecked
        }

        binding.chkControllerVisibleScaleBar.setCheckListener { isChecked ->
            inaviMap?.uiSettings?.isScaleBarVisible = isChecked
        }

        binding.chkControllerVisibleZoom.setCheckListener { isChecked ->
            inaviMap?.uiSettings?.isZoomControlVisible = isChecked
        }

        binding.chkControllerVisibleCurLocation.setCheckListener { isChecked ->
            inaviMap?.uiSettings?.isLocationButtonVisible = isChecked
        }
    }
}
