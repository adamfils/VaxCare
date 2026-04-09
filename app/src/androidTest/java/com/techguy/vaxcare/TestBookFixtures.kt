package com.techguy.vaxcare

import com.techguy.vaxcare.data.remote.BookJson
import com.techguy.vaxcare.data.remote.StatusJson

object TestBookFixtures {

    val books: List<BookJson> = listOf(
        BookJson(
            id = 1,
            title = "The C Programming Language",
            author = "Brian W Kernighan & Dennis M. Ritchie",
            status = StatusJson(
                id = 1,
                displayText = "OnShelf",
                timeCheckedIn = "1978-02-22T20:30",
            ),
            fee = 2.0,
            lastEdited = "1978-02-22T20:30:00.00Z",
        ),
        BookJson(
            id = 2,
            title = "Design Patterns",
            author = "GoF",
            status = StatusJson(
                id = 1,
                displayText = "OnShelf",
                timeCheckedIn = "2019-03-03T07:11",
            ),
            fee = 5.5,
            lastEdited = "2019-03-03T07:11:00.00Z",
        ),
        BookJson(
            id = 7,
            title = "Hello World!",
            author = "TheNewBoston",
            status = StatusJson(
                id = 1,
                displayText = "OnShelf",
                timeCheckedIn = "2020-04-15T02:34",
            ),
            fee = 12.0,
            lastEdited = "2020-04-15T02:34:00.00Z",
        ),
    )
}
