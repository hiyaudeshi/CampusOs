package com.campusos.app.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.volley.Request
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.Volley
import com.campusos.app.MainActivity
import com.campusos.app.R
import com.campusos.app.data.model.SampleData
import com.campusos.app.databinding.FragmentDashboardBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Dynamic date — updates every day automatically
        val dateFormat = SimpleDateFormat("EEEE, MMMM d", Locale.getDefault())
        binding.tvDate.text = dateFormat.format(Date())

        setupStats()
        setupAlerts()
        setupTimetable()
        setupNotices()

        binding.btnMenu.setOnClickListener {
            (activity as? MainActivity)?.openDrawer()
        }
    }

    private fun setupStats() {
        val subjects = SampleData.subjects
        val avgAtt = subjects.map { it.percentage }.average()
        val atRisk = subjects.count { !it.isSafe }
        val pendingTasks = SampleData.studyTasks.count { !it.isDone }

        binding.tvAvgAttendance.text = "${avgAtt.toInt()}%"
        binding.tvAtRisk.text = atRisk.toString()
        binding.tvPendingTasks.text = pendingTasks.toString()
        binding.tvCartItems.text = "0"

        if (atRisk > 0) {
            binding.tvAtRisk.setTextColor(
                ContextCompat.getColor(requireContext(), R.color.red)
            )
        }
    }

    private fun setupAlerts() {
        val atRiskSubjects = SampleData.subjects.filter { !it.isSafe }
        if (atRiskSubjects.isNotEmpty()) {
            binding.cardAttAlert.visibility = View.VISIBLE
            val worst = atRiskSubjects.minByOrNull { it.percentage }!!
            binding.tvAttAlertBody.text =
                "${worst.name} is at ${worst.percentage.toInt()}% — " +
                        "attend ${worst.classesNeeded} more classes to reach 75%."
        }

        val todayExtra = SampleData.extraClasses.firstOrNull()
        if (todayExtra != null) {
            binding.tvExtraAlertBody.text =
                "${todayExtra.subject} with ${todayExtra.faculty} " +
                        "at ${todayExtra.time} — attendance counts!"
        }

        val nextHoliday = SampleData.holidays.firstOrNull()
        if (nextHoliday != null) {
            binding.tvHolidayAlertBody.text =
                "${nextHoliday.name} on ${nextHoliday.date} — " +
                        "plan your study schedule!"
        }
    }

    private fun setupTimetable() {
        binding.rvTimetable.layoutManager = LinearLayoutManager(requireContext())
        binding.rvTimetable.adapter = TimetableAdapter(SampleData.timetable)
    }

    private fun setupNotices() {
        binding.rvNotices.layoutManager = LinearLayoutManager(requireContext())

        val url = "https://jsonplaceholder.typicode.com/posts"
        val queue = Volley.newRequestQueue(requireContext())

        binding.tvNoticeStatus.text = "Loading..."

        val noticeTitles = listOf(
            "Unit Test 2 Schedule Released",
            "Industrial Visit to TCS on Mar 20",
            "Seminar on AI & ML — Register Now",
            "Library Book Return Deadline: Mar 25",
            "Sports Day Registration Open"
        )
        val noticeBodies = listOf(
            "Unit Test 2 will be held from Apr 5–12. Syllabus covers all units taught till Mar 31.",
            "Students of TE & BE can register for the industrial visit. Last date: Mar 17.",
            "Guest lecture by industry expert on Apr 2 at 10 AM in Seminar Hall.",
            "All library books must be returned before Mar 25 to avoid fine.",
            "Register for Sports Day events before Mar 18 at the sports office."
        )

        val request = JsonArrayRequest(
            Request.Method.GET, url, null,
            { response ->
                val notices = mutableListOf<Notice>()
                for (i in 0 until minOf(5, response.length())) {
                    notices.add(Notice(noticeTitles[i], noticeBodies[i]))
                }
                binding.rvNotices.adapter = NoticeAdapter(notices)
                binding.tvNoticeStatus.text = "${notices.size} notices"
            },
            { _ ->
                val notices = noticeTitles.zip(noticeBodies)
                    .map { Notice(it.first, it.second) }
                binding.rvNotices.adapter = NoticeAdapter(notices)
                binding.tvNoticeStatus.text = "${notices.size} notices"
            }
        )

        queue.add(request)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}