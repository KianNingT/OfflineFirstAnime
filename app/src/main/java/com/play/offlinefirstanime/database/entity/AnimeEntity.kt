package com.play.offlinefirstanime.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "anime_table")
data class AnimeEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val animeId: Int = 0,
    val animeName: String?,
    val bookmarked: Boolean,
    val lastClickTimeStamp: Long = 0
)