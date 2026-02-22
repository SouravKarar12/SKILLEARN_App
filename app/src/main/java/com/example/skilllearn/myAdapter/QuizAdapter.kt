package com.example.skilllearn.myAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.skilllearn.R
import com.example.skilllearn.data.model.Quiz
import com.example.skilllearn.databinding.ItemQuizQuestionBinding
import com.example.skilllearn.databinding.ItemQuizSubmitBinding

class QuizAdapter(
            private var quizList: List<Quiz>,
            private val onQuizFinished: (Int, Int) -> Unit // Callback: (Score, TotalQuestions)
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

            private var isSubmitted = false

            companion object {
                        private const val VIEW_TYPE_QUESTION = 0
                        private const val VIEW_TYPE_FOOTER = 1
            }

            fun submitList(newList: List<Quiz>) {
                        // Fix for "Default Option Selected":
                        // Ensure all questions start with -1 (Unselected) to prevent Gson defaulting to 0
                        newList.forEach { it.selectedOptionIndex = -1 }

                        quizList = newList
                        notifyDataSetChanged()
            }

            override fun getItemViewType(position: Int): Int {
                        return if (position == quizList.size) VIEW_TYPE_FOOTER else VIEW_TYPE_QUESTION
            }

            override fun getItemCount(): Int {
                        return if (quizList.isEmpty()) 0 else quizList.size + 1
            }

            override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
                        val inflater = LayoutInflater.from(parent.context)
                        return if (viewType == VIEW_TYPE_QUESTION) {
                                    val binding = ItemQuizQuestionBinding.inflate(inflater, parent, false)
                                    QuestionViewHolder(binding)
                        } else {
                                    val binding = ItemQuizSubmitBinding.inflate(inflater, parent, false)
                                    FooterViewHolder(binding)
                        }
            }

            override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
                        if (holder is QuestionViewHolder) {
                                    holder.bind(quizList[position], position)
                        } else if (holder is FooterViewHolder) {
                                    holder.bind()
                        }
            }

            // --- VIEW HOLDER: QUESTION ---
            inner class QuestionViewHolder(private val binding: ItemQuizQuestionBinding) : RecyclerView.ViewHolder(binding.root) {

                        fun bind(quiz: Quiz, position: Int) {
                                    binding.tvQuestionNumber.text = "Q${position + 1}. "
                                    binding.tvQuestionText.text = quiz.question

                                    val optionViews = listOf(binding.tvOptionA, binding.tvOptionB, binding.tvOptionC, binding.tvOptionD)

                                    // Define prefixes for options
                                    val prefixes = listOf("A. ", "B. ", "C. ", "D. ")

                                    // 1. Set Text and Visibility with Prefixes
                                    for (i in optionViews.indices) {
                                                if (i < quiz.options.size) {
                                                            // Combine prefix with option text (e.g., "A. " + "Java")
                                                            optionViews[i].text = "${prefixes[i]}${quiz.options[i]}"
                                                            optionViews[i].visibility = android.view.View.VISIBLE

                                                            // Reset background styling on bind
                                                            updateOptionBackground(optionViews[i], i, quiz)
                                                } else {
                                                            optionViews[i].visibility = android.view.View.GONE
                                                }
                                    }

                                    // 2. Click Listeners (Only allowed if NOT submitted)
                                    if (!isSubmitted) {
                                                optionViews.forEachIndexed { index, textView ->
                                                            textView.setOnClickListener {
                                                                        val previousIndex = quiz.selectedOptionIndex
                                                                        quiz.selectedOptionIndex = index

                                                                        // Notify adapter to update UI (colors) for this question
                                                                        notifyItemChanged(adapterPosition)
                                                            }
                                                }
                                    } else {
                                                optionViews.forEach { it.setOnClickListener(null) }
                                    }
                        }

                        private fun updateOptionBackground(view: TextView, index: Int, quiz: Quiz) {
                                    // 1. Start with the default unselected background
                                    // Ensure you have a drawable named 'bg_quiz_option_unselected' or 'bg_glass_inputt'
                                    var backgroundRes = R.drawable.bg_quiz_option_unselected

                                    if (!isSubmitted) {
                                                // PRE-SUBMISSION: Highlight only the user's current selection
                                                if (quiz.selectedOptionIndex == index) {
                                                            backgroundRes = R.drawable.bg_quiz_option_selected
                                                }
                                    } else {
                                                // POST-SUBMISSION: Show Correct/Wrong logic
                                                if (index == quiz.correctAnswer) {
                                                            // Correct answer is always Green
                                                            backgroundRes = R.drawable.bg_quiz_option_correct
                                                } else if (index == quiz.selectedOptionIndex && index != quiz.correctAnswer) {
                                                            // User selected this, but it was wrong -> Red
                                                            backgroundRes = R.drawable.bg_quiz_option_wrong
                                                }
                                                // Unselected wrong answers remain default
                                    }
                                    view.setBackgroundResource(backgroundRes)
                        }
            }

            // --- VIEW HOLDER: FOOTER (SUBMIT BUTTON) ---
            inner class FooterViewHolder(private val binding: ItemQuizSubmitBinding) : RecyclerView.ViewHolder(binding.root) {
                        fun bind() {
                                    if (isSubmitted) {
                                                binding.btnSubmitQuiz.text = "Show Marks"
                                    } else {
                                                binding.btnSubmitQuiz.text = "Submit Quiz"
                                    }

                                    binding.btnSubmitQuiz.setOnClickListener {
                                                if (!isSubmitted) {
                                                            // --- VALIDATION LOGIC START ---
                                                            // Check if any question has selectedOptionIndex == -1 (meaning unselected)
                                                            val hasUnansweredQuestions = quizList.any { it.selectedOptionIndex == -1 }

                                                            if (hasUnansweredQuestions) {
                                                                        Toast.makeText(
                                                                                    binding.root.context,
                                                                                    "Please answer all questions before submitting.",
                                                                                    Toast.LENGTH_SHORT
                                                                        ).show()
                                                            } else {
                                                                        // All answered, proceed to submit
                                                                        isSubmitted = true
                                                                        notifyDataSetChanged() // Refresh UI to show Green/Red colors
                                                            }
                                                            // --- VALIDATION LOGIC END ---

                                                } else {
                                                            // Already submitted, calculate score and navigate
                                                            val score = calculateScore()
                                                            onQuizFinished(score, quizList.size)
                                                }
                                    }
                        }
            }

            private fun calculateScore(): Int {
                        var score = 0
                        for (quiz in quizList) {
                                    if (quiz.selectedOptionIndex == quiz.correctAnswer) {
                                                score++
                                    }
                        }
                        return score
            }
}