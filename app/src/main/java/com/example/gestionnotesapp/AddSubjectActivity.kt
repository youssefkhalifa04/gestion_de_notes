package com.example.gestionnotesapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.gestionnotesapp.data.AppStore
import com.example.gestionnotesapp.data.Subject
import com.example.gestionnotesapp.databinding.ActivityAddSubjectBinding

class AddSubjectActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddSubjectBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddSubjectBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSave.setOnClickListener {

            val name = binding.editName.text.toString()
            val coeff = binding.editCoeff.text.toString().toDoubleOrNull()

            if (name.isEmpty()) {
                Toast.makeText(this, "Nom obligatoire", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (coeff == null) {
                Toast.makeText(this, "Coefficient invalide", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val id = AppStore.generateId(AppStore.subjects)
            AppStore.subjects.add(Subject(id, name, coeff))
            AppStore.save(this)

            finish()
        }
    }
}
