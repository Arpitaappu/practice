package com.example.practice.base

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.practice.databinding.ActivityBaseBinding
import com.example.practice.utils.CommonProgressDialog
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
open class BaseActivity : AppCompatActivity() {
    lateinit var pdialog: CommonProgressDialog
    lateinit var baseBinding: ActivityBaseBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        baseBinding = ActivityBaseBinding.inflate(layoutInflater)
        setContentView(baseBinding.root)
        pdialog = CommonProgressDialog(this@BaseActivity)


    }

    fun showLoader() {
        try {
            if (pdialog != null && !pdialog.isShowing) {
                pdialog.show()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun dismissLoader() {
        try {
            if (pdialog != null && pdialog.isShowing) {
                pdialog.dismiss()
            }

        } catch (e: Exception) {
            e.printStackTrace()
        }

    }


}