package com.campusos.app.ui.calendar

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.campusos.app.R
import com.campusos.app.data.model.Exam
import com.campusos.app.data.model.ExtraClass
import com.campusos.app.data.model.Holiday
import com.campusos.app.databinding.ItemCalendarEventBinding

// ─── Holiday Adapter ───────────────────────────────────────────
class HolidayAdapter(private val items: List<Holiday>) :
    RecyclerView.Adapter<HolidayAdapter.VH>() {

    inner class VH(val b: ItemCalendarEventBinding) :
        RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = VH(
        ItemCalendarEventBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
    )

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        val ctx = holder.itemView.context
        val parts = item.date.split(" ")

        holder.b.tvDateDay.text = parts.getOrElse(1) { "" }
        holder.b.tvDateMonth.text = parts.getOrElse(0) { "" }
        holder.b.tvEventTitle.text = item.name
        holder.b.tvEventSub.text = "${item.type} Holiday"
        holder.b.tvDateDay.setTextColor(
            ContextCompat.getColor(ctx, R.color.green)
        )
        holder.b.cardDate.setCardBackgroundColor(
            ContextCompat.getColor(ctx, R.color.green_light)
        )
    }

    override fun getItemCount() = items.size
}

// ─── Extra Class Adapter ───────────────────────────────────────
class ExtraClassAdapter(private val items: List<ExtraClass>) :
    RecyclerView.Adapter<ExtraClassAdapter.VH>() {

    inner class VH(val b: ItemCalendarEventBinding) :
        RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = VH(
        ItemCalendarEventBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
    )

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        val ctx = holder.itemView.context
        val parts = item.date.split(" ")

        holder.b.tvDateDay.text = parts.getOrElse(1) { "" }
        holder.b.tvDateMonth.text = parts.getOrElse(0) { "" }
        holder.b.tvEventTitle.text = item.subject
        holder.b.tvEventSub.text = "${item.time} · ${item.faculty}"
        holder.b.tvDateDay.setTextColor(
            ContextCompat.getColor(ctx, R.color.blue)
        )
        holder.b.cardDate.setCardBackgroundColor(
            ContextCompat.getColor(ctx, R.color.blue_light)
        )
    }

    override fun getItemCount() = items.size
}

// ─── Exam Adapter ──────────────────────────────────────────────
class ExamAdapter(private val items: List<Exam>) :
    RecyclerView.Adapter<ExamAdapter.VH>() {

    inner class VH(val b: ItemCalendarEventBinding) :
        RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = VH(
        ItemCalendarEventBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
    )

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        val ctx = holder.itemView.context
        val parts = item.date.split(" ")

        holder.b.tvDateDay.text = parts.getOrElse(1) { "" }
        holder.b.tvDateMonth.text = parts.getOrElse(0) { "" }
        holder.b.tvEventTitle.text = item.subject
        holder.b.tvEventSub.text = item.type
        holder.b.tvDateDay.setTextColor(
            ContextCompat.getColor(ctx, R.color.red)
        )
        holder.b.cardDate.setCardBackgroundColor(
            ContextCompat.getColor(ctx, R.color.red_light)
        )
    }

    override fun getItemCount() = items.size
}