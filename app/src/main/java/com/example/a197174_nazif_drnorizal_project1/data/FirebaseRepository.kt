package com.example.a197174_nazif_drnorizal_project1.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.ListenerRegistration

class FirebaseRepository {

    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()

    private val collection =
        firestore.collection("community_resources")

    // Get current user ID
    fun getCurrentUserId(): String {
        return auth.currentUser?.uid ?: ""
    }

    // Anonymous authentication
    fun signInAnonymously(
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        if (auth.currentUser != null) {
            onSuccess()
            return
        }

        auth.signInAnonymously()
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener {
                onFailure(it.message ?: "Authentication failed")
            }
    }

    // Retrieve community resources
    fun listenToResources(
        onSuccess: (List<CommunityResource>) -> Unit,
        onFailure: (String) -> Unit
    ): ListenerRegistration {
        return collection
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->

                if (error != null) {
                    onFailure(error.message ?: "Failed to load resources")
                    return@addSnapshotListener
                }

                val resources = snapshot?.documents
                    ?.mapNotNull { document ->
                        document.toObject(
                            CommunityResource::class.java
                        )?.copy(id = document.id)
                    } ?: emptyList()

                onSuccess(resources)
            }
    }

    // Share a learning resource
    fun addResource(
        title: String,
        description: String,
        authorName: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        val userId = getCurrentUserId()

        if (userId.isEmpty()) {
            onFailure("User is not authenticated")
            return
        }

        val document = collection.document()

        val resource = CommunityResource(
            id = document.id,
            title = title,
            description = description,
            authorName = authorName,
            userId = userId,
            timestamp = System.currentTimeMillis()
        )

        document.set(resource)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener {
                onFailure(it.message ?: "Failed to share resource")
            }
    }

    // Delete a learning resource
    fun deleteResource(
        resourceId: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        collection.document(resourceId)
            .delete()
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener {
                onFailure(it.message ?: "Failed to delete resource")
            }
    }
}