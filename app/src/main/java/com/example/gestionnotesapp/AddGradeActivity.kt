package com.example.gestionnotesapp


import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.gestionnotesapp.data.AppStore
import com.example.gestionnotesapp.data.Grade
import com.example.gestionnotesapp.databinding.ActivityAddGradeBinding

class AddGradeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddGradeBinding
    private var subjectId = 0
    private var gradeId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddGradeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        subjectId = intent.getIntExtra("subjectId", 0)
        gradeId = intent.getIntExtra("gradeId", -1)

        if (gradeId != -1)
            binding.btnSave.text = "Modifier"

        binding.btnSave.setOnClickListener {

            val value = binding.editValue.text.toString().toDoubleOrNull()
            var coeff = binding.editCoefficient.text.toString().toDoubleOrNull()

            if (value == null) {
                Toast.makeText(this, "Valeur invalide", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (coeff == null) {
                Toast.makeText(this, "Coefficient invalide", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (gradeId == -1) {
                // New grade
                val id = AppStore.generateId(AppStore.grades)
                AppStore.grades.add(Grade(id, subjectId, value, coeff))
            } else {
                // Update existing grade
                val g = AppStore.grades.first { it.id == gradeId }
                val idx = AppStore.grades.indexOf(g)
                AppStore.grades[idx] = Grade(gradeId, subjectId, value, coeff)
            }

            AppStore.save(this)

            finish()
        }
    }
}