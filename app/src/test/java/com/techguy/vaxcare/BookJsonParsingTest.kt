package com.techguy.vaxcare

import com.squareup.moshi.Moshi
import com.squareup.moshi.Types
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import com.techguy.vaxcare.data.remote.BookJson
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class BookJsonParsingTest {

    private val moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()

    @Test
    fun parsesSingleBookFromJson() {
        val json = """
            {
              "id": 1,
              "title": "The C Programming Language",
              "author": "Brian W Kernighan & Dennis M. Ritchie",
              "status": {"id":1,"displayText":"OnShelf","timeCheckedIn":"1978-02-22T20:30"},
              "fee": 2,
              "lastEdited": "1978-02-22T20:30:00.00Z"
            }
        """.trimIndent()

        val adapter = moshi.adapter(BookJson::class.java)
        val book = adapter.fromJson(json)!!

        assertEquals(1, book.id)
        assertEquals("The C Programming Language", book.title)
        assertEquals("Brian W Kernighan & Dennis M. Ritchie", book.author)
        assertEquals(2.0, book.fee, 0.001)
        assertEquals("OnShelf", book.status.displayText)
        assertEquals("1978-02-22T20:30", book.status.timeCheckedIn)
        assertNull(book.status.timeCheckedOut)
        assertNull(book.status.dueDate)
    }

    @Test
    fun parsesCheckedOutBookWithOptionalFields() {
        val json = """
            {
              "id": 4,
              "title": "Hogwarts: A History",
              "author": "Nicolas Flammel",
              "status": {
                "id": 0,
                "displayText": "CheckedOut",
                "timeCheckedOut": "2024-08-15T03:12",
                "dueDate": "2024-10-15T00:00"
              },
              "fee": 3,
              "lastEdited": "1995-10-15T00:00:00.00Z"
            }
        """.trimIndent()

        val adapter = moshi.adapter(BookJson::class.java)
        val book = adapter.fromJson(json)!!

        assertEquals(4, book.id)
        assertEquals("CheckedOut", book.status.displayText)
        assertNull(book.status.timeCheckedIn)
        assertEquals("2024-08-15T03:12", book.status.timeCheckedOut)
        assertEquals("2024-10-15T00:00", book.status.dueDate)
    }

    @Test
    fun parsesBookArray() {
        val json = """
            [
              {
                "id": 2,
                "title": "Design Patterns",
                "author": "GoF",
                "status": {"id":1,"displayText":"OnShelf","timeCheckedIn":"2019-03-03T07:11"},
                "fee": 5.5,
                "lastEdited": "2019-03-03T07:11:00.00Z"
              }
            ]
        """.trimIndent()

        val type = Types.newParameterizedType(List::class.java, BookJson::class.java)
        val adapter = moshi.adapter<List<BookJson>>(type)
        val books = adapter.fromJson(json)!!

        assertEquals(1, books.size)
        assertEquals("Design Patterns", books[0].title)
        assertEquals(5.5, books[0].fee, 0.001)
    }
}
