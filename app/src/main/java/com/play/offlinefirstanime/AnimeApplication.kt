package com.play.offlinefirstanime

import android.app.Application
import androidx.room.Room
import com.play.offlinefirstanime.api.ApiInterface
import com.play.offlinefirstanime.database.AnimeDatabase
import com.play.offlinefirstanime.repo.MainRepo
import com.play.offlinefirstanime.repo.MainRepoImplementation
import com.play.offlinefirstanime.retrofit.RetrofitInstance

class AnimeApplication: Application() {

    val mainRepo: MainRepo by lazy {
        val animeDb = Room.databaseBuilder(
            applicationContext,
            AnimeDatabase::class.java,
            "anime_database"
        ).build()

        val animeDao = animeDb.animeDao()
        val apiInterface = RetrofitInstance.getInstance().create(ApiInterface::class.java)

        MainRepoImplementation(animeDao, apiInterface)
    }

}