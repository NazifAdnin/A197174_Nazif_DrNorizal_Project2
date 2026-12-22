
package com.example.a197174_nazif_drnorizal_project1.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a197174_nazif_drnorizal_project1.viewmodel.EduSparkViewModel

private val ProfileNavy = Color(0xFF193B64)
private val ProfileTeal = Color(0xFF287C80)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    viewModel: EduSparkViewModel,
    onBack: () -> Unit
) {
    var studentName by remember {
        mutableStateOf(viewModel.studentName.value)
    }

    var matricNumber by remember {
        mutableStateOf(viewModel.matricNumber.value)
    }

    var message by remember {
        mutableStateOf("")
    }

    var isError by remember {
        mutableStateOf(false)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "My Profile",
                        fontWeight = FontWeight.Bold,
                        color = ProfileNavy
                    )
                },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("← Back", color = ProfileNavy)
                    }
                }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF7F9FC))
                .padding(paddingValues)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(ProfileNavy, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = studentName.take(1).uppercase(),
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Text(
                text = viewModel.studentName.value,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = ProfileNavy
            )

            Text(
                text = "EduSpark Student",
                fontSize = 14.sp,
                color = Color.Gray
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFEAF2FA)
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "${viewModel.enrolledClasses.size}",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        color = ProfileTeal
                    )

                    Text(
                        text = "Enrolled Classes",
                        color = ProfileNavy,
                        fontSize = 15.sp
                    )
                }
            }

            Text(
                text = "Personal Information",
                modifier = Modifier.fillMaxWidth(),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = ProfileNavy
            )

            OutlinedTextField(
                value = studentName,
                onValueChange = {
                    studentName = it
                    message = ""
                },
                label = {
                    Text("Student Name")
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = matricNumber,
                onValueChange = {
                    matricNumber = it
                    message = ""
                },
                label = {
                    Text("Matric Number")
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            if (message.isNotEmpty()) {
                Text(
                    text = message,
                    color = if (isError) Color.Red else ProfileTeal,
                    fontSize = 14.sp
                )
            }

            Button(
                onClick = {
                    if (studentName.isBlank() || matricNumber.isBlank()) {
                        message = "Please complete all fields."
                        isError = true
                    } else {
                        viewModel.updateStudentProfile(
                            studentName.trim(),
                            matricNumber.trim()
                        )

                        message = "Profile updated successfully!"
                        isError = false
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ProfileTeal
                )
            ) {
                Text(
                    text = "Save Profile",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
