package com.inavi.maps.androiddemo.view.option

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ActivityMapOptionLanguageMarkerBinding
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.geometry.LatLng
import com.inavi.mapsdk.maps.CameraUpdate
import com.inavi.mapsdk.maps.InaviMap
import com.inavi.mapsdk.maps.InvMapOptions
import com.inavi.mapsdk.style.shapes.InvMarker
import com.inavi.mapsdk.style.shapes.InvMarkerIcons

/**
 * 마커 이름의 다국어 표시와 [InvMapOptions.localIdeographFontFamilyEnabled] 옵션을 확인하는 예제.
 *
 * 아래 목록은 기기 글꼴(TextView)로 그린 "원래 보여야 할 글자"이므로 지도 위 마커 이름과 비교하면 된다.
 */
class MapLanguageMarkerActivity : InvMapFragmentActivity<ActivityMapOptionLanguageMarkerBinding>(
    layoutResId = R.layout.activity_map_option_language_marker,
    options = InvMapOptions().localIdeographFontFamilyEnabled(deviceFontEnabled),
), AdapterView.OnItemSelectedListener {

    private data class Sample(val label: String, val title: String, val position: LatLng)

    // 2열 4행으로 배치해 한 화면에 모두 보이게 한다.
    private val samples = listOf(
        Sample("한글", "경복궁", LatLng(37.57700, 126.97250)),
        Sample("영문", "Gyeongbokgung", LatLng(37.57700, 126.97850)),
        Sample("일본어(가나)", "ひらがな カタカナ", LatLng(37.57500, 126.97250)),
        Sample("일본어(한자)", "景福宮", LatLng(37.57500, 126.97850)),
        Sample("중국어(간체)", "景福宫 广场", LatLng(37.57300, 126.97250)),
        Sample("한글+일본어", "경복궁 けいふくきゅう", LatLng(37.57300, 126.97850)),
        Sample("한글+한자", "경복궁 景福宮", LatLng(37.57100, 126.97250)),
        Sample("문장부호", "「東京」、。", LatLng(37.57100, 126.97850)),
    )

    private val languageLabels: Array<String> by lazy {
        resources.getStringArray(R.array.inv_option_array_map_language_labels)
    }
    private val languageCodes: Array<String> by lazy {
        resources.getStringArray(R.array.inv_option_array_map_language_codes)
    }

    private var inaviMap: InaviMap? = null

    override fun init(savedInstanceState: Bundle?) {
        super.init(savedInstanceState)

        binding.tvMarkerLegend.text = samples.mapIndexed { index, sample ->
            "${index + 1}. ${sample.label} : ${sample.title}"
        }.joinToString("\n")

        binding.switchDeviceFont.isChecked = deviceFontEnabled
        binding.switchDeviceFont.setOnCheckedChangeListener { _, checked ->
            // 지도를 만들 때만 적용되는 옵션이라 화면을 새로 연다. (recreate는 이전 옵션의 지도를 복원한다)
            deviceFontEnabled = checked
            finish()
            startActivity(intent)
        }

        binding.spinMapLanguage.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, languageLabels)
        binding.spinMapLanguage.onItemSelectedListener = this
    }

    override fun onMapReady(inaviMap: InaviMap?) {
        this.inaviMap = inaviMap
        inaviMap ?: return

        samples.forEachIndexed { index, sample ->
            InvMarker().apply {
                position = sample.position
                iconImage = InvMarkerIcons.BLUE
                title = "${index + 1}. ${sample.title}"
                titleSize = 14f
                map = inaviMap
            }
        }

        inaviMap.moveCamera(CameraUpdate.targetTo(LatLng(37.57420, 126.97550), 15.0))

        val initialPosition = languageCodes.indexOf(inaviMap.language).coerceAtLeast(0)
        binding.spinMapLanguage.setSelection(initialPosition)
    }

    override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
        val code = languageCodes.getOrNull(position) ?: return
        inaviMap?.language = code
    }

    override fun onNothingSelected(parent: AdapterView<*>?) {}

    companion object {
        private var deviceFontEnabled = false
    }
}
