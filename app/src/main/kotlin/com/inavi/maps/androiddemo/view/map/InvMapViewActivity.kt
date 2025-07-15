package com.inavi.maps.androiddemo.view.map

import android.os.Bundle
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.base.InvBaseActivity
import com.inavi.maps.androiddemo.databinding.ActivityInvMapViewBinding
import com.inavi.mapsdk.maps.InaviMap

class InvMapViewActivity : InvBaseActivity<ActivityInvMapViewBinding>(R.layout.activity_inv_map_view) {

    override fun init(savedInstanceState: Bundle?) {
        binding.mapView.onCreate(savedInstanceState)
        binding.mapView.getMapAsync(this@InvMapViewActivity)
    }

    override fun onStart() {
        super.onStart()
        binding.mapView.onStart()
    }

    override fun onResume() {
        super.onResume()
        binding.mapView.onResume()
    }

    override fun onPause() {
        super.onPause()
        binding.mapView.onPause()
    }

    override fun onStop() {
        super.onStop()
        binding.mapView.onStop()
    }

    override fun onLowMemory() {
        super.onLowMemory()
        binding.mapView.onLowMemory()
    }

    override fun onDestroy() {
        super.onDestroy()
        binding.mapView.onDestroy()
    }

    override fun onMapReady(p0: InaviMap?) {}
}
