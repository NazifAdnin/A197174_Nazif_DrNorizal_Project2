
package com.example.a197174_nazif_drnorizal_project1.data

data class ClassData(
    val id: Int,
    val className: String,
    val teacherName: String,
    val description: String,
    val duration: String,
    val category: String
)

val sampleClasses = listOf(
    ClassData(
        id = 1,
        className = "Introduction to Programming",
        teacherName = "Dr. Ahmad",
        description = "Learn the fundamentals of programming, problem solving and basic coding concepts.",
        duration = "8 Weeks",
        category = "Technology"
    ),
    ClassData(
        id = 2,
        className = "Database Management",
        teacherName = "Ms. Sarah",
        description = "Understand database concepts, SQL queries and database management.",
        duration = "10 Weeks",
        category = "Technology"
    ),
    ClassData(
        id = 3,
        className = "Web Development",
        teacherName = "Mr. Daniel",
        description = "Explore HTML, CSS and JavaScript to build modern websites.",
        duration = "12 Weeks",
        category = "Technology"
    ),
    ClassData(
        id = 4,
        className = "Digital Design",
        teacherName = "Ms. Aina",
        description = "Learn basic design principles and create attractive digital content.",
        duration = "6 Weeks",
        category = "Design"
    ),
    ClassData(
        id = 5,
        className = "Communication Skills",
        teacherName = "Dr. Farah",
        description = "Improve communication, presentation and teamwork skills.",
        duration = "8 Weeks",
        category = "Personal Development"
    )
)
