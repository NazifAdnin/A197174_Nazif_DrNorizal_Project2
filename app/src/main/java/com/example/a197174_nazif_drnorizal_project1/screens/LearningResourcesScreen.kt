package com.example.a197174_nazif_drnorizal_project1.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanOptions
import com.example.a197174_nazif_drnorizal_project1.PortraitCaptureActivity
import com.example.a197174_nazif_drnorizal_project1.viewmodel.BookViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LearningResourcesScreen(
    viewModel: BookViewModel,
    onBack: () -> Unit
) {

    val searchQuery = viewModel.searchQuery.value
    val books = viewModel.books
    val isLoading = viewModel.isLoading.value
    val errorMessage = viewModel.errorMessage.value
    val hasSearched = viewModel.hasSearched.value

    // Receive barcode scanning result
    val barcodeLauncher = rememberLauncherForActivityResult(
        contract = ScanContract()
    ) { result ->

        val scannedISBN = result.contents

        if (!scannedISBN.isNullOrBlank()) {

            if (
                scannedISBN.length == 13 &&
                scannedISBN.all { it.isDigit() } &&
                (scannedISBN.startsWith("978") ||
                        scannedISBN.startsWith("979"))
            ) {
                viewModel.searchByISBN(scannedISBN)
            } else {
                viewModel.errorMessage.value =
                    "Invalid book ISBN barcode."
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Learning Resources")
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
                    text = "Discover Educational Books",
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Search for books or scan an ISBN barcode using your camera.",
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

                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = {
                                viewModel.searchQuery.value = it
                                viewModel.errorMessage.value = ""
                            },
                            label = {
                                Text("Book Title or ISBN")
                            },
                            placeholder = {
                                Text("Example: Java Programming")
                            },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )

                        Button(
                            onClick = {

                                val query = searchQuery.trim()

                                val cleanISBN =
                                    query.replace("-", "")
                                        .replace(" ", "")

                                if (
                                    cleanISBN.length == 13 &&
                                    cleanISBN.all { it.isDigit() }
                                ) {
                                    viewModel.searchByISBN(cleanISBN)
                                } else {
                                    viewModel.searchBooks()
                                }
                            },
                            enabled = !isLoading,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Search Books")
                        }

                        // Open portrait camera barcode scanner
                        Button(
                            onClick = {

                                val options = ScanOptions()

                                options.setCaptureActivity(
                                    PortraitCaptureActivity::class.java
                                )

                                options.setDesiredBarcodeFormats(
                                    ScanOptions.EAN_13
                                )

                                options.setPrompt(
                                    "Scan the ISBN barcode on the book"
                                )

                                options.setBeepEnabled(true)

                                options.setOrientationLocked(true)

                                barcodeLauncher.launch(options)
                            },
                            enabled = !isLoading,
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor =
                                    MaterialTheme.colorScheme.secondary
                            )
                        ) {
                            Text("Scan ISBN Barcode")
                        }

                        OutlinedButton(
                            onClick = {
                                viewModel.clearSearch()
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Clear Search")
                        }
                    }
                }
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
            }

            if (errorMessage.isNotEmpty()) {
                item {
                    Text(
                        text = errorMessage,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            if (
                hasSearched &&
                !isLoading &&
                errorMessage.isEmpty()
            ) {
                item {
                    Text(
                        text = "Search Results (${books.size})",
                        style = MaterialTheme.typography.titleLarge
                    )
                }

                if (books.isEmpty()) {
                    item {
                        Text("No books found. Try another title or ISBN.")
                    }
                }
            }

            items(books) { book ->

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement =
                            Arrangement.spacedBy(8.dp)
                    ) {

                        Text(
                            text = book.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        HorizontalDivider()

                        Text(
                            text = "Author: ${book.author}"
                        )

                        Text(
                            text = "First Published: ${book.publishYear}"
                        )

                        Text(
                            text = "ISBN: ${book.isbn.ifBlank { "Not available" }}"
                        )
                    }
                }
            }

            item {
                Text(
                    text = "Book information provided by Open Library.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}