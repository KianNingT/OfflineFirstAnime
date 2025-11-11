package com.play.offlinefirstanime.model

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class AnimeContents(
    @SerializedName("title", alternate = ["Title"])
    val oriTitle: String?,
    @SerializedName("title_english")
    val englishTitle: String?,
    @SerializedName("mal_id")
    val animeId: Int,
    //use internally only with RoomDB's data
    val isBookmarked: Boolean = false


): Parcelable {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false
        other as AnimeContents
        return animeId == other.animeId &&
                isBookmarked == other.isBookmarked
    }

}