package com.example.artistexplorerapp.ui.model

data class Album(
    val albumName: String,
    val coverImg: String?,
    val releaseYear: Int,
    val genre: String,
    val description: String,
    val songList: List<Song>
)