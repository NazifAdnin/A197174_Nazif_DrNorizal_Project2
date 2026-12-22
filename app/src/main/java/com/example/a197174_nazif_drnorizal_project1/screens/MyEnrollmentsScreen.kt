
package com.example.a197174_nazif_drnorizal_project1.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a197174_nazif_drnorizal_project1.viewmodel.EduSparkViewModel

private val MyEnrollNavy = Color(0xFF193B64)
private val MyEnrollTeal = Color(0xFF287C80)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyEnrollmentsScreen(
    viewModel: EduSparkViewModel,
    onBack: () -> Unit
) {
    val enrolledClasses = viewModel.enrolledClasses

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "My Enrollments",
                        fontWeight = FontWeight.Bold,
                        color = MyEnrollNavy
                    )
                },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("← Back", color = MyEnrollNavy)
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
                text = "My Learning Journey",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MyEnrollNavy
            )

            Text(
                text = "View and manage your enrolled classes.",
                fontSize = 14.sp,
                color = Color.Gray
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MyEnrollNavy
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        text = "Total Enrolled Classes",
                        color = Color.White,
                        fontSize = 15.sp
                    )

                    Text(
                        text = "${enrolledClasses.size}",
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            if (enrolledClasses.isEmpty()) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "No Enrollments Yet",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = MyEnrollNavy
                        )

                        Text(
                            text = "Start by enrolling in an available class.",
                            fontSize = 14.sp,
                            color = Color.Gray
                        )

                        Button(
                            onClick = onBack,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MyEnrollTeal
                            )
                        ) {
                            Text("Browse Classes")
                        }
                    }
                }

            } else {

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = enrolledClasses,
                        key = { it.id }
                    ) { classData ->

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            ),
                            elevation = CardDefaults.cardElevation(
                                defaultElevation = 3.dp
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {

                                Text(
                                    text = "ENROLLED",
                                    color = MyEnrollTeal,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = classData.className,
                                    fontSize = 19.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MyEnrollNavy
                                )

                                Text(
                                    text = "Teacher: ${classData.teacherName}",
                                    color = Color.DarkGray,
                                    fontSize = 14.sp
                                )

                                Text(
                                    text = "Duration: ${classData.duration}",
                                    color = Color.DarkGray,
                                    fontSize = 14.sp
                                )

                                Text(
                                    text = "Category: ${classData.category}",
                                    color = Color.DarkGray,
                                    fontSize = 14.sp
                                )

                                HorizontalDivider()

                                TextButton(
                                    onClick = {
                                        viewModel.removeEnrollment(classData)
                                    },
                                    modifier = Modifier.align(
                                        Alignment.End
                                    )
                                ) {
                                    Text(
                                        text = "Remove Enrollment",
                                        color = Color.Red
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
