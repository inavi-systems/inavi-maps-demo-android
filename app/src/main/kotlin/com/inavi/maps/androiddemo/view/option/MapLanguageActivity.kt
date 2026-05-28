package com.inavi.maps.androiddemo.view.option

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ActivityMapOptionLanguageBinding
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.maps.InaviMap

class MapLanguageActivity : InvMapFragmentActivity<ActivityMapOptionLanguageBinding>(R.layout.activity_map_option_language),
    AdapterView.OnItemSelectedListener {

    private var inaviMap: InaviMap? = null

    private val languageLabels: Array<String> by lazy {
        resources.getStringArray(R.array.inv_option_array_map_language_labels)
    }
    private val languageCodes: Array<String> by lazy {
        resources.getStringArray(R.array.inv_option_array_map_language_codes)
    }

    override fun init(savedInstanceState: Bundle?) {
        super.init(savedInstanceState)

        binding.spinMapLanguage.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, languageLabels)
        binding.spinMapLanguage.onItemSelectedListener = this
    }

    override fun onMapReady(inaviMap: InaviMap?) {
        this.inaviMap = inaviMap
        inaviMap ?: return
        val initialPosition = languageCodes.indexOf(inaviMap.language).coerceAtLeast(0)
        binding.spinMapLanguage.setSelection(initialPosition)
    }

    override fun onItemSelected(
        parent: AdapterView<*>?,
        view: View?,
        position: Int,
        id: Long
    ) {
        val code = languageCodes.getOrNull(position) ?: return
        inaviMap?.language = code
    }

    override fun onNothingSelected(parent: AdapterView<*>?) {}
}
