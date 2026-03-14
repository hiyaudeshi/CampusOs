package com.campusos.app

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.campusos.app.databinding.ActivityAttendanceCalculatorBinding
import kotlin.math.ceil

class AttendanceCalculatorActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAttendanceCalculatorBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAttendanceCalculatorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCalcBack.setOnClickListener { finish() }

        binding.btnCalculate.setOnClickListener {
            calculateAttendance()
        }
    }

    private fun calculateAttendance() {
        val totalStr = binding.etTotalClasses.text.toString()
        val attendedStr = binding.etAttendedClasses.text.toString()
        val targetStr = binding.etTargetPercentage.text.toString()

        if (totalStr.isEmpty() || attendedStr.isEmpty() || targetStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val total = totalStr.toInt()
        val attended = attendedStr.toInt()
        val target = targetStr.toFloat()

        if (attended > total) {
            Toast.makeText(this, "Attended cannot be more than total", Toast.LENGTH_SHORT).show()
            return
        }

        if (target <= 0 || target > 100) {
            Toast.makeText(this, "Target % must be between 1 and 100", Toast.LENGTH_SHORT).show()
            return
        }

        // Current percentage
        val currentPercent = (attended.toFloat() / total) * 100f

        // Lectures needed to reach target
        // Formula: (target/100 * (total + x)) = attended + x
        // target * total + target * x = 100 * attended + 100 * x
        // target * total - 100 * attended = (100 - target) * x
        // x = (target * total - 100 * attended) / (100 - target)
        val lecturesNeeded = if (currentPercent >= target) {
            0
        } else {
            ceil(
                (target * total - 100 * attended) / (100 - target)
            ).toInt()
        }

        // Safe bunks
        // Formula: (attended) / (total + x) >= target/100
        // 100 * attended >= target * (total + x)
        // x <= (100 * attended / target) - total
        val safeBunks = if (currentPercent < target) {
            0
        } else {
            ((100 * attended / target) - total).toInt()
        }

        // Show result card
        binding.cardResult.visibility = View.VISIBLE

        // Current %
        binding.tvCurrentPercent.text = "%.1f%%".format(currentPercent)
        binding.tvCurrentPercent.setTextColor(
            ContextCompat.getColor(
                this,
                if (currentPercent >= target) R.color.green else R.color.red
            )
        )

        // Status
        if (currentPercent >= target) {
            binding.tvStatus.text = "✅ You are SAFE!"
            binding.tvStatus.setTextColor(ContextCompat.getColor(this, R.color.green))
            binding.cardStatus.setCardBackgroundColor(
                ContextCompat.getColor(this, R.color.green_light)
            )
        } else {
            binding.tvStatus.text = "⚠️ Below Target — Action Needed!"
            binding.tvStatus.setTextColor(ContextCompat.getColor(this, R.color.red))
            binding.cardStatus.setCardBackgroundColor(
                ContextCompat.getColor(this, R.color.red_light)
            )
        }

        // Lectures needed
        binding.tvLecturesNeeded.text = lecturesNeeded.toString()

        // Safe bunks
        binding.tvSafeBunks.text = safeBunks.toString()

        // Extra info
        if (currentPercent >= target) {
            binding.tvExtraInfo.text =
                "You have attended $attended out of $total classes.\n" +
                        "You can afford to miss $safeBunks more classes and still stay above ${"%.0f".format(target)}%.\n" +
                        "Keep it up! 🎉"
        } else {
            binding.tvExtraInfo.text =
                "You have attended $attended out of $total classes.\n" +
                        "You need to attend $lecturesNeeded consecutive classes to reach ${"%.0f".format(target)}%.\n" +
                        "Don't miss any more classes! 📚"
        }
    }
}