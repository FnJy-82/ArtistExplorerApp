package com.example.artistexplorerapp.data.repository

import android.util.Log
import com.example.artistexplorerapp.data.dto.ResponseAlbum
import com.example.artistexplorerapp.data.dto.ResponseAlbumList
import com.example.artistexplorerapp.data.dto.ResponseArtist
import com.example.artistexplorerapp.data.dto.ResponseArtistList
import com.example.artistexplorerapp.data.service.ArtistServerService
import com.example.artistexplorerapp.ui.model.Album
import com.example.artistexplorerapp.ui.model.Artist
import com.example.artistexplorerapp.ui.model.Song

class ArtistServerRepository(private val service: ArtistServerService) {

    suspend fun GetArtist(name: String): Artist? {
        val dataFromAPI = service.getArtist(artistName = name)

        if (dataFromAPI.isSuccessful) {
            val responseBody: ResponseArtistList? = dataFromAPI.body()
            val artistData: ResponseArtist? = responseBody?.artists?.firstOrNull()

            if (artistData != null) {
                val artist = Artist(
                    id = artistData.idArtist?.toIntOrNull() ?: 0,
                    name = artistData.strArtist ?: "Unknown Artist",
                    genre = artistData.strGenre ?: "Unknown Genre",
                    bannerId = artistData.strArtistThumb,
                    biography = artistData.strBiographyEN ?: "Unknown"
                )
                return artist
            }
        }
        return null
    }

    suspend fun GetAlbum(name: String): List<Album> {

        val dataFromAPI = service.getAlbum(artistName = name)

        if (dataFromAPI.isSuccessful) {

            val dataAPIBody: ResponseAlbumList? = dataFromAPI.body()
            dataAPIBody?.album?.let { albumListFromApi ->
                val dataAlbum = mutableListOf<Album>()
                for (data in albumListFromApi) {
                    val album = Album(
                        albumName = data.strAlbum ?: "Unknown",
                        coverImg = data.strAlbumThumb,
                        releaseYear = data.intYearReleased?.toIntOrNull() ?: 0,
                        genre = data.strGenre ?: "Unknown",
                        description = data.strDescriptionEN ?: "Unknown",
                        songList = listOf()
                    )
                    dataAlbum.add(album)
                }
                return dataAlbum
            }
        }
        return emptyList()
    }


    suspend fun GetAlbumById(id: String): Album? {
        try {
            // This call now correctly expects a Response<ResponseAlbumList>
            val response = service.getAlbumById(albumId = id)

            if (response.isSuccessful) {
                // 1. Get the body which is a ResponseAlbumList
                val responseBody: ResponseAlbumList? = response.body()

                // 2. Get the first album from the list inside the response
                val singleAlbumData: ResponseAlbum? = responseBody?.album?.firstOrNull()

                // 3. If an album was found, map it safely
                if (singleAlbumData != null) {
                    val album = Album(
                        albumName = singleAlbumData.strAlbum ?: "Unknown",
                        coverImg = singleAlbumData.strAlbumThumb,
                        releaseYear = singleAlbumData.intYearReleased?.toIntOrNull() ?: 0,
                        genre = singleAlbumData.strGenre ?: "Unknown",
                        description = singleAlbumData.strDescriptionEN ?: "Unknown",
                        songList = listOf()
                    )
                    return album
                }
            }
            // If anything fails, return null
            return null
        } catch (e: Exception) {
            Log.e("Repo", "Error fetching album by ID", e)
            return null
        }
    }

    suspend fun GetSongByAlbum(id: String): Song? {
        try {
            val songItem = service.getSongByAlbum(albumId = id)
            if (songItem.isSuccessful) {
                val songData = songItem.body()
                val songFromApi = songData?.track?.firstOrNull()

                if (songFromApi != null) {
                    val song = Song(
                        title = songFromApi.strTrack ?: "Unknown Title",
                        songLength = songFromApi.intDuration?.toIntOrNull() ?: 0
                    )
                    return song
                }
            }
            return null
        } catch (e: Exception) {
            Log.e("Repo", "Error fetching song", e)
            return null
        }
    }
}