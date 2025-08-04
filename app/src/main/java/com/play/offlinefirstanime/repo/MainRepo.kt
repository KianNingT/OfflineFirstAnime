package com.play.offlinefirstanime.repo

import com.play.offlinefirstanime.database.entity.AnimeEntity
import com.play.offlinefirstanime.model.AnimeContents
import com.play.offlinefirstanime.responsemodel.MainAnimeResponse
import com.play.offlinefirstanime.util.Resource
import kotlinx.coroutines.flow.Flow

interface MainRepo {

    fun retrieveMainAnimeList(): Flow<Resource<MainAnimeResponse>>

    suspend fun bookmarkAnime(animeToAdd: AnimeContents)

    suspend fun removeAnimeFromBookmark(animeToAdd: AnimeContents)

    fun retrieveBookmarkedAnime(): Flow<List<AnimeEntity>>

    fun retrieveCombinedApiAndBookmarkedAnime(): Flow<Resource<List<AnimeContents>>>
}