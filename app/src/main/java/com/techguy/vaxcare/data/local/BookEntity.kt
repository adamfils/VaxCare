package com.techguy.vaxcare.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "books")
data class BookEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val author: String,
    val fee: Double,
    val lastEdited: String,
    val statusId: Int,
    val statusDisplayText: String,
    val timeCheckedIn: String?,
    val timeCheckedOut: String?,
    val dueDate: String?,
)
