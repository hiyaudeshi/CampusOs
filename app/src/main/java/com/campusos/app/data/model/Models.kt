package com.campusos.app.data.model

data class Subject(
    val name: String,
    val attended: Int,
    val total: Int,
    val required: Int = 75
) {
    val percentage: Float get() = (attended.toFloat() / total) * 100f
    val isSafe: Boolean get() = percentage >= required
    val safeBunks: Int get() = if (isSafe)
        ((attended - 0.75f * total) / 0.75f).toInt() else 0
    val classesNeeded: Int get() = if (!isSafe)
        Math.ceil((0.75 * total - attended) / 0.25).toInt() else 0
}

data class MenuItem(
    val name: String,
    val price: Int,
    val category: String,
    val emoji: String,
    val available: Boolean
)

data class CartItem(
    val menuItem: MenuItem,
    var quantity: Int = 1
)

data class Holiday(
    val date: String,
    val name: String,
    val type: String
)

data class ExtraClass(
    val subject: String,
    val date: String,
    val time: String,
    val faculty: String
)

data class Exam(
    val subject: String,
    val date: String,
    val type: String
)

data class StudyTask(
    val subject: String,
    val topic: String,
    val durationMinutes: Int,
    val priority: Priority,
    var isDone: Boolean = false
)

data class TimetableEntry(
    val time: String,
    val subject: String,
    val room: String,
    val status: ClassStatus
)

enum class Priority { HIGH, MEDIUM, LOW }

enum class ClassStatus { DONE, CURRENT, UPCOMING, EXTRA }