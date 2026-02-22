package com.example.skilllearn.myAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.skilllearn.data.model.ProgressItem
import com.example.skilllearn.databinding.ItemProgressBinding

class ProgressAdapter(
            private var progressList: List<ProgressItem>
) : RecyclerView.Adapter<ProgressAdapter.ProgressViewHolder>() {

            /**
             * Update the list data and refresh the RecyclerView
             */
            fun submitList(newList: List<ProgressItem>) {
                        progressList = newList
                        notifyDataSetChanged()
            }

            override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProgressViewHolder {
                        val binding = ItemProgressBinding.inflate(
                                    LayoutInflater.from(parent.context),
                                    parent,
                                    false
                        )
                        return ProgressViewHolder(binding)
            }

            override fun onBindViewHolder(holder: ProgressViewHolder, position: Int) {
                        holder.bind(progressList[position], position)
            }

            override fun getItemCount(): Int = progressList.size

            inner class ProgressViewHolder(private val binding: ItemProgressBinding) :
                        RecyclerView.ViewHolder(binding.root) {

                        fun bind(item: ProgressItem, position: Int) {
                                    binding.apply {
                                                // 1. Serial Number (Position starts at 0, so we add 1)
                                                tvSerialNo.text = (position + 1).toString()

                                                // 2. Course Name
                                                tvCourseName.text = item.courseName

                                                // 3. Quiz Score (e.g., "8/10" or "Not attempted")
                                                tvQuizScore.text = item.score

                                                // Optional: Change score color based on completion
                                                if (item.score == "Not attempted") {
                                                            tvQuizScore.setTextColor(android.graphics.Color.GRAY)
                                                } else {
                                                            // Keep your default green/white color from XML
                                                            tvQuizScore.setTextColor(android.graphics.Color.parseColor("#00C896"))
                                                }
                                    }
                        }
            }
}