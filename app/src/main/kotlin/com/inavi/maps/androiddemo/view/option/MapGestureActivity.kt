package com.inavi.maps.androiddemo.view.option

import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ActivityMapOptionGestureBinding
import com.inavi.maps.androiddemo.utils.extension.setCheckListener
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.maps.InaviMap

class MapGestureActivity : InvMapFragmentActivity<ActivityMapOptionGestureBinding>(R.layout.activity_map_option_gesture) {

    override fun onMapReady(inaviMap: InaviMap?) {
        binding.chkGestureEnabledScroll.setCheckListener { isChecked ->
            inaviMap?.uiSettings?.isScrollGesturesEnabled = isChecked
        }

        binding.chkGestureEnabledZoom.setCheckListener { isChecked ->
            inaviMap?.uiSettings?.isZoomGesturesEnabled = isChecked
        }

        binding.chkGestureEnabledTilt.setCheckListener { isChecked ->
            inaviMap?.uiSettings?.isTiltGesturesEnabled = isChecked
        }

        binding.chkGestureEnabledRotate.setCheckListener { isChecked ->
            inaviMap?.uiSettings?.isRotateGesturesEnabled = isChecked
        }

        binding.chkGestureFocalCenter.setCheckListener { isChecked ->
            inaviMap?.uiSettings?.isFocalPointCenter = isChecked
        }
    }
}
