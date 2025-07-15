package com.inavi.maps.androiddemo.view.map

import android.os.Bundle
import androidx.annotation.LayoutRes
import androidx.databinding.ViewDataBinding
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.base.InvBaseActivity
import com.inavi.mapsdk.maps.InaviMap
import com.inavi.mapsdk.maps.InvMapFragment
import com.inavi.mapsdk.maps.InvMapOptions

open class InvMapFragmentActivity<T: ViewDataBinding>
constructor(
    @LayoutRes private val layoutResId: Int,
    private val options: InvMapOptions?,
) : InvBaseActivity<T>(layoutResId) {

    constructor() : this(
        layoutResId = R.layout.activity_inv_map_fragment,
        options = null,
    )

    constructor(layoutResId: Int) : this(
        layoutResId = layoutResId,
        options = null,
    )

    constructor(options: InvMapOptions?) : this(
        layoutResId = R.layout.activity_inv_map_fragment,
        options = options,
    )

    override fun init(savedInstanceState: Bundle?) {
        initUI()
    }

    override fun onMapReady(inaviMap: InaviMap?) {}

    private fun initUI() {
        val mapFragment = supportFragmentManager.findFragmentById(R.id.map_fragment) as? InvMapFragment
            ?: InvMapFragment.newInstance(options).also {
                supportFragmentManager.beginTransaction()
                    .add(R.id.map_fragment, it)
                    .commit()
            }

        mapFragment?.getMapAsync(this)
    }
}
