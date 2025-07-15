package com.inavi.maps.androiddemo.view.location

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.core.app.ActivityCompat
import androidx.core.net.toUri
import com.google.android.material.snackbar.Snackbar
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ActivityUserTrackingModeBinding
import com.inavi.maps.androiddemo.view.map.InvMapFragmentActivity
import com.inavi.mapsdk.maps.FusedLocationProvider
import com.inavi.mapsdk.maps.InaviMap
import com.inavi.mapsdk.maps.InvMapOptions
import com.inavi.mapsdk.maps.OnUserTrackingModeChangedListener
import com.inavi.mapsdk.maps.UserTrackingMode

class UserTrackingModeActivity : InvMapFragmentActivity<ActivityUserTrackingModeBinding>(
    layoutResId = R.layout.activity_user_tracking_mode,
    options = InvMapOptions().locationButtonVisible(true)
), OnUserTrackingModeChangedListener, AdapterView.OnItemSelectedListener {
    private var userTrackingMode = UserTrackingMode.Tracking

    private var inaviMap: InaviMap? = null
    private var locationProvider: FusedLocationProvider? = null

    override fun init(savedInstanceState: Bundle?) {
        super.init(savedInstanceState)

        val options = resources.getStringArray(R.array.inv_option_array_location_tracking_mode)
        binding.spinnerLocation.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, options)
        binding.spinnerLocation.onItemSelectedListener = this
        locationProvider = FusedLocationProvider(this@UserTrackingModeActivity) { isGranted ->
            Snackbar.make(
                binding.spinnerLocation,
                "위치 권한을 ${if (isGranted) "허용" else "거부"} 하였습니다.",
                Snackbar.LENGTH_SHORT
            ).show()

            if (!isGranted) {
                if (!ActivityCompat.shouldShowRequestPermissionRationale(this@UserTrackingModeActivity, ACCESS_FINE_LOCATION)) {
                    AlertDialog.Builder(this@UserTrackingModeActivity).apply {
                        setMessage(R.string.inv_text_popup_location_permission_denied)
                        setNegativeButton(R.string.inv_text_popup_settings) { _, _ ->
                            startActivity(
                                Intent(
                                    Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                                    ("package:" + context.applicationContext.packageName).toUri()
                                )
                            )
                        }
                        setPositiveButton(R.string.inv_text_popup_ok, null)
                        setCancelable(false)
                    }.show()
                }
                inaviMap?.userTrackingMode = UserTrackingMode.None
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        locationProvider = null
    }

    override fun onMapReady(inaviMap: InaviMap?) {
        this.inaviMap = inaviMap
        inaviMap?.addOnUserTrackingModeChangedListener(this)
        inaviMap?.locationProvider = locationProvider
        inaviMap?.userTrackingMode = userTrackingMode
    }

    override fun onTrackingModeChanged(userTrackingMode: UserTrackingMode?) {
        if (userTrackingMode == null) {
            return
        }

        this.userTrackingMode = userTrackingMode

        when (userTrackingMode) {
            UserTrackingMode.None -> binding.spinnerLocation.setSelection(0)
            UserTrackingMode.NoTracking -> binding.spinnerLocation.setSelection(1)
            UserTrackingMode.Tracking -> binding.spinnerLocation.setSelection(2)
            UserTrackingMode.TrackingCompass -> binding.spinnerLocation.setSelection(3)
        }
    }

    override fun onItemSelected(
        parent: AdapterView<*>?,
        view: View?,
        position: Int,
        id: Long
    ) {
        when (position) {
            0 -> setUserTrackingMode(UserTrackingMode.None)
            1 -> setUserTrackingMode(UserTrackingMode.NoTracking)
            2 -> setUserTrackingMode(UserTrackingMode.Tracking)
            3 -> setUserTrackingMode(UserTrackingMode.TrackingCompass)
        }
    }

    override fun onNothingSelected(parent: AdapterView<*>?) {}

    private fun setUserTrackingMode(mode: UserTrackingMode) {
        inaviMap?.userTrackingMode = mode
    }

    companion object {
        private const val ACCESS_FINE_LOCATION = "android.permission.ACCESS_FINE_LOCATION"
    }
}
