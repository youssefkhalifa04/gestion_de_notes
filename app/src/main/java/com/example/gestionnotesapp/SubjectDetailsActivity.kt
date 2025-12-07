package com.example.gestionnotesapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.gestionnotesapp.adapters.GradeAdapter
import com.example.gestionnotesapp.data.AppStore
import com.example.gestionnotesapp.data.Grade
import com.example.gestionnotesapp.databinding.ActivitySubjectDetailsBinding

class SubjectDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySubjectDetailsBinding
    private lateinit var adapter: GradeAdapter
    private var subjectId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySubjectDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        subjectId = intent.getIntExtra("subjectId", 0)
        binding.title.text = intent.getStringExtra("subjectName")

        adapter = GradeAdapter(
            onEdit = { grade ->
                val i = Intent(this, AddGradeActivity::class.java)
                i.putExtra("subjectId", subjectId)
                i.putExtra("gradeId", grade.id)
                startActivity(i)
            },
            onDelete = { grade ->
                AppStore.grades.remove(grade)
                AppStore.save(this)
                loadGrades()
            }
        )

        binding.recyclerGrades.layoutManager = LinearLayoutManager(this)
        binding.recyclerGrades.adapter = adapter

        binding.btnAddGrade.setOnClickListener {
            val i = Intent(this, AddGradeActivity::class.java)
            i.putExtra("subjectId", subjectId)
            startActivity(i)
        }
    }

    override fun onResume() {
        super.onResume()
        loadGrades()
    }

    private fun loadGrades() {
        val list = AppStore.grades.filter { it.subjectId == subjectId }
        adapter.submitList(list)
    }
}

