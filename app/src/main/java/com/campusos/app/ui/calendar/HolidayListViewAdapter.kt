package com.campusos.app.ui.calendar

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import com.campusos.app.R
import com.campusos.app.data.model.Holiday

// EXPERIMENT 7 EP23 — Custom ListView with BaseAdapter
class HolidayListViewAdapter(
    private val context: Context,
    private val holidays: List<Holiday>
) : BaseAdapter() {

    override fun getCount() = holidays.size
    override fun getItem(position: Int) = holidays[position]
    override fun getItemId(position: Int) = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        // ViewHolder pattern for performance
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_holiday_listview, parent, false)

        val holiday = holidays[position]
        val parts = holiday.date.split(" ")

        view.findViewById<TextView>(R.id.tv_holiday_day).text =
            parts.getOrElse(1) { "" }
        view.findViewById<TextView>(R.id.tv_holiday_month).text =
            parts.getOrElse(0) { "" }
        view.findViewById<TextView>(R.id.tv_holiday_name).text = holiday.name
        view.findViewById<TextView>(R.id.tv_holiday_type).text =
            "${holiday.type} Holiday"

        return view
    }
}