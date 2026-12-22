
package com.example.a197174_nazif_drnorizal_project1.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a197174_nazif_drnorizal_project1.viewmodel.EduSparkViewModel

private val EnrollNavy = Color(0xFF193B64)
private val EnrollTeal = Color(0xFF287C80)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EnrollmentScreen(
    viewModel: EduSparkViewModel,
    onBack: () -> Unit,
    onComplete: () -> Unit
) {
    val selectedClass by viewModel.selectedClass

    var studentName by remember {
        mutableStateOf(viewModel.studentName.value)
    }

    var matricNumber by remember {
        mutableStateOf(viewModel.matricNumber.value)
    }

    var errorMessage by remember {
        mutableStateOf("")
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Class Enrollment",
                        fontWeight = FontWeight.Bold,
                        color = EnrollNavy
                    )
                },
                navigationIcon = {
                    Button(
                        onClick = onBack,
                        colors = ButtonDefaults.textButtonColors(
                            contentColor = EnrollNavy
                        )
                    ) {
                        Text("← Back")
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = "Complete Your Enrollment",
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                color = EnrollNavy
            )

            Text(
                text = "Please provide your student information to register for the selected class.",
                fontSize = 14.sp,
                color = Color.Gray
            )

            if (selectedClass != null) {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFEAF2FA)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp)
                    ) {
                        Text(
                            text = "SELECTED CLASS",
                            color = EnrollTeal,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = selectedClass!!.className,
                            color = EnrollNavy,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Teacher: ${selectedClass!!.teacherName}",
                            color = Color.DarkGray,
                            fontSize = 14.sp
                        )

                        Text(
                            text = "Duration: ${selectedClass!!.duration}",
                            color = Color.DarkGray,
                            fontSize = 14.sp
                        )
                    }
                }

                Text(
                    text = "Student Information",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = EnrollNavy
                )

                OutlinedTextField(
                    value = studentName,
                    onValueChange = {
                        studentName = it
                    },
                    label = {
                        Text("Student Name")
                    },
                    placeholder = {
                        Text("Enter your full name")
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                OutlinedTextField(
                    value = matricNumber,
                    onValueChange = {
                        matricNumber = it
                    },
                    label = {
                        Text("Matric Number")
                    },
                    placeholder = {
                        Text("Enter your matric number")
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                if (errorMessage.isNotEmpty()) {
                    Text(
                        text = errorMessage,
                        color = Color.Red,
                        fontSize = 13.sp
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                Button(
                    onClick = {
                        if (studentName.isBlank() || matricNumber.isBlank()) {
                            errorMessage = "Please complete all student information."
                        } else if (viewModel.isEnrolled(selectedClass!!)) {
                            errorMessage = "You are already enrolled in this class."
                        } else {
                            viewModel.updateStudentProfile(
                                studentName.trim(),
                                matricNumber.trim()
                            )

                            viewModel.enrollClass(selectedClass!!)

                            errorMessage = ""
                            onComplete()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(55.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = EnrollTeal
                    )
                ) {
                    Text(
                        text = "Confirm Enrollment",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

            } else {
                Text(
                    text = "No class has been selected.",
                    color = Color.Red,
                    fontSize = 15.sp
                )

                Button(onClick = onBack) {
                    Text("Return to Class Details")
                }
            }
        }
    }
}
