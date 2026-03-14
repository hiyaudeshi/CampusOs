package com.campusos.app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.campusos.app.databinding.ActivityPhotoFrameBinding

// EXPERIMENT 6 EP21 — Stylish Photo Frame
class PhotoFrameActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPhotoFrameBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPhotoFrameBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.btnPhotoBack.setOnClickListener { finish() }
    }
}