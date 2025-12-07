package com.example.gestionnotesapp.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.gestionnotesapp.data.Grade
import com.example.gestionnotesapp.databinding.ItemGradeBinding

class GradeAdapter(
    private val onEdit: (Grade) -> Unit,
    private val onDelete: (Grade) -> Unit
) : RecyclerView.Adapter<GradeAdapter.Holder>() {

    private var items = listOf<Grade>()

    fun submitList(list: List<Grade>) {
        items = list
        notifyDataSetChanged()
    }

    inner class Holder(val b: ItemGradeBinding) :
        RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        return Holder(
            ItemGradeBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val grade = items[position]
        holder.b.value.text = grade.value.toString()

        holder.b.btnEdit.setOnClickListener { onEdit(grade) }
        holder.b.btnDelete.setOnClickListener { onDelete(grade) }
    }
}