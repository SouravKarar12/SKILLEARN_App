package com.example.skilllearn.myAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.skilllearn.data.model.Lesson
import com.example.skilllearn.databinding.ItemLessonBinding

class LessonAdapter(
            private var lessons: List<Lesson>,
            private val onLessonClicked: (String) -> Unit
) : RecyclerView.Adapter<LessonAdapter.LessonViewHolder>() {

            inner class LessonViewHolder(val binding: ItemLessonBinding) : RecyclerView.ViewHolder(binding.root)

            override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LessonViewHolder {
                        val binding = ItemLessonBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                        return LessonViewHolder(binding)
            }

            override fun onBindViewHolder(holder: LessonViewHolder, position: Int) {
                        val lesson = lessons[position]

                        holder.binding.apply {
                                    // Convert Integer order to String for TextView
                                    tvLessonNumber.text = lesson.order.toString()
                                    tvLessonTitle.text = lesson.title

                                    // Handle Click: Pass the video URL to the fragment
                                    root.setOnClickListener {
                                                onLessonClicked(lesson.videoUrl)
                                    }
                        }
            }

            override fun getItemCount(): Int = lessons.size

            fun updateList(newLessons: List<Lesson>) {
                        lessons = newLessons
                        notifyDataSetChanged()
            }
}
