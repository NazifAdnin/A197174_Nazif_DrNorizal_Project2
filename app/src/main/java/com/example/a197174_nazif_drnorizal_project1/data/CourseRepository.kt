package com.example.a197174_nazif_drnorizal_project1.data

import kotlinx.coroutines.flow.Flow

class CourseRepository(private val courseDao: CourseDao) {

    val allCourses: Flow<List<CourseEntity>> =
        courseDao.getAllCourses()

    suspend fun insertCourse(course: CourseEntity) {
        courseDao.insertCourse(course)
    }

    suspend fun deleteCourse(course: CourseEntity) {
        courseDao.deleteCourse(course)
    }
}