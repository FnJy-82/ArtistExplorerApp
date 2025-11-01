package com.example.artistexplorerapp.data.service

import com.example.artistexplorerapp.data.dto.ResponseAlbumList
import com.example.artistexplorerapp.data.dto.ResponseArtist
import com.example.artistexplorerapp.data.dto.ResponseArtistList
import com.example.artistexplorerapp.data.dto.ResponseTrackList
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ArtistServerService {

    @GET("search.php")
    suspend fun getArtist(
        @Query("s") artistName: String
    ): Response<ResponseArtistList>

    @GET("searchalbum.php")
    suspend fun getAlbum(
        @Query("s") artistName: String
    ): Response<ResponseAlbumList>

    @GET("album.php")
    suspend fun getAlbumById(
        @Query("m") albumId: String
    ): Response<ResponseAlbumList>

    @GET("track.php")
    suspend fun getSongByAlbum(
        @Query("m") albumId: String
    ): Response<ResponseTrackList>
}
