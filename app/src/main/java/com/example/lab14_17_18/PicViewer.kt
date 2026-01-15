package com.example.lab14_17_18

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.bumptech.glide.Glide

class PicViewer : AppCompatActivity() {
    private var picLink: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.pic_viewer)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        picLink = intent.getStringExtra("picLink")
        val iv = findViewById<ImageView>(R.id.picViewer)
        Glide.with(this).load(picLink).into(iv)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.toolbar_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_favorite -> {
                // Задание 2: Toast
                Toast.makeText(this, "Добавлено в Избранное", Toast.LENGTH_SHORT).show()
                
                // Задание 3: Возврат результата и завершение
                val resultIntent = Intent()
                resultIntent.putExtra("picLink", picLink)
                resultIntent.putExtra("isFavorite", true)
                setResult(RESULT_OK, resultIntent)
                finish()
                true
            }
            android.R.id.home -> {
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
