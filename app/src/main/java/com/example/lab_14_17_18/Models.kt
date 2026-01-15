package com.example.lab_14_17_18

data class Wrapper(val photos: PhotoPage, val stat: String)
data class PhotoPage(val photo: List<Photo>)
data class Photo(val id: String, val secret: String, val server: String, val farm: Int, val title: String) {
    val url: String get() = "https://farm${farm}.staticflickr.com/${server}/${id}_${secret}_z.jpg"
}
