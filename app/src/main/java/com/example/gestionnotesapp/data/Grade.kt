package com.example.gestionnotesapp.data


data class Grade(
    val id: Int,
    val subjectId: Int,
    val value: Double,
    val coefficient: Double = 1.0
)