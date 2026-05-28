package com.inavi.maps.androiddemo.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import com.inavi.maps.androiddemo.R
import com.inavi.maps.androiddemo.databinding.ViewCustomInfoWindowBinding
import com.inavi.mapsdk.style.shapes.InvInfoWindow
import com.inavi.mapsdk.style.shapes.InvInfoWindowViewAdapter

class CustomInfoWindowViewAdapter(
    private val context: Context,
) : InvInfoWindowViewAdapter() {

    private val holder: ViewHolder by lazy {
        ViewHolder(
            binding = ViewCustomInfoWindowBinding.inflate(
                LayoutInflater.from(context),
                null,
                false
            )
        )
    }

    override fun getView(infoWindow: InvInfoWindow): View {
        holder.bind(infoWindow)

        return holder.getView()
    }

    inner class ViewHolder(
        private val binding: ViewCustomInfoWindowBinding,
    ) {

        fun bind(infoWindow: InvInfoWindow) {
            val marker = infoWindow.marker

            when (marker != null) {
                true -> {
                    binding.customInfoWindowIcon.setImageResource(R.drawable.ic_place_black_24dp)
                    binding.customInfoWindowText.text = marker.tag.toString()
                }
                else -> {
                    binding.customInfoWindowIcon.setImageResource(R.drawable.ic_my_location_black_24dp)
                    binding.customInfoWindowText.text = context.getString(
                        R.string.inv_format_custom_info_window_on_map,
                        infoWindow.position.latitude,
                        infoWindow.position.longitude,
                    )
                }
            }
        }

        fun getView(): View {
            return binding.root
        }
    }
}
