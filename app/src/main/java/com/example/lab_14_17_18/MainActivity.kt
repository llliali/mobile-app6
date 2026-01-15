package com.example.lab_14_17_18

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar
import com.google.gson.Gson
import okhttp3.*
import timber.log.Timber
import java.io.IOException

class MainActivity : AppCompatActivity() {
    private lateinit var rView: RecyclerView
    private val client = OkHttpClient()
    private val flickrUrl = "https://api.flickr.com/services/rest/?method=flickr.photos.search&api_key=ff49fcd4d4a08aa6aafb6ea3de826464&tags=cat&format=json&nojsoncallback=1"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (Timber.treeCount == 0) Timber.plant(Timber.DebugTree())

        // Задание 1: Кнопка с фиксированной картинкой
        findViewById<Button>(R.id.btn_show_pic).setOnClickListener {
            val intent = Intent(this, PicActivity::class.java)
            intent.putExtra("picLink", "https://i.pinimg.com/originals/a4/40/01/a44001c3c3a44719602e3a891f753c15.jpg")
            startActivity(intent)
        }

        // Задание 2: RecyclerView (GSON)
        rView = findViewById(R.id.rView)
        rView.layoutManager = GridLayoutManager(this, 2)
        fetchData()
    }

    private fun fetchData() {
        val request = Request.Builder().url(flickrUrl).build()
        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) { Timber.e(e) }
            override fun onResponse(call: Call, response: Response) {
                val json = response.body?.string() ?: ""
                val wrapper = Gson().fromJson(json, Wrapper::class.java)
                runOnUiThread {
                    rView.adapter = PhotoAdapter(this@MainActivity, wrapper.photos.photo) { photo ->
                        // Задание 2 & 3: Открыть PicViewer
                        val intent = Intent(this@MainActivity, PicViewer::class.java)
                        intent.putExtra("picLink", photo.url)
                        startActivityForResult(intent, 1001)
                    }
                }
            }
        })
    }

    // Задание 3: Обработка результата
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 1001 && resultCode == RESULT_OK) {
            val link = data?.getStringExtra("picLink") ?: ""
            val isFav = data?.getBooleanExtra("isFavorite", false) ?: false
            
            if (isFav) {
                val snack = Snackbar.make(findViewById(R.id.rView), "Картинка добавлена в избранное", Snackbar.LENGTH_LONG)
                snack.setAction("Открыть") {
                    val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(link))
                    startActivity(browserIntent)
                }
                snack.show()
            }
        }
    }
}
