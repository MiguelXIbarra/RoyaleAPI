package com.example.royaleapi.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.converter.scalars.ScalarsConverterFactory

object RetrofitInstance {
    private const val BASE_URL = "https://royaleapi-7t3w.onrender.com/v1/"

    val api: ClashRoyaleApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ClashRoyaleApi::class.java)
    }

    val ipDetector: IpApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://api.ipify.org/")
            .addConverterFactory(ScalarsConverterFactory.create())
            .build()
            .create(IpApiService::class.java)
    }
}
