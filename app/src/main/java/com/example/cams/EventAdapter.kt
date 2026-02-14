package com.example.cams

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class EventAdapter(private val eventList: List<Event>) :
    RecyclerView.Adapter<EventAdapter.EventViewHolder>() {

    class EventViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvType: TextView = itemView.findViewById(R.id.tvEventType)
        val tvTitle: TextView = itemView.findViewById(R.id.tvEventTitle)
        val tvDesc: TextView = itemView.findViewById(R.id.tvEventDesc)
        val tvDate: TextView = itemView.findViewById(R.id.tvEventDate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EventViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_event, parent, false)
        return EventViewHolder(view)
    }

    override fun onBindViewHolder(holder: EventViewHolder, position: Int) {
        val event = eventList[position]
        holder.tvType.text = event.type
        holder.tvTitle.text = event.title
        holder.tvDesc.text = event.description
        holder.tvDate.text = event.date
    }

    override fun getItemCount(): Int = eventList.size
}
