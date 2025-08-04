package com.play.offlinefirstanime.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.play.offlinefirstanime.database.entity.AnimeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AnimeDao {

    @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
    suspend fun insert(anime: AnimeEntity)

    @Update
    suspend fun update(anime: AnimeEntity)

    @Delete
    suspend fun delete(anime: AnimeEntity)

    @Query("DELETE FROM anime_table where animeId = :animeId")
    suspend fun deleteById(animeId: Int)

    @Query("SELECT * FROM anime_table")
    fun getAllAnime(): Flow<List<AnimeEntity>>

    //retrieve a list of animes where isBookmarked = true
    @Query("SELECT * FROM anime_table WHERE bookmarked = 1")
    fun getBookmarkedAnime(): Flow<List<AnimeEntity>>

}