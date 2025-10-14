package com.inavi.maps.androiddemo.view.etc

import android.os.Bundle
import androidx.core.view.isGone
import androidx.core.view.isVisible
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ActivityIndoorBinding
import com.inavi.maps.androiddemo.utils.extension.setCheckListener
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.geometry.LatLng
import com.inavi.mapsdk.indoor.Floor
import com.inavi.mapsdk.maps.CameraPosition
import com.inavi.mapsdk.maps.InaviMap

class IndoorActivity : InvMapFragmentActivity<ActivityIndoorBinding>(R.layout.activity_indoor) {
    private var currentPlaceId: Int? = null
    private var floors: List<Floor> = emptyList()
    private var currentFloor: Floor? = null

    override fun init(savedInstanceState: Bundle?) {
        super.init(savedInstanceState)
    }

    override fun onMapReady(inaviMap: InaviMap?) {
        inaviMap ?: return
        val picker = binding.floorPicker
        picker.setOnValueChangedListener { _, oldVal, newVal ->
            floors.getOrNull(newVal)?.let {
                inaviMap.setIndoorFloor(it)
            }
        }

        picker.setFormatter { value -> floors.getOrNull(value)?.name ?: "" }

        val marketPosition = CameraPosition(LatLng(37.49380, 127.11573), 16.0, 0.0, 0.0)
        inaviMap.cameraPosition = marketPosition
        inaviMap.setOnIndoorChangedListener { placeId, floors, floor ->
            val placeChanged = currentPlaceId != placeId
            if (placeChanged) {
                this.currentPlaceId = placeId
                this.floors = floors
                this.currentFloor = floor

                if (placeId == null) {
                    picker.isGone = true
                } else {
                    picker.isVisible = true
                    updateFloorList(floors, floor)
                    selectCurrentFloor(floors, floor)
                }
            }
        }

        binding.enabledIndoor.setCheckListener {
            inaviMap.enabledIndoorMap = it
        }
    }

    private fun updateFloorList(newFloors: List<Floor>, selectedFloor: Floor?) {
        val picker = binding.floorPicker
        picker.minValue = 0
        picker.maxValue = newFloors.size - 1
        selectedFloor ?: return
    }

    private fun selectCurrentFloor(newFloors: List<Floor>, selectedFloor: Floor?) {
        selectedFloor ?: return
        val picker = binding.floorPicker
        val index = newFloors.indexOfFirst { it.id == selectedFloor.id }
        if (index != -1) {
            picker.value = index
        }
    }
}