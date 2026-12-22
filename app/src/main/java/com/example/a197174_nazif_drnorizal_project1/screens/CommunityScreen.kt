package com.example.a197174_nazif_drnorizal_project1.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.a197174_nazif_drnorizal_project1.viewmodel.CommunityViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommunityScreen(
    viewModel: CommunityViewModel,
    studentName: String,
    onBack: () -> Unit
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    val resources = viewModel.resources
    val isLoading = viewModel.isLoading.value
    val isSubmitting = viewModel.isSubmitting.value
    val isAuthenticated = viewModel.isAuthenticated.value
    val errorMessage = viewModel.errorMessage.value
    val successMessage = viewModel.successMessage.value
    val currentUserId = viewModel.currentUserId.value

    LaunchedEffect(successMessage) {
        if (successMessage == "Resource shared successfully!") {
            title = ""
            description = ""
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Community Learning")
                },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Back")
                    }
                }
            )
        }
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            item {
                Text(
                    text = "Share and Learn Together",
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Discover learning resources shared by other students.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement =
                            Arrangement.spacedBy(12.dp)
                    ) {

                        Text(
                            text = "Share a Resource",
                            style = MaterialTheme.typography.titleLarge
                        )

                        OutlinedTextField(
                            value = title,
                            onValueChange = {
                                title = it
                                viewModel.clearMessages()
                            },
                            label = {
                                Text("Resource Title")
                            },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = description,
                            onValueChange = {
                                description = it
                                viewModel.clearMessages()
                            },
                            label = {
                                Text("Description or Resource Link")
                            },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 3
                        )

                        Button(
                            onClick = {
                                viewModel.shareResource(
                                    title,
                                    description,
                                    studentName
                                )
                            },
                            enabled = isAuthenticated && !isSubmitting,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                if (isSubmitting)
                                    "Sharing..."
                                else
                                    "Share Resource"
                            )
                        }

                        if (errorMessage.isNotEmpty()) {
                            Text(
                                text = errorMessage,
                                color = MaterialTheme.colorScheme.error
                            )
                        }

                        if (successMessage.isNotEmpty()) {
                            Text(
                                text = successMessage,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        if (!isAuthenticated && !isLoading) {
                            OutlinedButton(
                                onClick = {
                                    viewModel.authenticateUser()
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Retry Connection")
                            }
                        }
                    }
                }
            }

            item {
                Text(
                    text = "Community Resources",
                    style = MaterialTheme.typography.titleLarge
                )
            }

            if (isLoading) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
            } else if (resources.isEmpty()) {
                item {
                    Text(
                        text = "No resources available yet.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            items(
                items = resources,
                key = { it.id }
            ) { resource ->

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement =
                            Arrangement.spacedBy(8.dp)
                    ) {

                        Text(
                            text = resource.title,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            text = resource.description,
                            style = MaterialTheme.typography.bodyMedium
                        )

                        HorizontalDivider()

                        Text(
                            text = "Shared by: ${resource.authorName}",
                            style = MaterialTheme.typography.bodySmall
                        )

                        if (resource.userId == currentUserId) {
                            OutlinedButton(
                                onClick = {
                                    viewModel.deleteResource(resource)
                                },
                                modifier = Modifier.align(Alignment.End)
                            ) {
                                Text(
                                    text = "Delete",
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}