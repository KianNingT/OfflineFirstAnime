package com.play.offlinefirstanime.model

import com.google.gson.annotations.SerializedName

data class AnimeContents(
    @SerializedName("title")
    val oriTitle: String?,
    @SerializedName("title_english")
    val englishTitle: String?,
    @SerializedName("mal_id")
    val animeId: Int,
    //use internally only with RoomDB's data
    val isBookmarked: Boolean = false


) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false
        other as AnimeContents
        return animeId == other.animeId &&
                isBookmarked == other.isBookmarked
    }
}