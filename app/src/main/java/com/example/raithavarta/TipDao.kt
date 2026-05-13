package com.example.raithavarta

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface TipDao {
    @Query("SELECT * FROM farming_tips")
    suspend fun getAllTipsOnce(): List<FarmingTip> // Ensure 'suspend' is here
    @Query("SELECT * FROM farming_tips")
    fun getAllTips(): LiveData<List<FarmingTip>>

    @Query("SELECT * FROM farming_tips WHERE isFavorite = 1")
    fun getFavoriteTips(): LiveData<List<FarmingTip>>

    @Update
    suspend fun updateTip(tip: FarmingTip)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(tips: List<FarmingTip>)
    @Query("SELECT * FROM farming_tips WHERE category = :categoryName")
    fun getTipsByCategory(categoryName: String): LiveData<List<FarmingTip>>
    @Query("SELECT * FROM farming_tips WHERE title LIKE '%' || :searchQuery || '%'")
    fun searchTips(searchQuery: String): LiveData<List<FarmingTip>>
}