package com.example.artistexplorerapp.data.dto

import com.google.gson.annotations.SerializedName

data class ResponseArtist(
    @SerializedName("idArtist")
    val idArtist: String?,

    @SerializedName("strArtist")
    val strArtist: String?,

    @SerializedName("strGenre")
    val strGenre: String?,

    @SerializedName("strArtistThumb")
    val strArtistThumb: String?,

    @SerializedName("strBiographyEN")
    val strBiographyEN: String?
)