package com.campusos.app.ui.canteen

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.campusos.app.data.model.MenuItem
import com.campusos.app.databinding.ItemMenuBinding

class MenuAdapter(
    private var allItems: MutableList<MenuItem>,
    private val onAddClick: (MenuItem) -> Unit
) : RecyclerView.Adapter<MenuAdapter.ViewHolder>() {

    private var filteredItems: MutableList<MenuItem> = allItems.toMutableList()

    inner class ViewHolder(val binding: ItemMenuBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMenuBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = filteredItems[position]

        holder.binding.tvEmoji.text = item.emoji
        holder.binding.tvName.text = item.name
        holder.binding.tvCategory.text = item.category
        holder.binding.tvPrice.text = "₹${item.price}"
        holder.binding.btnAdd.isEnabled = item.available
        holder.binding.btnAdd.text = if (item.available) "+ Add" else "Unavailable"
        holder.binding.btnAdd.alpha = if (item.available) 1f else 0.5f
        holder.itemView.alpha = if (item.available) 1f else 0.55f

        holder.binding.btnAdd.setOnClickListener {
            if (item.available) onAddClick(item)
        }
    }

    override fun getItemCount() = filteredItems.size

    fun filter(category: String) {
        filteredItems = if (category == "All") allItems.toMutableList()
        else allItems.filter { it.category == category }.toMutableList()
        notifyDataSetChanged()
    }
}