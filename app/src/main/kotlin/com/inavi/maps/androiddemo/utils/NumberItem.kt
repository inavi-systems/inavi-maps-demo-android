package com.inavi.maps.androiddemo.utils

import com.inavi.mapsdk.geometry.LatLng
import com.inavi.mapsdk.style.clustering.ClusterItem

data class NumberItem(
    private val position: LatLng,
    val number: Int,
) : ClusterItem {

    override fun getPosition() = position
}
