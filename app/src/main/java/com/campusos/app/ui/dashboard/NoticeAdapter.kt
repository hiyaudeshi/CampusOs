package com.campusos.app.ui.dashboard

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.campusos.app.databinding.ItemNoticeBinding

data class Notice(val title: String, val body: String)

// EXPERIMENT 9 EP26 — Adapter for API data
class NoticeAdapter(private val notices: List<Notice>) :
    RecyclerView.Adapter<NoticeAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemNoticeBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(
            ItemNoticeBinding.inflate(
                LayoutInflater.from(parent.context), parent, false
            )
        )

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.binding.tvNoticeTitle.text = notices[position].title
        holder.binding.tvNoticeBody.text = notices[position].body
    }

    override fun getItemCount() = notices.size
}