package com.campusos.app.ui.planner

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.campusos.app.R
import com.campusos.app.data.model.Priority
import com.campusos.app.data.model.StudyTask
import com.campusos.app.databinding.ItemStudyTaskBinding

class StudyTaskAdapter(
    private val tasks: MutableList<StudyTask>,
    private val onTaskToggled: () -> Unit
) : RecyclerView.Adapter<StudyTaskAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemStudyTaskBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemStudyTaskBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val task = tasks[position]
        val ctx = holder.itemView.context

        holder.binding.tvTaskTopic.text = task.topic
        holder.binding.tvTaskMeta.text = "${task.subject} · ${task.durationMinutes} min"

        // Checkbox state
        holder.binding.checkBox.isChecked = task.isDone
        holder.itemView.alpha = if (task.isDone) 0.55f else 1f

        // Strikethrough when done
        if (task.isDone) {
            holder.binding.tvTaskTopic.paintFlags =
                holder.binding.tvTaskTopic.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        } else {
            holder.binding.tvTaskTopic.paintFlags =
                holder.binding.tvTaskTopic.paintFlags and
                        Paint.STRIKE_THRU_TEXT_FLAG.inv()
        }

        // Priority badge color
        val (priorityText, textColor, bgColor) = when (task.priority) {
            Priority.HIGH   -> Triple("High",   R.color.red,   R.color.red_light)
            Priority.MEDIUM -> Triple("Medium", R.color.amber, R.color.amber_light)
            Priority.LOW    -> Triple("Low",    R.color.green, R.color.green_light)
        }
        holder.binding.tvPriority.text = priorityText
        holder.binding.tvPriority.setTextColor(ContextCompat.getColor(ctx, textColor))
        holder.binding.tvPriority.setBackgroundColor(ContextCompat.getColor(ctx, bgColor))

        // Toggle on click anywhere on the row
        holder.itemView.setOnClickListener {
            task.isDone = !task.isDone
            notifyItemChanged(position)
            onTaskToggled()
        }

        holder.binding.checkBox.setOnClickListener {
            task.isDone = !task.isDone
            notifyItemChanged(position)
            onTaskToggled()
        }
    }

    override fun getItemCount() = tasks.size
}