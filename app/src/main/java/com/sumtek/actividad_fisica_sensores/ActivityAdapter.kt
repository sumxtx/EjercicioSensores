package com.sumtek.actividad_fisica_sensores

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ActivityAdapter(private var sessions: List<ActivitySession>) :
    RecyclerView.Adapter<ActivityAdapter.ActivityViewHolder>(){

    class ActivityViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvItemName)
        val tvDuration: TextView = view.findViewById(R.id.tvItemDuration)
        val tvDate: TextView = view.findViewById(R.id.tvItemDate)
        val tvType: TextView = view.findViewById(R.id.tvItemType)

        fun bind(session: ActivitySession){
            tvName.text = session.nombre
            tvDuration.text = "${session.duration} min"
            tvDate.text = session.fecha.toString()
            tvType.text = session.tipo
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ActivityViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_activity_session, parent, false)
        return ActivityViewHolder(view)
    }

    override fun onBindViewHolder(holder: ActivityViewHolder, position: Int){
        holder.bind(sessions[position])
    }

    override fun getItemCount(): Int {
        return sessions.size
    }

    fun submitList(newList: List<ActivitySession>){
        sessions = newList
        notifyDataSetChanged()
    }
}
