package com.example.gestionnotesapp.adapters
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.gestionnotesapp.data.AppStore
import com.example.gestionnotesapp.data.Subject
import com.example.gestionnotesapp.databinding.ItemSubjectBinding
import java.lang.String
import kotlin.Double
import kotlin.toString

class SubjectAdapter(
    private val onClick: (Subject) -> Unit,
    private val onDelete: (Subject) -> Unit
) : RecyclerView.Adapter<SubjectAdapter.Holder>() {

    private var items = listOf<Subject>()

    fun submitList(list: List<Subject>) {
        items = list
        notifyDataSetChanged()
    }

    inner class Holder(val b: ItemSubjectBinding) :
        RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        return Holder(
            ItemSubjectBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val item = items[position]
        val grades = AppStore.grades.filter { it.subjectId == item.id }
        val avg = if (grades.isEmpty()) 0.0 else grades.sumOf { it.value * it.coefficient } / grades.sumOf { it.coefficient }

        holder.b.title.text = item.name
        holder.b.gradeCount.text = "Total grades: ${grades.size}"
        holder.b.gradeAvg.text = "Avg: ${avg.toString()}"
        holder.b.root.setOnClickListener { onClick(item) }
        holder.b.btnDelete.setOnClickListener { onDelete(item) }
    }
}
