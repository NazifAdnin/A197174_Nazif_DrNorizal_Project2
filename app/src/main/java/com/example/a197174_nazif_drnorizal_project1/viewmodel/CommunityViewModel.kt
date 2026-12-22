package com.example.a197174_nazif_drnorizal_project1.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.a197174_nazif_drnorizal_project1.data.CommunityResource
import com.example.a197174_nazif_drnorizal_project1.data.FirebaseRepository
import com.google.firebase.firestore.ListenerRegistration

class CommunityViewModel : ViewModel() {

    private val repository = FirebaseRepository()

    private var listener: ListenerRegistration? = null

    val resources = mutableStateListOf<CommunityResource>()

    val isLoading = mutableStateOf(true)
    val isAuthenticated = mutableStateOf(false)
    val isSubmitting = mutableStateOf(false)
    val errorMessage = mutableStateOf("")
    val successMessage = mutableStateOf("")
    val currentUserId = mutableStateOf("")

    init {
        authenticateUser()
    }

    // Authenticate user anonymously
    fun authenticateUser() {
        isLoading.value = true
        errorMessage.value = ""

        repository.signInAnonymously(
            onSuccess = {
                isAuthenticated.value = true
                currentUserId.value = repository.getCurrentUserId()
                loadResources()
            },
            onFailure = { error ->
                isAuthenticated.value = false
                errorMessage.value = error
                isLoading.value = false
            }
        )
    }

    // Load community resources
    private fun loadResources() {
        listener?.remove()

        listener = repository.listenToResources(
            onSuccess = { data ->
                resources.clear()
                resources.addAll(data)
                isLoading.value = false
            },
            onFailure = { error ->
                errorMessage.value = error
                isLoading.value = false
            }
        )
    }

    // Share a learning resource
    fun shareResource(
        title: String,
        description: String,
        authorName: String
    ) {
        if (isSubmitting.value) return

        errorMessage.value = ""
        successMessage.value = ""

        if (title.isBlank() || description.isBlank()) {
            errorMessage.value = "Please complete all fields."
            return
        }

        if (!isAuthenticated.value) {
            errorMessage.value = "User is not authenticated."
            return
        }

        isSubmitting.value = true

        repository.addResource(
            title = title.trim(),
            description = description.trim(),
            authorName = authorName.trim().ifBlank { "Student" },
            onSuccess = {
                isSubmitting.value = false
                successMessage.value = "Resource shared successfully!"
            },
            onFailure = { error ->
                isSubmitting.value = false
                errorMessage.value = error
            }
        )
    }

    // Delete own resource
    fun deleteResource(resource: CommunityResource) {
        errorMessage.value = ""
        successMessage.value = ""

        if (resource.userId != currentUserId.value) {
            errorMessage.value = "You can only delete your own resources."
            return
        }

        repository.deleteResource(
            resourceId = resource.id,
            onSuccess = {
                successMessage.value = "Resource deleted successfully!"
            },
            onFailure = { error ->
                errorMessage.value = error
            }
        )
    }

    // Clear feedback messages
    fun clearMessages() {
        errorMessage.value = ""
        successMessage.value = ""
    }

    // Stop Firestore listener
    override fun onCleared() {
        listener?.remove()
        super.onCleared()
    }
}