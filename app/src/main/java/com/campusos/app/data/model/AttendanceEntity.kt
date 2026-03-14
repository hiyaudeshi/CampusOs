package com.campusos.app.data.model

// Simple data class — no Room annotations needed
data class AttendanceEntity(
    val id: Int = 0,
    val subjectName: String,
    val attended: Int,
    val total: Int
)