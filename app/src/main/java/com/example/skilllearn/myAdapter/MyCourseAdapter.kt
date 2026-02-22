package com.example.skilllearn.myAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.skilllearn.databinding.ItemEnrolledCourseBinding
import com.example.skilllearn.utils.LocalEnrolledCourse

class MyCourseAdapter(
            private var enrolledList: List<LocalEnrolledCourse>,
            private val onItemClick: (String) -> Unit // Pass Course ID
) : RecyclerView.Adapter<MyCourseAdapter.MyCourseViewHolder>() {

            inner class MyCourseViewHolder(val binding: ItemEnrolledCourseBinding) :
                        RecyclerView.ViewHolder(binding.root)

            override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyCourseViewHolder {
                        val binding = ItemEnrolledCourseBinding.inflate(
                                    LayoutInflater.from(parent.context), parent, false
                        )
                        return MyCourseViewHolder(binding)
            }

            override fun onBindViewHolder(holder: MyCourseViewHolder, position: Int) {
                        val course = enrolledList[position]

                        holder.binding.apply {
                                    // Row Number (Position + 1)
                                    tvRowNumber.text = String.format("%02d", position + 1)

                                    tvCourseTitle.text = course.title

                                    Glide.with(ivCourseThumbnail.context)
                                                .load(course.thumbnail)
                                                .into(ivCourseThumbnail)

                                    root.setOnClickListener {
                                                onItemClick(course.courseId)
                                    }
                        }
            }

            override fun getItemCount(): Int = enrolledList.size

            fun submitList(newList: List<LocalEnrolledCourse>) {
                        enrolledList = newList
                        notifyDataSetChanged()
            }
}