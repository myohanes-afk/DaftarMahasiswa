package com.example.daftarmahasiswa.View

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.daftarmahasiswa.R
import com.example.daftarmahasiswa.db.Student

class StudentAdapter(
    private var studentList: MutableList<Student>,
    private val onDeleteClick: (Student) -> Unit,
    private val onEditClick: (Student) -> Unit
) : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    inner class StudentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNama: TextView = itemView.findViewById(R.id.tv_nama)
        val tvNim: TextView = itemView.findViewById(R.id.tv_nim)
        val ivDelete: ImageView = itemView.findViewById(R.id.iv_delete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_student, parent, false)
        return StudentViewHolder(view)
    }

    override fun getItemCount(): Int {
        return studentList.size
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val currentStudent = studentList[position]
        holder.tvNama.text = currentStudent.nama
        holder.tvNim.text = currentStudent.nim

        holder.ivDelete.setOnClickListener {
            onDeleteClick(currentStudent)
        }

        holder.itemView.setOnClickListener {
            onEditClick(currentStudent)
        }
    }

    fun setData(newStudentList: List<Student>) {
        studentList.clear()
        studentList.addAll(newStudentList)
        notifyDataSetChanged()
    }
}
