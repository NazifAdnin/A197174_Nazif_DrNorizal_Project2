package com.example.a197174_nazif_drnorizal_project1.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a197174_nazif_drnorizal_project1.data.BookData
import com.example.a197174_nazif_drnorizal_project1.data.BookRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class BookViewModel : ViewModel() {

    private val repository = BookRepository()

    private var searchJob: Job? = null

    val books = mutableStateListOf<BookData>()

    val searchQuery = mutableStateOf("")
    val isLoading = mutableStateOf(false)
    val errorMessage = mutableStateOf("")
    val hasSearched = mutableStateOf(false)

    // Search books by title
    fun searchBooks() {

        val query = searchQuery.value.trim()

        if (query.isEmpty()) {
            errorMessage.value = "Please enter a book title."
            return
        }

        performSearch {
            repository.searchBooks(query)
        }
    }

    // Search books by scanned ISBN
    fun searchByISBN(isbn: String) {

        searchQuery.value = isbn

        performSearch {
            repository.searchByISBN(isbn)
        }
    }

    // Execute API request
    private fun performSearch(
        request: suspend () -> List<BookData>
    ) {

        searchJob?.cancel()

        searchJob = viewModelScope.launch {

            isLoading.value = true
            errorMessage.value = ""
            hasSearched.value = true
            books.clear()

            try {

                val results = request()

                books.addAll(results)

            } catch (e: CancellationException) {

                throw e

            } catch (e: Exception) {

                errorMessage.value =
                    e.message ?: "Failed to retrieve books."

            } finally {

                isLoading.value = false
            }
        }
    }

    // Clear search results
    fun clearSearch() {

        searchJob?.cancel()

        searchQuery.value = ""
        books.clear()
        errorMessage.value = ""
        hasSearched.value = false
        isLoading.value = false
    }
}