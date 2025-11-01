package com.example.artistexplorerapp.data.dto

import com.google.gson.annotations.SerializedName

data class ResponseTrackList(
    @SerializedName("track")
    val track: List<ResponseTrack>?
)