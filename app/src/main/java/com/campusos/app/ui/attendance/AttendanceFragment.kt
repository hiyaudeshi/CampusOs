package com.campusos.app.ui.attendance

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.core.app.NotificationCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.campusos.app.AttendanceCalculatorActivity
import com.campusos.app.R
import com.campusos.app.data.model.SampleData
import com.campusos.app.databinding.FragmentAttendanceBinding

class AttendanceFragment : Fragment() {

    private var _binding: FragmentAttendanceBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAttendanceBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Open Attendance Calculator
        binding.btnOpenCalculator.setOnClickListener {
            startActivity(
                Intent(requireContext(), AttendanceCalculatorActivity::class.java)
            )
        }

        binding.rvSubjects.layoutManager = LinearLayoutManager(requireContext())
        binding.rvSubjects.adapter = AttendanceAdapter(SampleData.subjects)

        // EP 20 — Custom Alert for low attendance subjects
        checkAndShowAttendanceAlert()

        // EP 27 — Notification for low attendance
        checkAndSendNotification()
    }

    // EP 20 — Customized Alert Box
    private fun checkAndShowAttendanceAlert() {
        val atRisk = SampleData.subjects.filter { !it.isSafe }
        if (atRisk.isEmpty()) return

        val worst = atRisk.minByOrNull { it.percentage }!!
        val message = buildString {
            appendLine("⚠️ ${atRisk.size} subject(s) below 75%:\n")
            atRisk.forEach { s ->
                appendLine("• ${s.name}: ${s.percentage.toInt()}%")
                appendLine("  Need ${s.classesNeeded} more class(es)")
            }
        }

        AlertDialog.Builder(requireContext())
            .setTitle("🚨 Attendance Warning")
            .setMessage(message)
            .setPositiveButton("View Details") { dialog, _ ->
                dialog.dismiss()
                val index = SampleData.subjects.indexOf(worst)
                if (index >= 0) {
                    binding.rvSubjects.smoothScrollToPosition(index)
                }
            }
            .setNegativeButton("Dismiss") { dialog, _ ->
                dialog.dismiss()
            }
            .setCancelable(false)
            .show()
    }

    // EP 27 — Push Notification for low attendance
    private fun checkAndSendNotification() {
        val atRisk = SampleData.subjects.filter { !it.isSafe }
        if (atRisk.isEmpty()) return

        val channelId = "attendance_alerts"
        val notificationManager = requireContext()
            .getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Attendance Alerts",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Alerts for low attendance subjects"
            }
            notificationManager.createNotificationChannel(channel)
        }

        val worst = atRisk.minByOrNull { it.percentage }!!

        val notification = NotificationCompat.Builder(requireContext(), channelId)
            .setSmallIcon(R.drawable.ic_attendance)
            .setContentTitle("⚠️ Low Attendance Alert")
            .setContentText(
                "${worst.name} is at ${worst.percentage.toInt()}% — " +
                        "attend ${worst.classesNeeded} more class(es)!"
            )
            .setStyle(
                NotificationCompat.BigTextStyle()
                    .bigText(
                        "${atRisk.size} subject(s) below 75%.\n" +
                                "Worst: ${worst.name} at ${worst.percentage.toInt()}%.\n" +
                                "Attend ${worst.classesNeeded} more class(es) to be safe."
                    )
            )
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        notificationManager.notify(1001, notification)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}