package com.campusos.app

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.campusos.app.data.model.AppDatabase
import com.campusos.app.data.model.SampleData
import com.campusos.app.databinding.ActivityDatabaseDemoBinding
import java.util.concurrent.Executors

// EXPERIMENT 5 — Database (EP16), Read Data (EP17), View Binding (EP18)
class DatabaseDemoActivity : AppCompatActivity() {

    // VIEW BINDING — EP18
    private lateinit var binding: ActivityDatabaseDemoBinding
    private lateinit var db: AppDatabase
    private val executor = Executors.newSingleThreadExecutor()
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDatabaseDemoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = AppDatabase(this)

        // SAVE — EP16
        binding.btnSaveToDb.setOnClickListener {
            executor.execute {
                db.clearAll()
                SampleData.subjects.forEach { subject ->
                    db.insertAttendance(subject.name, subject.attended, subject.total)
                }
                handler.post {
                    binding.tvDbOutput.text =
                        "✅ ${SampleData.subjects.size} subjects saved to database!\n\n" +
                                "Press 'Read Data' to retrieve them."
                }
            }
        }

        // READ — EP17
        binding.btnReadFromDb.setOnClickListener {
            executor.execute {
                val records = db.getAllAttendance()
                handler.post {
                    if (records.isEmpty()) {
                        binding.tvDbOutput.text =
                            "⚠️ Database is empty.\nPress 'Save' first."
                    } else {
                        val sb = StringBuilder()
                        sb.appendLine("📦 ${records.size} records found:\n")
                        records.forEach { r ->
                            val pct = if (r.total > 0)
                                (r.attended * 100f / r.total).toInt() else 0
                            val status = if (pct >= 75) "✅" else "❌"
                            sb.appendLine("$status ${r.subjectName}")
                            sb.appendLine("   ${r.attended}/${r.total} = $pct%")
                            sb.appendLine()
                        }
                        binding.tvDbOutput.text = sb.toString()
                    }
                }
            }
        }

        // CLEAR
        binding.btnClearDb.setOnClickListener {
            executor.execute {
                db.clearAll()
                handler.post {
                    binding.tvDbOutput.text = "🗑️ Database cleared successfully."
                }
            }
        }

        binding.btnDbBack.setOnClickListener { finish() }
    }
}