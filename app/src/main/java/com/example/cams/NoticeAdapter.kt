package com.example.cams

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.cams.R


class NoticeAdapter(private val notices: List<Notice>) :
    RecyclerView.Adapter<NoticeAdapter.NoticeViewHolder>() {

    class NoticeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNoticeType: TextView = itemView.findViewById(R.id.tvNoticeType)
        val tvEventFlag: TextView = itemView.findViewById(R.id.tvEventFlag)
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvDescription: TextView = itemView.findViewById(R.id.tvDescription)
        val tvLink: TextView = itemView.findViewById(R.id.tvLink)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoticeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_notice, parent, false)
        return NoticeViewHolder(view)
    }

    override fun onBindViewHolder(holder: NoticeViewHolder, position: Int) {
        val notice = notices[position]
        holder.tvNoticeType.text = notice.noticeType
        holder.tvTitle.text = notice.title
        holder.tvDescription.text = notice.description

        // Event flag
        holder.tvEventFlag.visibility = if (notice.isEvent) View.VISIBLE else View.GONE

        // External link
        if (!notice.externalLink.isNullOrEmpty()) {
            holder.tvLink.visibility = View.VISIBLE
            holder.tvLink.setOnClickListener {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(notice.externalLink))
                holder.itemView.context.startActivity(intent)
            }
        } else {
            holder.tvLink.visibility = View.GONE
        }
    }

    override fun getItemCount(): Int = notices.size
}
