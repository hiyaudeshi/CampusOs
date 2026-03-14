package com.campusos.app.ui.planner

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.campusos.app.data.model.SampleData
import com.campusos.app.databinding.FragmentPlannerBinding

class PlannerFragment : Fragment() {

    private var _binding: FragmentPlannerBinding? = null
    private val binding get() = _binding!!

    private lateinit var taskAdapter: StudyTaskAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPlannerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        taskAdapter = StudyTaskAdapter(SampleData.studyTasks) {
            updateProgress()
        }
        binding.rvTasks.layoutManager = LinearLayoutManager(requireContext())
        binding.rvTasks.adapter = taskAdapter

        updateProgress()
    }

    private fun updateProgress() {
        val tasks = SampleData.studyTasks
        val done = tasks.count { it.isDone }
        val total = tasks.size
        val pct = if (total > 0) (done * 100) / total else 0
        val remainingMins = tasks
            .filter { !it.isDone }
            .sumOf { it.durationMinutes }

        binding.progressBar.progress = pct
        binding.tvProgressLabel.text = "$done/$total done"
        binding.tvRemainingTime.text = "$remainingMins mins remaining"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}