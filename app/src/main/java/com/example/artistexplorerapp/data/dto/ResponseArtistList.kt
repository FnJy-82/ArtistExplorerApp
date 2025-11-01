package com.example.artistexplorerapp.data.dto

import com.google.gson.annotations.SerializedName

// This new DTO matches the JSON structure { "artists": [ ... ] }
data class ResponseArtistList(
    @SerializedName("artists")
    val artists: List<ResponseArtist>?
)