package com.example.gestionnotesapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.gestionnotesapp.adapters.SubjectAdapter
import com.example.gestionnotesapp.data.AppStore
import com.example.gestionnotesapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: SubjectAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        AppStore.load(this)

        adapter = SubjectAdapter({ subject ->
            val i = Intent(this, SubjectDetailsActivity::class.java)
            i.putExtra("subjectId", subject.id)
            i.putExtra("subjectName", subject.name)
            startActivity(i)
        }, { subject ->
            // onDelete
            AlertDialog.Builder(this)
                .setTitle("Supprimer matiere")
                .setMessage("Êtes vous sure de supprimer cette matiere?")
                .setPositiveButton("Oui") { _, _ ->
                    AppStore.grades.removeAll { it.subjectId == subject.id }
                    AppStore.subjects.remove(subject)
                    AppStore.save(this)
                    onResume()
                }
                .setNegativeButton("Non", null)
                .show()
        })

        binding.recyclerSubjects.layoutManager = LinearLayoutManager(this)
        binding.recyclerSubjects.adapter = adapter

        binding.btnAddSubject.setOnClickListener {
            startActivity(Intent(this, AddSubjectActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        adapter.submitList(AppStore.subjects)

        // Calculate total average
        var totalWeightedAvg = 0.0
        var totalCoeff = 0.0

        AppStore.subjects.forEach { subject ->
            val grades = AppStore.grades.filter { it.subjectId == subject.id }
            val subjectAvg = if (grades.isEmpty()) 0.0 else grades.sumOf { it.value * it.coefficient } / grades.sumOf { it.coefficient }
            totalWeightedAvg += subjectAvg * subject.coeff
            totalCoeff += subject.coeff
        }

        val finalAvg = if (totalCoeff == 0.0) 0.0 else totalWeightedAvg / totalCoeff
        binding.totalAvg.text = "Moyenne: ${String.format("%.2f", finalAvg)}"
    }
}
