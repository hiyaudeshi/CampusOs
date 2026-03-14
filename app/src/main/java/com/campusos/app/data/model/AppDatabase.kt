package com.campusos.app.data.model

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

// DATABASE EP16 — Using SQLite (compatible with AGP 9.1)
class AppDatabase(context: Context) :
    SQLiteOpenHelper(context, "campusos.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE attendance (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                subjectName TEXT,
                attended INTEGER,
                total INTEGER
            )
        """)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS attendance")
        onCreate(db)
    }

    // INSERT — EP16
    fun insertAttendance(subjectName: String, attended: Int, total: Int) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("subjectName", subjectName)
            put("attended", attended)
            put("total", total)
        }
        db.insert("attendance", null, values)
    }

    // READ — EP17
    fun getAllAttendance(): List<AttendanceEntity> {
        val list = mutableListOf<AttendanceEntity>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM attendance", null)
        while (cursor.moveToNext()) {
            list.add(
                AttendanceEntity(
                    id = cursor.getInt(0),
                    subjectName = cursor.getString(1),
                    attended = cursor.getInt(2),
                    total = cursor.getInt(3)
                )
            )
        }
        cursor.close()
        return list
    }

    // DELETE
    fun clearAll() {
        writableDatabase.execSQL("DELETE FROM attendance")
    }
}