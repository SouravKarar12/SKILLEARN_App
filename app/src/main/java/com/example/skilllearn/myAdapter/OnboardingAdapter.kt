package com.example.skilllearn.myAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.skilllearn.data.model.OnboardingItem
import com.example.skilllearn.databinding.ItemOnboardingBinding

class OnboardingAdapter(private val onboardingItems: List<OnboardingItem>) :
            RecyclerView.Adapter<OnboardingAdapter.OnboardingViewHolder>() {

            class OnboardingViewHolder(private val binding: ItemOnboardingBinding) :
                        RecyclerView.ViewHolder(binding.root) {

                        fun bind(onboardingItem: OnboardingItem) {
                                    binding.tvTitle.text = onboardingItem.title
                                    binding.tvDescription.text = onboardingItem.description
                                    binding.ivOnboarding.setImageResource(onboardingItem.imageRes)
                        }
            }

            override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnboardingViewHolder {
                        return OnboardingViewHolder(
                                    ItemOnboardingBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                        )
            }

            override fun onBindViewHolder(holder: OnboardingViewHolder, position: Int) {
                        holder.bind(onboardingItems[position])
            }

            override fun getItemCount(): Int = onboardingItems.size
}
