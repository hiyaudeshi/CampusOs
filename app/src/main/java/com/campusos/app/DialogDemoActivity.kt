package com.campusos.app

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.campusos.app.databinding.ActivityDialogDemoBinding
import com.campusos.app.databinding.DialogCustomAlertBinding

// EXPERIMENT 6 — Dialog Box (EP19), Custom Alert (EP20)
class DialogDemoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDialogDemoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDialogDemoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // EP 19 — Basic Alert Dialog
        binding.btnBasicDialog.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("CampusOS Alert")
                .setMessage("This is a basic alert dialog. It shows important information to the user.")
                .setPositiveButton("OK") { dialog, _ ->
                    dialog.dismiss()
                    binding.tvDialogResult.text = "✅ Basic Dialog — OK clicked"
                }
                .show()
        }

        // EP 19 — Confirm Dialog (Yes/No)
        binding.btnConfirmDialog.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Confirm Action")
                .setMessage("Are you sure you want to mark all attendance as present?")
                .setPositiveButton("Yes") { dialog, _ ->
                    dialog.dismiss()
                    binding.tvDialogResult.text = "✅ Confirm Dialog — Yes clicked"
                }
                .setNegativeButton("No") { dialog, _ ->
                    dialog.dismiss()
                    binding.tvDialogResult.text = "❌ Confirm Dialog — No clicked"
                }
                .show()
        }

        // EP 19 — List Dialog
        binding.btnListDialog.setOnClickListener {
            val subjects = arrayOf(
                "Computer Networks",
                "Operating Systems",
                "DBMS",
                "Software Engineering",
                "Mobile App Dev"
            )
            AlertDialog.Builder(this)
                .setTitle("Select Subject")
                .setItems(subjects) { dialog, which ->
                    dialog.dismiss()
                    binding.tvDialogResult.text = "📚 Selected: ${subjects[which]}"
                }
                .show()
        }

        // EP 19 — Single Choice Dialog
        binding.btnSingleChoice.setOnClickListener {
            val options = arrayOf("Present", "Absent", "Late")
            var selected = 0
            AlertDialog.Builder(this)
                .setTitle("Mark Attendance")
                .setSingleChoiceItems(options, 0) { _, which ->
                    selected = which
                }
                .setPositiveButton("Confirm") { dialog, _ ->
                    dialog.dismiss()
                    binding.tvDialogResult.text = "📋 Attendance marked: ${options[selected]}"
                }
                .setNegativeButton("Cancel") { dialog, _ ->
                    dialog.dismiss()
                }
                .show()
        }

        // EP 20 — Custom Success Alert
        binding.btnCustomSuccess.setOnClickListener {
            showCustomAlert(
                icon = "✅",
                title = "Order Placed!",
                message = "Your food order has been placed successfully. Pickup at 1:15 PM.",
                buttonColor = getColor(R.color.green)
            )
            binding.tvDialogResult.text = "✅ Custom Success Alert shown"
        }

        // EP 20 — Custom Warning Alert
        binding.btnCustomWarning.setOnClickListener {
            showCustomAlert(
                icon = "⚠️",
                title = "Low Attendance!",
                message = "Your attendance in Computer Networks is below 75%. Attend the next class!",
                buttonColor = getColor(R.color.amber)
            )
            binding.tvDialogResult.text = "⚠️ Custom Warning Alert shown"
        }

        // EP 20 — Custom Danger Alert
        binding.btnCustomDanger.setOnClickListener {
            showCustomAlert(
                icon = "❌",
                title = "Critical Alert!",
                message = "You are at risk of failing due to low attendance in 2 subjects. Take action now!",
                buttonColor = getColor(R.color.red)
            )
            binding.tvDialogResult.text = "❌ Custom Danger Alert shown"
        }

        binding.btnDialogBack.setOnClickListener { finish() }
    }

    // EP 20 — Custom Alert Dialog with custom layout
    private fun showCustomAlert(
        icon: String,
        title: String,
        message: String,
        buttonColor: Int
    ) {
        val dialogBinding = DialogCustomAlertBinding.inflate(LayoutInflater.from(this))
        val dialog = AlertDialog.Builder(this)
            .setView(dialogBinding.root)
            .create()

        dialogBinding.tvDialogIcon.text = icon
        dialogBinding.tvDialogTitle.text = title
        dialogBinding.tvDialogMessage.text = message
        dialogBinding.btnDialogOk.setBackgroundColor(buttonColor)
        dialogBinding.btnDialogOk.setOnClickListener { dialog.dismiss() }

        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.show()
    }
}