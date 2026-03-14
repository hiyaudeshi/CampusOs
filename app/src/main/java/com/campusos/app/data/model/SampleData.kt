package com.campusos.app.data.model

object SampleData {

    val subjects = mutableListOf(
        Subject("MAD", 18, 26),
        Subject("IDSA", 22, 28),
        Subject("SSDI", 20, 24),
        Subject("STPA", 15, 22),
        Subject("DBMS", 24, 26),
        Subject("DHV", 19, 24)
    )

    // MenuItem(name, price, category, emoji, available)
    val menuItems = mutableListOf(
        MenuItem("Vada Pav", 15, "Snacks", "🥪", true),
        MenuItem("Masala Chai", 10, "Beverages", "☕", true),
        MenuItem("Poha", 25, "Breakfast", "🍚", true),
        MenuItem("Samosa", 12, "Snacks", "🥟", true),
        MenuItem("Rajma Chawal", 60, "Lunch", "🍛", true),
        MenuItem("Cold Coffee", 40, "Beverages", "🧋", true),
        MenuItem("Idli Sambhar", 30, "Breakfast", "🍽️", true),
        MenuItem("Paneer Wrap", 55, "Lunch", "🌯", false),
        MenuItem("Lassi", 25, "Beverages", "🥛", true),
        MenuItem("Bread Omelette", 35, "Breakfast", "🍳", true)
    )

    // Holiday(date, name, type)
    val holidays = mutableListOf(
        Holiday("Jan 26", "Republic Day", "National"),
        Holiday("Mar 25", "Holi", "Festival"),
        Holiday("Apr 18", "Good Friday", "National"),
        Holiday("Apr 30", "Eid ul-Fitr", "Festival"),
        Holiday("Aug 15", "Independence Day", "National"),
        Holiday("Aug 27", "Ganesh Chaturthi", "Festival"),
        Holiday("Oct 20", "Diwali", "Festival"),
        Holiday("Dec 25", "Christmas", "National")
    )

    val extraClasses = mutableListOf(
        ExtraClass("MAD", "Mar 15", "11:00 AM", "Prof. Sharma"),
        ExtraClass("IDSA", "Mar 18", "2:00 PM", "Prof. Mehta"),
        ExtraClass("DBMS", "Mar 20", "10:00 AM", "Prof. Joshi"),
        ExtraClass("SSDI", "Mar 22", "3:00 PM", "Prof. Kulkarni")
    )

    val exams = mutableListOf(
        Exam("MAD", "Apr 5", "Unit Test 2"),
        Exam("IDSA", "Apr 7", "Unit Test 2"),
        Exam("SSDI", "Apr 9", "Unit Test 2"),
        Exam("STPA", "Apr 12", "Unit Test 2"),
        Exam("DBMS", "May 15", "End Semester"),
        Exam("DHV", "May 17", "End Semester")
    )

    val studyTasks = mutableListOf(
        StudyTask("MAD", "RecyclerView Implementation", 120, Priority.HIGH),
        StudyTask("IDSA", "Data Analysis Techniques", 90, Priority.HIGH),
        StudyTask("SSDI", "System Design Patterns", 60, Priority.MEDIUM),
        StudyTask("STPA", "Testing Strategies", 45, Priority.MEDIUM),
        StudyTask("DBMS", "SQL Joins & Queries", 60, Priority.HIGH),
        StudyTask("DHV", "Human Values Case Studies", 30, Priority.LOW),
        StudyTask("MAD", "Fragment Navigation", 45, Priority.MEDIUM),
        StudyTask("DBMS", "Normalization", 30, Priority.LOW)
    )

    val timetable = listOf(
        TimetableEntry("09:00", "MAD", "Room 301", ClassStatus.DONE),
        TimetableEntry("10:00", "IDSA", "Room 302", ClassStatus.DONE),
        TimetableEntry("11:00", "SSDI", "Room 303", ClassStatus.CURRENT),
        TimetableEntry("12:00", "Lunch Break", "Canteen", ClassStatus.UPCOMING),
        TimetableEntry("01:00", "STPA", "Room 304", ClassStatus.UPCOMING),
        TimetableEntry("02:00", "DBMS", "Lab 1", ClassStatus.EXTRA),
        TimetableEntry("03:00", "DHV", "Room 305", ClassStatus.UPCOMING)
    )
}