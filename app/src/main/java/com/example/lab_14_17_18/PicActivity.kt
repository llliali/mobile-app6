package com.example.lab_14_17_18

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class PicActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.pic_layout)
        
        title = "Картинка"
        
        val picLink = intent.getStringExtra("picLink")
        val iv = findViewById<ImageView>(R.id.picView)
        
        Glide.with(this).load(picLink).into(iv)
    }
}
