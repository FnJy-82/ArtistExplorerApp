package com.example.artistexplorerapp.data.dto

import com.google.gson.annotations.SerializedName

data class ResponseAlbum(
    @SerializedName("strAlbum")
    val strAlbum: String?,

    @SerializedName("strAlbumThumb")
    val strAlbumThumb: String?,

    @SerializedName("intYearReleased")
    val intYearReleased: String?,

    @SerializedName("strGenre")
    val strGenre: String?,

    @SerializedName("strDescriptionEN")
    val strDescriptionEN: String?
)