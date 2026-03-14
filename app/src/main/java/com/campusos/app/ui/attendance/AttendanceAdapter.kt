package com.campusos.app.ui.attendance

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.campusos.app.R
import com.campusos.app.data.model.Subject
import com.campusos.app.databinding.ItemAttendanceBinding

class AttendanceAdapter(private val subjects: List<Subject>) :
    RecyclerView.Adapter<AttendanceAdapter.ViewHolder>() {

    private var expandedPosition = -1

    inner class ViewHolder(val binding: ItemAttendanceBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemAttendanceBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val subject = subjects[position]
        val ctx = holder.itemView.context
        val isExpanded = expandedPosition == position

        // Basic info
        holder.binding.tvSubjectName.text = subject.name
        holder.binding.tvAttended.text = "${subject.attended}/${subject.total} attended"
        holder.binding.tvPercentage.text = "${subject.percentage.toInt()}%"
        holder.binding.progressBar.progress = subject.percentage.toInt()

        // Color based on percentage
        val color = when {
            subject.percentage >= 75 -> ContextCompat.getColor(ctx, R.color.green)
            subject.percentage >= 65 -> ContextCompat.getColor(ctx, R.color.amber)
            else -> ContextCompat.getColor(ctx, R.color.red)
        }
        holder.binding.tvPercentage.setTextColor(color)
        holder.binding.progressBar.setIndicatorColor(color)

        // Expand / collapse
        holder.binding.expandPanel.visibility =
            if (isExpanded) View.VISIBLE else View.GONE
        holder.binding.tvChevron.text = if (isExpanded) "▲" else "▼"

        if (isExpanded) {
            if (subject.isSafe) {
                holder.binding.tvPrediction.text =
                    "✓ You can safely skip ${subject.safeBunks} more " +
                            "class${if (subject.safeBunks != 1) "es" else ""} " +
                            "and stay above 75%."
                holder.binding.tvPrediction.setTextColor(
                    ContextCompat.getColor(ctx, R.color.green)
                )
                holder.binding.cardPrediction.setCardBackgroundColor(
                    ContextCompat.getColor(ctx, R.color.green_light)
                )
            } else {
                holder.binding.tvPrediction.text =
                    "✗ Attend ${subject.classesNeeded} more " +
                            "class${if (subject.classesNeeded != 1) "es" else ""} " +
                            "to reach the 75% threshold."
                holder.binding.tvPrediction.setTextColor(
                    ContextCompat.getColor(ctx, R.color.red)
                )
                holder.binding.cardPrediction.setCardBackgroundColor(
                    ContextCompat.getColor(ctx, R.color.red_light)
                )
            }

            holder.binding.tvSafeBunks.text = subject.safeBunks.toString()
            holder.binding.tvNeedMore.text = subject.classesNeeded.toString()
            holder.binding.tvRequired.text = "${subject.required}%"
        }

        // Click to expand/collapse
        // Click to expand/collapse
        holder.binding.root.setOnClickListener {
            val prev = expandedPosition
            expandedPosition = if (isExpanded) -1 else position
            if (prev != -1) notifyItemChanged(prev)
            notifyItemChanged(position)
        }

// Long press → open SubjectDetailActivity (Explicit Intent)
        holder.binding.root.setOnLongClickListener {
            val intent = android.content.Intent(
                holder.itemView.context,
                com.campusos.app.SubjectDetailActivity::class.java
            ).apply {
                putExtra(
                    com.campusos.app.SubjectDetailActivity.EXTRA_SUBJECT_NAME,
                    subject.name
                )
            }
            holder.itemView.context.startActivity(intent)
            true
        }
    }

    override fun getItemCount() = subjects.size
}