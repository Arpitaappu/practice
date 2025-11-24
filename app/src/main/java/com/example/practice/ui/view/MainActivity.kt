package com.example.practice.ui.view

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.practice.base.BaseActivity
import com.example.practice.databinding.ActivityMainBinding
import com.example.practice.ui.viewmodel.LoginviewModel
import com.example.practice.utils.ApiResponseCallback
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
@AndroidEntryPoint
class MainActivity : BaseActivity() {
    val loginviewModel: LoginviewModel by viewModels()
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        loginviewModel.callLoginApi()
attachObserver()
    }

    private fun attachObserver() {
        lifecycleScope.launch {
            loginviewModel.login.collect {
                when (it) {
                    is ApiResponseCallback.Loading -> {
                        showLoader()
                    }

                    is ApiResponseCallback.Failed -> {
                        dismissLoader()
                        Log.d("Anchal", "attachObserver: " + it.message.toString())

                    }

                    is ApiResponseCallback.Success -> {
                        dismissLoader()
                        Toast.makeText(this@MainActivity, "Success", Toast.LENGTH_SHORT).show()
//                        loginSuccess(it.data)

                    }

                    else -> {
                    }
                }
            }
        }
    }
}