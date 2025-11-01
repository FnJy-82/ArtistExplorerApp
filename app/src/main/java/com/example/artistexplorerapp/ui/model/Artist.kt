package com.example.artistexplorerapp.ui.model

data class Artist(
    val id: Int,
    val name: String,
    val genre: String,
    val bannerId: String?,
    val biography: String
)