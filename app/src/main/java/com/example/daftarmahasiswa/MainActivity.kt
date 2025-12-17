package com.example.daftarmahasiswa

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.daftarmahasiswa.View.StudentAdapter
import com.example.daftarmahasiswa.db.AppDatabase
import com.example.daftarmahasiswa.db.Student
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private lateinit var studentAdapter: StudentAdapter
    private lateinit var etNama: EditText
    private lateinit var etNim: EditText
    private lateinit var btnSave: Button
    private lateinit var recyclerView: RecyclerView

    private var studentId: Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = AppDatabase.getDatabase(this)

        etNama = findViewById(R.id.etNama)
        etNim = findViewById(R.id.etNim)
        btnSave = findViewById(R.id.btnSave)
        recyclerView = findViewById(R.id.rvStudents)

        studentAdapter = StudentAdapter(mutableListOf(),
            onDeleteClick = { student ->
                deleteStudent(student)
            },
            onEditClick = { student ->
                prepareUpdate(student)
            }
        )

        recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = studentAdapter
        }

        loadData()

        btnSave.setOnClickListener {
            val nama = etNama.text.toString()
            val nim = etNim.text.toString()

            if (studentId == null) {
                val newStudent = Student(nama = nama, nim = nim)
                lifecycleScope.launch {
                    db.studentDao().insertStudent(newStudent)
                    loadData()
                    clearForm()
                }
            } else {
                val studentToUpdate = Student(id = studentId!!, nama = nama, nim = nim)
                lifecycleScope.launch {
                    db.studentDao().updateStudent(studentToUpdate)
                    loadData()
                    clearForm()
                    btnSave.text = "Simpan"
                    studentId = null
                }
            }
        }
    }

    private fun loadData() {
        lifecycleScope.launch {
            val students = db.studentDao().getAllStudents()
            studentAdapter.setData(students)
        }
    }

    private fun deleteStudent(student: Student) {
        lifecycleScope.launch {
            db.studentDao().deleteStudent(student)
            loadData()
        }
    }

    private fun prepareUpdate(student: Student) {
        studentId = student.id
        etNama.setText(student.nama)
        etNim.setText(student.nim)
        btnSave.text = "Update"
    }

    private fun clearForm() {
        etNama.text.clear()
        etNim.text.clear()
    }
}
