package com.example.artistexplorerapp.data.dto

import com.google.gson.annotations.SerializedName

data class ResponseAlbumList(
    @SerializedName("album")
    val album: List<ResponseAlbum>?
)