package com.example.cosmowatch

import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET("launches/?limit=10")
    suspend fun getLaunches(): Response<LaunchResponse>
}