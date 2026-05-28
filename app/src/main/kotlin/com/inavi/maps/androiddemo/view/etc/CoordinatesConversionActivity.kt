package com.inavi.maps.androiddemo.view.etc

import android.app.AlertDialog
import android.graphics.PointF
import android.os.Bundle
import android.view.View
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ActivityCoordinatesConversionBinding
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.geometry.Grs80
import com.inavi.mapsdk.geometry.Katec
import com.inavi.mapsdk.geometry.LatLng
import com.inavi.mapsdk.geometry.Tm
import com.inavi.mapsdk.geometry.Utmk
import com.inavi.mapsdk.maps.InaviMap

class CoordinatesConversionActivity : InvMapFragmentActivity<ActivityCoordinatesConversionBinding>(R.layout.activity_coordinates_conversion),
    InaviMap.OnCameraChangeListener {
    private val crosshairPoint = PointF()
    private var currentPosition = LatLng.INVALID
    private var inaviMap: InaviMap? = null

    override fun init(savedInstanceState: Bundle?) {
        super.init(savedInstanceState)
        binding.btCoordinatesConversion.setOnClickListener(this::onClickCoordinatesConversion)
    }

    override fun onMapReady(inaviMap: InaviMap?) {
        this.inaviMap = inaviMap

        inaviMap?.addOnCameraChangeListener(this)

        updateProjection()
    }

    override fun onCameraChange(p0: Int) {
        updateProjection()
    }

    private fun onClickCoordinatesConversion(v: View) {
        val wgs84 = currentPosition
        val katec = Katec(wgs84)
        val utmk = Utmk(wgs84)
        val tm = Tm(wgs84)
        val grs80 = Grs80(wgs84)

        val message = """
KATEC 좌표
${"(%.5f, %.5f)".format(katec.x, katec.y)}

UTM-K 좌표
${"(%.5f, %.5f)".format(utmk.x, utmk.y)}

TM 좌표
${"(%.5f, %.5f)".format(tm.x, tm.y)}

GRS80 좌표
${"(%.5f, %.5f)".format(grs80.x, grs80.y)}
"""

        AlertDialog.Builder(this)
            .setMessage(message)
            .setPositiveButton(R.string.inv_text_popup_ok, null)
            .show()
    }

    private fun updateProjection() {
        inaviMap?.let { map ->
            crosshairPoint.set(binding.ivProjectionCross.x + binding.ivProjectionCross.width / 2, binding.ivProjectionCross.y + binding.ivProjectionCross.height / 2)

            currentPosition = map.projection.getLatLngFromPoint(crosshairPoint)
            binding.tvCoordsWgs84Info.text = getString(R.string.inv_format_misc_coordinates_wgs84, currentPosition.latitude, currentPosition.longitude)
        }
    }
}
