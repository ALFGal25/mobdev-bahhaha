package com.example.medremind.dashboard

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.medremind.R
import com.example.medremind.model.Medication
import com.example.medremind.model.MedicationStatus

class MedicationAdapter(
    private var medications: List<Medication>,
    private val onMarkTaken: ((Int) -> Unit)? = null
) : RecyclerView.Adapter<MedicationAdapter.MedViewHolder>() {

    inner class MedViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTime: TextView = itemView.findViewById(R.id.tvMedTime)
        val tvName: TextView = itemView.findViewById(R.id.tvMedName)
        val tvNote: TextView = itemView.findViewById(R.id.tvMedNote)  // ← added
        val tvStatus: TextView = itemView.findViewById(R.id.tvMedStatus)
        val btnTake: Button = itemView.findViewById(R.id.btnTake)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MedViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_medication, parent, false)
        return MedViewHolder(view)
    }

    override fun onBindViewHolder(holder: MedViewHolder, position: Int) {
        val med = medications[position]

        holder.tvTime.text = med.time
        holder.tvName.text = med.name
        holder.tvNote.text = "${med.dosage} · ${if (med.status == MedicationStatus.MISSED) "Missed dose" else "After meal"}"

        when (med.status) {
            MedicationStatus.TAKEN -> {
                holder.tvStatus.text = "✓ Taken"
                holder.tvStatus.setTextColor(0xFF27AE60.toInt())
                holder.tvStatus.setBackgroundColor(0xFFD6EAB8.toInt())
                holder.btnTake.visibility = View.GONE
                holder.itemView.setBackgroundColor(0xFFE8F8F0.toInt())
            }
            MedicationStatus.UPCOMING -> {
                holder.tvStatus.text = "Next"
                holder.tvStatus.setTextColor(0xFF0C457A.toInt())
                holder.tvStatus.setBackgroundColor(0xFFD6E4F7.toInt())
                holder.btnTake.visibility = View.VISIBLE
                holder.btnTake.setBackgroundColor(0xFF2563EB.toInt())
                holder.btnTake.setTextColor(0xFFFFFFFF.toInt())
                holder.btnTake.setOnClickListener { onMarkTaken?.invoke(med.id) }
                holder.itemView.setBackgroundColor(0xFFFFFFFF.toInt())
            }
            MedicationStatus.MISSED -> {
                holder.tvStatus.text = "⚠ Missed"
                holder.tvStatus.setTextColor(0xFFA32D2D.toInt())
                holder.tvStatus.setBackgroundColor(0xFFFFDCDC.toInt())
                holder.btnTake.visibility = View.GONE
                holder.itemView.setBackgroundColor(0xFFFFF0F0.toInt())
            }
        }
    }

    override fun getItemCount() = medications.size

    fun updateData(newList: List<Medication>) {
        medications = newList
        notifyDataSetChanged()
    }
}