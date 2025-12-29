package edu.iu.luddy.capstonec323

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class WorkoutAdapter (
    private val items: List<Map<String, Any>>,
    private val onDeleteClicked: (String) -> Unit
) : RecyclerView.Adapter<WorkoutAdapter.WorkoutViewHolder>(){


    class WorkoutViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView){
        val infoTV: TextView = itemView.findViewById(R.id.tvWorkoutInfo)
        val deleteBTN: Button = itemView.findViewById(R.id.btnDelete)
    }



    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WorkoutViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.workout_item, parent, false)
        return WorkoutViewHolder(view)

    }

    override fun onBindViewHolder(holder: WorkoutViewHolder, position: Int) {
        val workout = items[position]
        val type = workout["type"]?.toString() ?: "Workout"
        val duration = workout["duration"]?.toString() ?: "0"
        val id = workout["id"]?.toString() ?: ""

        holder.infoTV.text = "$type: $duration minutes"

        holder.deleteBTN.setOnClickListener {
            if (id.isNotBlank()) onDeleteClicked(id)
        }


    }

    override fun getItemCount(): Int {
        return items.size
    }
}