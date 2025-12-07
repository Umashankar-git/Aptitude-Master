package com.aptitude.app

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ResultsAdapter(
    private val questions: ArrayList<Question>,
    private val selectedAnswers: ArrayList<Int>
) : RecyclerView.Adapter<ResultsAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_result, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val question = questions[position]
        holder.questionTextView.text = question.questionText

        val selectedAnswerIndex = selectedAnswers[position]
        val selectedAnswer = if (selectedAnswerIndex != -1 && selectedAnswerIndex < question.options.size) {
            question.options[selectedAnswerIndex]
        } else {
            "Not Answered"
        }
        holder.yourAnswerTextView.text = "Your Answer: $selectedAnswer"

        val correctAnswer = question.options[question.correctOption]
        holder.correctAnswerTextView.text = "Correct Answer: $correctAnswer"

        holder.explanationTextView.text = "Explanation: ${question.explanation}"
    }

    override fun getItemCount() = questions.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val questionTextView: TextView = itemView.findViewById(R.id.questionTextView)
        val yourAnswerTextView: TextView = itemView.findViewById(R.id.yourAnswerTextView)
        val correctAnswerTextView: TextView = itemView.findViewById(R.id.correctAnswerTextView)
        val explanationTextView: TextView = itemView.findViewById(R.id.explanationTextView)
    }
}
