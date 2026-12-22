package com.example.a197174_nazif_drnorizal_project1.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

class BookRepository {

    // Search books by title
    suspend fun searchBooks(query: String): List<BookData> {
        val encodedQuery = URLEncoder.encode(query, "UTF-8")

        val url =
            "https://openlibrary.org/search.json?title=$encodedQuery&limit=20"

        return fetchBooks(url)
    }

    // Search books by ISBN
    suspend fun searchByISBN(isbn: String): List<BookData> {
        val cleanISBN = isbn.replace("-", "").trim()
        val encodedISBN = URLEncoder.encode(cleanISBN, "UTF-8")

        val url =
            "https://openlibrary.org/search.json?isbn=$encodedISBN&limit=10"

        return fetchBooks(url)
    }

    // Retrieve and process API data
    private suspend fun fetchBooks(
        apiUrl: String
    ): List<BookData> = withContext(Dispatchers.IO) {

        val connection =
            URL(apiUrl).openConnection() as HttpURLConnection

        try {
            connection.requestMethod = "GET"
            connection.connectTimeout = 15000
            connection.readTimeout = 15000

            if (connection.responseCode != HttpURLConnection.HTTP_OK) {
                throw Exception(
                    "API request failed: ${connection.responseCode}"
                )
            }

            val response = connection.inputStream
                .bufferedReader()
                .use { it.readText() }

            val jsonObject = JSONObject(response)
            val documents = jsonObject.getJSONArray("docs")

            val books = mutableListOf<BookData>()

            for (i in 0 until documents.length()) {

                val book = documents.getJSONObject(i)

                val title = book.optString(
                    "title",
                    "Unknown Title"
                )

                val author = book.optJSONArray("author_name")
                    ?.optString(0, "Unknown Author")
                    ?: "Unknown Author"

                val publishYear = book.optString(
                    "first_publish_year",
                    "Unknown"
                )

                val isbn = book.optJSONArray("isbn")
                    ?.optString(0, "")
                    ?: ""

                val coverId = book.optInt("cover_i", 0)

                val coverUrl = if (coverId > 0) {
                    "https://covers.openlibrary.org/b/id/$coverId-M.jpg"
                } else {
                    ""
                }

                books.add(
                    BookData(
                        title = title,
                        author = author,
                        publishYear = publishYear,
                        isbn = isbn,
                        coverUrl = coverUrl
                    )
                )
            }

            books

        } finally {
            connection.disconnect()
        }
    }
}