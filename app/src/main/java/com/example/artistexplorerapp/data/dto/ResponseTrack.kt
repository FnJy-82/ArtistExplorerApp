package com.example.artistexplorerapp.data.dto

import com.google.gson.annotations.SerializedName

data class ResponseTrack(
    @SerializedName("idTrack")
    val idTrack: String?,

    @SerializedName("strTrack")
    val strTrack: String?,

    @SerializedName("intDuration")
    val intDuration: String?
)