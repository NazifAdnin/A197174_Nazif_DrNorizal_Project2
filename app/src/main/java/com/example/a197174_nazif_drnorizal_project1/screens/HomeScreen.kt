package com.example.a197174_nazif_drnorizal_project1.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a197174_nazif_drnorizal_project1.data.ClassData
import com.example.a197174_nazif_drnorizal_project1.viewmodel.EduSparkViewModel

private val NavyBlue = Color(0xFF193B64)
private val LightBlue = Color(0xFFEAF2FA)
private val Teal = Color(0xFF287C80)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: EduSparkViewModel,
    onClassClick: (ClassData) -> Unit,
    onProfileClick: () -> Unit,
    onEnrollmentsClick: () -> Unit,
    onCommunityClick: () -> Unit,
    onResourcesClick: () -> Unit
) {
    val studentName by viewModel.studentName

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "EduSpark",
                        fontWeight = FontWeight.Bold,
                        color = NavyBlue
                    )
                }
            )
        }
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF7F9FC))
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = NavyBlue
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(22.dp)
                    ) {
                        Text(
                            text = "WELCOME TO EDUSPARK",
                            color = Color(0xFFB9D9F5),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "Hello, $studentName!",
                            color = Color.White,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Discover new learning opportunities and grow your knowledge.",
                            color = Color.White,
                            fontSize = 14.sp,
                            lineHeight = 21.sp
                        )
                    }
                }
            }

            item {
                Text(
                    text = "Quick Access",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = NavyBlue
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = onProfileClick,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Teal
                        )
                    ) {
                        Text("My Profile")
                    }

                    Button(
                        onClick = onEnrollmentsClick,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = NavyBlue
                        )
                    ) {
                        Text("My Classes")
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = onCommunityClick,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Teal
                    )
                ) {
                    Text("Community Learning")
                }

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = onResourcesClick,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NavyBlue
                    )
                ) {
                    Text("Learning Resources")
                }
            }

            item {
                Text(
                    text = "Available Classes",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = NavyBlue
                )

                Text(
                    text = "Explore classes available for enrolment.",
                    fontSize = 13.sp,
                    color = Color.Gray
                )
            }

            items(viewModel.availableClasses) { classData ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onClassClick(classData)
                        },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 3.dp
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp)
                    ) {
                        Text(
                            text = classData.category,
                            color = Teal,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = classData.className,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = NavyBlue
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Teacher: ${classData.teacherName}",
                            fontSize = 14.sp,
                            color = Color.DarkGray
                        )

                        Text(
                            text = "Duration: ${classData.duration}",
                            fontSize = 14.sp,
                            color = Color.Gray
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "View Class Details →",
                            color = Teal,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "EduSpark - Learn, Explore and Grow.",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }
        }
    }
}