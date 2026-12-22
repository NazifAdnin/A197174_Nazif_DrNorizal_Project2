package com.example.a197174_nazif_drnorizal_project1.viewmodel

import android.app.Application
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.a197174_nazif_drnorizal_project1.data.AppDatabase
import com.example.a197174_nazif_drnorizal_project1.data.ClassData
import com.example.a197174_nazif_drnorizal_project1.data.CourseEntity
import com.example.a197174_nazif_drnorizal_project1.data.CourseRepository
import com.example.a197174_nazif_drnorizal_project1.data.sampleClasses
import kotlinx.coroutines.launch

class EduSparkViewModel(application: Application) :
    AndroidViewModel(application) {

    // Room Database and Repository
    private val database = AppDatabase.getDatabase(application)
    private val repository = CourseRepository(database.courseDao())

    // Available classes
    val availableClasses = sampleClasses

    // Selected class
    val selectedClass = mutableStateOf<ClassData?>(null)

    // Student information
    val studentName = mutableStateOf("Student Name")
    val matricNumber = mutableStateOf("A197174")

    // Enrolled classes
    val enrolledClasses = mutableStateListOf<ClassData>()

    // Retrieve enrolled classes from Room
    init {
        viewModelScope.launch {
            repository.allCourses.collect { courses ->
                enrolledClasses.clear()

                enrolledClasses.addAll(
                    courses.map { course ->
                        ClassData(
                            id = course.id,
                            className = course.className,
                            teacherName = course.teacherName,
                            description = course.description,
                            duration = course.duration,
                            category = course.category
                        )
                    }
                )
            }
        }
    }

    // Select a class
    fun selectClass(classData: ClassData) {
        selectedClass.value = classData
    }

    // Add a class to enrolments
    fun enrollClass(classData: ClassData) {
        viewModelScope.launch {
            repository.insertCourse(toEntity(classData))
        }
    }

    // Remove a class from enrolments
    fun removeEnrollment(classData: ClassData) {
        viewModelScope.launch {
            repository.deleteCourse(toEntity(classData))
        }
    }

    // Update student information
    fun updateStudentProfile(
        name: String,
        matric: String
    ) {
        studentName.value = name
        matricNumber.value = matric
    }

    // Check whether a class is already enrolled
    fun isEnrolled(classData: ClassData): Boolean {
        return enrolledClasses.any {
            it.id == classData.id
        }
    }

    // Convert ClassData to CourseEntity
    private fun toEntity(classData: ClassData): CourseEntity {
        return CourseEntity(
            id = classData.id,
            className = classData.className,
            teacherName = classData.teacherName,
            description = classData.description,
            duration = classData.duration,
            category = classData.category
        )
    }
}