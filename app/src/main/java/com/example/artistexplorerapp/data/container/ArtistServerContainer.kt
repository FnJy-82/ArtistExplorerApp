package com.example.artistexplorerapp.data.container

import com.example.artistexplorerapp.data.repository.ArtistServerRepository
import com.example.artistexplorerapp.data.service.ArtistServerService
import com.google.gson.GsonBuilder
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

class ArtistServerContainer {

    companion object{
        val BASE_URL = "https://www.theaudiodb.com/api/v1/json/123/"
    }
    private val client = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    private val retrofit = Retrofit.Builder()
        .addConverterFactory(GsonConverterFactory.create(GsonBuilder().create()))
        .baseUrl(BASE_URL)
        .client(client)
        .build()

    private val retrofitService: ArtistServerService by lazy {
        retrofit.create(ArtistServerService::class.java)
    }

    val ArtistServerRepository : ArtistServerRepository by lazy {
        ArtistServerRepository(retrofitService)
    }
}