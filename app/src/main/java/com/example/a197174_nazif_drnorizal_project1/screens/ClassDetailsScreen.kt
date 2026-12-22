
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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a197174_nazif_drnorizal_project1.viewmodel.EduSparkViewModel

private val DetailsNavy = Color(0xFF193B64)
private val DetailsTeal = Color(0xFF287C80)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClassDetailsScreen(
    viewModel: EduSparkViewModel,
    onBack: () -> Unit,
    onEnrollClick: () -> Unit
) {
    val selectedClass by viewModel.selectedClass
    val isEnrolled = selectedClass?.let {
        viewModel.isEnrolled(it)
    } ?: false

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Class Details",
                        fontWeight = FontWeight.Bold,
                        color = DetailsNavy
                    )
                },
                navigationIcon = {
                    Button(
                        onClick = onBack,
                        colors = ButtonDefaults.textButtonColors(
                            contentColor = DetailsNavy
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

            if (selectedClass != null) {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = DetailsNavy
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp)
                    ) {
                        Text(
                            text = selectedClass!!.category.uppercase(),
                            color = Color(0xFFB9D9F5),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = selectedClass!!.className,
                            color = Color.White,
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "Expand your knowledge with EduSpark.",
                            color = Color.White,
                            fontSize = 14.sp
                        )
                    }
                }

                Text(
                    text = "Class Information",
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold,
                    color = DetailsNavy
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Text(
                            text = "Teacher",
                            color = Color.Gray,
                            fontSize = 13.sp
                        )

                        Text(
                            text = selectedClass!!.teacherName,
                            color = DetailsNavy,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(18.dp))

                        Text(
                            text = "Duration",
                            color = Color.Gray,
                            fontSize = 13.sp
                        )

                        Text(
                            text = selectedClass!!.duration,
                            color = DetailsNavy,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(18.dp))

                        Text(
                            text = "Description",
                            color = Color.Gray,
                            fontSize = 13.sp
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = selectedClass!!.description,
                            color = Color.DarkGray,
                            fontSize = 15.sp,
                            lineHeight = 23.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                if (isEnrolled) {
                    Text(
                        text = "You are already enrolled in this class.",
                        color = DetailsTeal,
                        fontWeight = FontWeight.Bold
                    )
                } else {
                    Button(
                        onClick = onEnrollClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(55.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DetailsTeal
                        )
                    ) {
                        Text(
                            text = "Enrol Now",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

            } else {
                Text(
                    text = "No class selected.",
                    fontSize = 18.sp,
                    color = DetailsNavy
                )

                Button(onClick = onBack) {
                    Text("Return to Home")
                }
            }
        }
    }
}
