package com.campusos.app

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.campusos.app.data.model.SampleData
import com.campusos.app.databinding.ActivitySubjectDetailBinding

class SubjectDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySubjectDetailBinding

    companion object {
        const val EXTRA_SUBJECT_NAME = "extra_subject_name"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySubjectDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get subject name passed via Explicit Intent
        val subjectName = intent.getStringExtra(EXTRA_SUBJECT_NAME) ?: return
        val subject = SampleData.subjects.find { it.name == subjectName } ?: return

        // Fill in details
        binding.tvDetailSubject.text = subject.name
        binding.tvDetailSubtitle.text = "Semester 4 · Computer Science"
        binding.tvStatAttended.text = subject.attended.toString()
        binding.tvStatTotal.text = subject.total.toString()
        binding.tvStatPercentage.text = "${subject.percentage.toInt()}%"
        binding.progressDetail.progress = subject.percentage.toInt()

        // Color the progress bar
        val color = when {
            subject.percentage >= 75 -> ContextCompat.getColor(this, R.color.green)
            subject.percentage >= 65 -> ContextCompat.getColor(this, R.color.amber)
            else -> ContextCompat.getColor(this, R.color.red)
        }
        binding.progressDetail.setIndicatorColor(color)

        // Prediction card
        if (subject.isSafe) {
            binding.tvPredictionTitle.text = "✓ You're Safe"
            binding.tvPredictionTitle.setTextColor(
                ContextCompat.getColor(this, R.color.green)
            )
            binding.tvPredictionBody.text =
                "You can skip ${subject.safeBunks} more " +
                        "class${if (subject.safeBunks != 1) "es" else ""} " +
                        "and still stay above 75%."
            binding.cardPrediction.setCardBackgroundColor(
                ContextCompat.getColor(this, R.color.green_light)
            )
        } else {
            binding.tvPredictionTitle.text = "✗ Attendance Low"
            binding.tvPredictionTitle.setTextColor(
                ContextCompat.getColor(this, R.color.red)
            )
            binding.tvPredictionBody.text =
                "You need to attend ${subject.classesNeeded} more " +
                        "class${if (subject.classesNeeded != 1) "es" else ""} " +
                        "to reach the required 75%."
            binding.cardPrediction.setCardBackgroundColor(
                ContextCompat.getColor(this, R.color.red_light)
            )
        }

        // Back button — Explicit Intent back to MainActivity
        binding.btnBack.setOnClickListener {
            finish()
        }

        // ── IMPLICIT INTENT ─────────────────────────────────────
        // Share button opens any app (WhatsApp, Gmail, etc.)
        binding.btnShare.setOnClickListener {
            val reportText = """
                📊 Attendance Report — ${subject.name}
                
                ✅ Attended : ${subject.attended} classes
                📅 Total    : ${subject.total} classes
                📈 Percentage: ${subject.percentage.toInt()}%
                
                ${if (subject.isSafe)
                "🟢 Status: SAFE — can skip ${subject.safeBunks} more class(es)"
            else
                "🔴 Status: AT RISK — need ${subject.classesNeeded} more class(es)"}
                
                Shared from CampusOS
            """.trimIndent()

            // Implicit Intent — Android decides which app to open
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, "Attendance Report — ${subject.name}")
                putExtra(Intent.EXTRA_TEXT, reportText)
            }
            startActivity(Intent.createChooser(shareIntent, "Share via"))
        }
    }
}