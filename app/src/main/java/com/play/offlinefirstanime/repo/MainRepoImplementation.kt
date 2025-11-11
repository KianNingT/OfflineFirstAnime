package com.play.offlinefirstanime.repo

import android.util.Log
import com.play.offlinefirstanime.R
import com.play.offlinefirstanime.api.ApiInterface
import com.play.offlinefirstanime.database.dao.AnimeDao
import com.play.offlinefirstanime.database.entity.AnimeEntity
import com.play.offlinefirstanime.model.AnimeContents
import com.play.offlinefirstanime.responsemodel.MainAnimeResponse
import com.play.offlinefirstanime.util.Resource
import com.play.offlinefirstanime.retrofit.RetrofitInstance
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class MainRepoImplementation(
    private val animeDao: AnimeDao,
    private val apiInterface: ApiInterface
): MainRepo {

    override fun retrieveMainAnimeList(): Flow<Resource<MainAnimeResponse>> {
        return flow {
            val result = apiInterface.getAllAnimes(25).execute()
            when (result.isSuccessful) {
                true -> {
                    Log.d("test", "retrieveMainAnimeList: ${result.body()}")
                    result.body()?.let {
                        emit(Resource.Success(it))
                    } ?: run {
                        emit(Resource.Failure(Exception("Failed because result body is null")))
                    }
                }

                false -> {
                    emit(Resource.Failure(Exception("Failed with message: ${result.errorBody()}")))
                }
            }
        }.catch {
            emit(Resource.Failure(Exception("exception caught")))
        }.flowOn(Dispatchers.IO)
    }


    override suspend fun bookmarkAnime(animeToAdd: AnimeContents) {
        val animeEntity = AnimeEntity(
            animeId = animeToAdd.animeId,
            animeName = animeToAdd.englishTitle ?: animeToAdd.oriTitle,
            bookmarked = true,
            )
        Log.d("test", "addOrRemoveBookmark: running add anime to bookmark now")
        animeDao.insert(animeEntity)
    }

    override suspend fun removeAnimeFromBookmark(animeToAdd: AnimeContents) {
        Log.d("test", "addOrRemoveBookmark: running delete anime from bookmark db now")
        animeDao.deleteById(animeToAdd.animeId)
    }

    override fun retrieveBookmarkedAnime(): Flow<List<AnimeEntity>> {
        Log.d("test", "addOrRemoveBookmark: trigger flow of retrieve bookmarked anime")
        //room automatically makes this function reactive with flow without having to specifically write .emit()
        //so that whoever is subscribed to this flow will immediately received the latest status
        return animeDao.getBookmarkedAnime().flowOn(Dispatchers.IO)
    }


    override fun retrieveCombinedApiAndBookmarkedAnime(): Flow<Resource<List<AnimeContents>>> {
        return combine(
            retrieveMainAnimeList(), // Flow<Resource<MainAnimeResponse>>
            retrieveBookmarkedAnime() // Flow<List<AnimeEntity>>
        ) { apiResult, bookmarkedList ->
            Log.d("test", "addOrRemoveBookmark: enter retrieve fun")
            when (apiResult) {
                is Resource.Success -> {
                    Log.d("test", "addOrRemoveBookmark: retrieve fun success")
                    //create a set of bookmark ids so no duplicate of anime
                    val bookmarkedIds = bookmarkedList.map { it.animeId }.toSet()

                    /*create a new list of anime.
                      create new anime object by using .copy() and mark anime as isBookmarked if it's in bookmark set
                      if not, then just remain as false. list remain same size, just mark as true if in set.*/
                    val mergedList = apiResult.result.data.map { anime ->
                        anime.copy(isBookmarked = anime.animeId in bookmarkedIds)
                    }

                    //return this last line in flow<resource>
                    Log.d("test", "addOrRemoveBookmark: retrieve fun emit")
                    Resource.Success(mergedList)
                }

                is Resource.Failure -> Resource.Failure(apiResult.exception)

                is Resource.Loading -> Resource.Loading
            }
        }.flowOn(Dispatchers.IO)
    }

}