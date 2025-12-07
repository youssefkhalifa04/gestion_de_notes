package com.example.gestionnotesapp.data



import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

object AppStore {

    private const val PREF = "notes_store"
    private const val KEY_DATA = "data"

    // DATA STRUCTURE
    var subjects = mutableListOf<Subject>()
    var grades = mutableListOf<Grade>()

    fun load(context: Context) {
        val prefs = context.getSharedPreferences(PREF, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_DATA, null) ?: return

        val root = JSONObject(json)

        // Load subjects
        val subjectsJson = root.getJSONArray("subjects")
        subjects.clear()
        for (i in 0 until subjectsJson.length()) {
            val s = subjectsJson.getJSONObject(i)
            subjects.add(
                Subject(
                    id = s.getInt("id"),
                    name = s.getString("name"),
                    coeff = s.optDouble("coeff", 1.0)
                )
            )
        }

        // Load grades
        val gradesJson = root.getJSONArray("grades")
        grades.clear()
        for (i in 0 until gradesJson.length()) {
            val g = gradesJson.getJSONObject(i)
            grades.add(
                Grade(
                    id = g.getInt("id"),
                    subjectId = g.getInt("subjectId"),
                    value = g.getDouble("value"),
                    coefficient = g.optDouble("coefficient", 1.0)
                )
            )
        }
    }

    fun save(context: Context) {
        val prefs = context.getSharedPreferences(PREF, Context.MODE_PRIVATE)

        val root = JSONObject()
        val subjectsArray = JSONArray()
        val gradesArray = JSONArray()

        subjects.forEach {
            subjectsArray.put(
                JSONObject().apply {
                    put("id", it.id)
                    put("name", it.name)
                    put("coeff", it.coeff)
                }
            )
        }

        grades.forEach {
            gradesArray.put(
                JSONObject().apply {
                    put("id", it.id)
                    put("subjectId", it.subjectId)
                    put("value", it.value)
                    put("coefficient", it.coefficient)
                }
            )
        }



        root.put("subjects", subjectsArray)
        root.put("grades", gradesArray)

        prefs.edit().putString(KEY_DATA, root.toString()).apply()
    }

    fun generateId(list: List<Any>) = (list.size + 1)
}
