package com.example.raithavarta

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "farming_tips")
data class FarmingTip(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val description: String,
    val details: String,
    val titleKn: String,       // Kannada Title
    val descriptionKn: String, // Kannada Short Desc
    val detailsKn: String,     // Kannada Long Details
    val category: String,
    val imageRes: Int,
    var isFavorite: Boolean = false
)