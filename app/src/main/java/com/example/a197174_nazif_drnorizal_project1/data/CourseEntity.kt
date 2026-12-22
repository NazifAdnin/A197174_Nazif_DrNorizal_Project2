package com.example.a197174_nazif_drnorizal_project1.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "enrolled_courses")
data class CourseEntity(
    @PrimaryKey val id: Int,
    val className: String,
    val teacherName: String,
    val description: String,
    val duration: String,
    val category: String
)