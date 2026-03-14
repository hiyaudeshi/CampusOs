package com.campusos.app.ui.calendar

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.campusos.app.data.model.SampleData
import com.campusos.app.databinding.FragmentCalendarBinding

class CalendarFragment : Fragment() {

    private var _binding: FragmentCalendarBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCalendarBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupHolidayListView()
        setupExtraClasses()
        setupExams()
    }

    // EP 22, 23 — ListView for holidays
    private fun setupHolidayListView() {

        // EP 23 — Custom BaseAdapter
        val adapter = HolidayListViewAdapter(
            requireContext(),
            SampleData.holidays
        )
        binding.lvHolidays.adapter = adapter

        // EP 22 — Item click listener
        binding.lvHolidays.setOnItemClickListener { _, _, position, _ ->
            val holiday = SampleData.holidays[position]
            Toast.makeText(
                requireContext(),
                "🎉 ${holiday.name} — ${holiday.date} (${holiday.type})",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun setupExtraClasses() {
        binding.rvExtraClasses.layoutManager = LinearLayoutManager(requireContext())
        binding.rvExtraClasses.adapter = ExtraClassAdapter(SampleData.extraClasses)
    }

    private fun setupExams() {
        binding.rvExams.layoutManager = LinearLayoutManager(requireContext())
        binding.rvExams.adapter = ExamAdapter(SampleData.exams)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}