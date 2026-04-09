package com.techguy.vaxcare.data

import com.techguy.vaxcare.data.local.BookEntity
import com.techguy.vaxcare.data.remote.BookJson

fun BookJson.toEntity(): BookEntity = BookEntity(
    id = id,
    title = title,
    author = author,
    fee = fee,
    lastEdited = lastEdited,
    statusId = status.id,
    statusDisplayText = status.displayText,
    timeCheckedIn = status.timeCheckedIn,
    timeCheckedOut = status.timeCheckedOut,
    dueDate = status.dueDate,
)
