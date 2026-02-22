package com.example.skilllearn.myAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.skilllearn.R // Make sure to import R
import com.example.skilllearn.data.model.Course
import com.example.skilllearn.databinding.ItemCourseBinding

class CourseAdapter(
            private var courseList: List<Course>,
            private val onItemClick: (Course) -> Unit
) : RecyclerView.Adapter<CourseAdapter.CourseViewHolder>() {

            inner class CourseViewHolder(val binding: ItemCourseBinding) : RecyclerView.ViewHolder(binding.root)

            override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CourseViewHolder {
                        val binding = ItemCourseBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                        return CourseViewHolder(binding)
            }

            override fun onBindViewHolder(holder: CourseViewHolder, position: Int) {
                        val course = courseList[position]

                        holder.binding.apply {
                                    tvCourseTitle.text = course.title
                                    tvCourseLevel.text =  course.level
                                    tvCourseDescription.text = course.shortDescription
                                    tvCoursePrice.text = "Rs.${course.price}"

                                    Glide.with(ivCourseThumbnail.context)
                                                .load(course.thumbnail) .into(ivCourseThumbnail)

                                    root.setOnClickListener {
                                                onItemClick(course)
                                    }
                        }
            }

            override fun getItemCount(): Int = courseList.size

            fun updateList(newList: List<Course>) {
                        courseList = newList
                        notifyDataSetChanged()
            }
}
