package com.play.offlinefirstanime.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.play.offlinefirstanime.model.AnimeContents
import com.play.offlinefirstanime.repo.MainRepo
import com.play.offlinefirstanime.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val mainRepo: MainRepo,
    ): ViewModel() {

    private val _animeUiListResult = MutableStateFlow<Resource<List<AnimeContents>>>(Resource.Loading)
    val animeUiListResult: StateFlow<Resource<List<AnimeContents>>> = _animeUiListResult

    init {
        getMainAnimeList()
    }

    private fun getMainAnimeList() {

        //launch here is in Main Dispatchers
        viewModelScope.launch {
            mainRepo.retrieveCombinedApiAndBookmarkedAnime().collect {
                Log.d("test", "addOrRemoveBookmark: get main anime list fun collected now emit")
                _animeUiListResult.value = it
            }
        }
    }


    fun addOrRemoveBookmark(anime: AnimeContents) {

        //launch here is in Main Dispatchers
        viewModelScope.launch {
            if (anime.isBookmarked) {
                Log.d("test", "addOrRemoveBookmark: yes it's bookmarked, so remove")
                mainRepo.removeAnimeFromBookmark(anime)
            } else {
                Log.d("test", "addOrRemoveBookmark: not bookmarked, so add")
                mainRepo.bookmarkAnime(anime)
            }
        }
    }
}