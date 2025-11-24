package com.example.practice.utils

import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.Window
import android.widget.ProgressBar
import com.example.practice.R


class CommonProgressDialog(context: Context) : Dialog(context) {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        getWindow()?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        setContentView(R.layout.custom_progress_dialog)
        var progress_bar = findViewById<ProgressBar>(R.id.progress_bar)
        progress_bar
            .isIndeterminate = true
//        progress_bar.+ter(LightingColorFilter(-0x1000000, Color.parseColor("#FFFFFF")))

        setCanceledOnTouchOutside(false)
        setCancelable(false)
    }



}
