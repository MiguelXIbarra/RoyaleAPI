package com.example.royaleapi.network

import retrofit2.http.GET

interface IpApiService {
    @GET("https://api.ipify.org")
    suspend fun getPublicIp(): String
}
