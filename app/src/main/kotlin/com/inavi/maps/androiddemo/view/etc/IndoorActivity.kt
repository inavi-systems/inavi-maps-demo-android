package com.inavi.maps.androiddemo.view.etc

import androidx.appcompat.app.AlertDialog
import androidx.core.view.isGone
import androidx.core.view.isVisible
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ActivityIndoorBinding
import com.inavi.maps.androiddemo.utils.extension.setCheckListener
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.geometry.LatLng
import com.inavi.mapsdk.indoor.Floor
import com.inavi.mapsdk.indoor.Place
import com.inavi.mapsdk.maps.CameraPosition
import com.inavi.mapsdk.maps.InaviMap

class IndoorActivity : InvMapFragmentActivity<ActivityIndoorBinding>(R.layout.activity_indoor) {
    private var currentPlaceId: Int? = null
    private var floors: List<Floor> = emptyList()

    override fun onMapReady(inaviMap: InaviMap?) {
        inaviMap ?: return
        val picker = binding.floorPicker
        picker.setOnValueChangedListener { _, oldVal, newVal ->
            floors.getOrNull(newVal)?.let {
                inaviMap.setIndoorFloor(it)
            }
        }

        val marketPosition = CameraPosition(LatLng(37.49380, 127.11573), 16.0, 0.0, 0.0)
        inaviMap.cameraPosition = marketPosition
        inaviMap.setOnIndoorChangedListener { placeId, floors, floor ->
            val newFloors = floors.orEmpty()
            val placeChanged = currentPlaceId != placeId
            this.currentPlaceId = placeId
            this.floors = newFloors

            if (placeId == null || newFloors.isEmpty()) {
                picker.isGone = true
            } else {
                picker.isVisible = true
                if (placeChanged) updateFloorList(newFloors)
                selectCurrentFloor(newFloors, floor)
            }
        }

        binding.enabledIndoor.setCheckListener {
            inaviMap.enabledIndoorMap = it
        }

        binding.selectPlace.setOnClickListener {
            inaviMap.getIndoorPlaces { places -> showPlaceDialog(inaviMap, places) }
        }
        binding.clearPlace.setOnClickListener {
            inaviMap.setIndoorPlace(null, null)
        }
    }

    private fun showPlaceDialog(inaviMap: InaviMap, places: List<Place>) {
        // 장소 정보를 늦게 받으면 화면이 이미 닫혔을 수 있다.
        if (isFinishing) return
        AlertDialog.Builder(this)
            .setTitle(R.string.inv_indoor_select_place)
            .setItems(places.map { it.name }.toTypedArray()) { _, index -> showFloorDialog(inaviMap, places[index]) }
            .show()
    }

    private fun showFloorDialog(inaviMap: InaviMap, place: Place) {
        val floors = place.floors
        val names = listOf(getString(R.string.inv_indoor_last_floor)) + floors.map { it.name }
        AlertDialog.Builder(this)
            .setTitle(place.name)
            .setItems(names.toTypedArray()) { _, index ->
                inaviMap.setIndoorPlace(place.id, floors.getOrNull(index - 1)?.id)
            }
            .show()
    }

    private fun updateFloorList(newFloors: List<Floor>) {
        val picker = binding.floorPicker
        // 층 수가 줄어들 때 이전 이름 배열과 개수가 어긋나지 않도록 먼저 비운다.
        picker.displayedValues = null
        picker.minValue = 0
        picker.maxValue = newFloors.size - 1
        picker.displayedValues = newFloors.map { it.name }.toTypedArray()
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
