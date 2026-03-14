package com.campusos.app.ui.dashboard

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.campusos.app.R
import com.campusos.app.data.model.ClassStatus
import com.campusos.app.data.model.TimetableEntry
import com.campusos.app.databinding.ItemTimetableBinding

class TimetableAdapter(private val entries: List<TimetableEntry>) :
    RecyclerView.Adapter<TimetableAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemTimetableBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTimetableBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val entry = entries[position]
        val ctx = holder.itemView.context

        holder.binding.tvTime.text = entry.time
        holder.binding.tvSubject.text = entry.subject
        holder.binding.tvRoom.text = entry.room

        when (entry.status) {
            ClassStatus.DONE -> {
                holder.binding.tvSubject.alpha = 0.5f
                holder.binding.tvStatusBadge.visibility = View.GONE
                holder.binding.root.setCardBackgroundColor(
                    ContextCompat.getColor(ctx, R.color.bg)
                )
                holder.binding.viewDot.setBackgroundColor(
                    ContextCompat.getColor(ctx, R.color.border)
                )
            }
            ClassStatus.CURRENT -> {
                holder.binding.tvSubject.alpha = 1f
                holder.binding.tvStatusBadge.visibility = View.VISIBLE
                holder.binding.tvStatusBadge.text = "● Now"
                holder.binding.tvStatusBadge.setTextColor(
                    ContextCompat.getColor(ctx, R.color.green)
                )
                holder.binding.tvStatusBadge.setBackgroundResource(R.drawable.bg_tag_green)
                holder.binding.root.setCardBackgroundColor(
                    ContextCompat.getColor(ctx, R.color.surface)
                )
                holder.binding.viewDot.setBackgroundColor(
                    ContextCompat.getColor(ctx, R.color.green)
                )
            }
            ClassStatus.EXTRA -> {
                holder.binding.tvSubject.alpha = 1f
                holder.binding.tvStatusBadge.visibility = View.VISIBLE
                holder.binding.tvStatusBadge.text = "Extra"
                holder.binding.tvStatusBadge.setTextColor(
                    ContextCompat.getColor(ctx, R.color.blue)
                )
                holder.binding.tvStatusBadge.setBackgroundResource(R.drawable.bg_tag_blue)
                holder.binding.root.setCardBackgroundColor(
                    ContextCompat.getColor(ctx, R.color.bg)
                )
                holder.binding.viewDot.setBackgroundColor(
                    ContextCompat.getColor(ctx, R.color.blue)
                )
            }
            ClassStatus.UPCOMING -> {
                holder.binding.tvSubject.alpha = 0.8f
                holder.binding.tvStatusBadge.visibility = View.GONE
                holder.binding.viewDot.setBackgroundColor(
                    ContextCompat.getColor(ctx, R.color.text_light)
                )
            }
        }
    }

    override fun getItemCount() = entries.size
}