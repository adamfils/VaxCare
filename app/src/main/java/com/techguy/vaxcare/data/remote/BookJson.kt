package com.techguy.vaxcare.data.remote

data class BookJson(
    val id: Int,
    val title: String,
    val author: String,
    val status: StatusJson,
    val fee: Double,
    val lastEdited: String,
)

data class StatusJson(
    val id: Int,
    val displayText: String,
    val timeCheckedIn: String? = null,
    val timeCheckedOut: String? = null,
    val dueDate: String? = null,
)
