package com.inavi.maps.androiddemo.base

import android.os.Bundle
import androidx.annotation.LayoutRes
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding

abstract class BaseActivity<T: ViewDataBinding>(
    @LayoutRes private val layoutResId: Int,
) : AppCompatActivity(layoutResId) {

    protected lateinit var binding: T

    protected open val edgeToEdgeEnabled: Boolean = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (edgeToEdgeEnabled) {
            enableEdgeToEdge()
        }
        binding = DataBindingUtil.setContentView(this, layoutResId)
        binding.lifecycleOwner = this

        if (edgeToEdgeEnabled) {
            // Apply system bar insets (status + navigation) as padding so content isn't obscured
            ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
                val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
                WindowInsetsCompat.CONSUMED
            }
        }

        init(savedInstanceState)
    }

    abstract fun init(savedInstanceState: Bundle?)
}
