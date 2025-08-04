package com.play.offlinefirstanime.api

import com.play.offlinefirstanime.responsemodel.MainAnimeResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiInterface {

    @GET("anime")
    fun getAllAnimes(
        @Query("limit")
        limit: Int
    ): Call<MainAnimeResponse>

}