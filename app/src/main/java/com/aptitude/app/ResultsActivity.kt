package com.aptitude.app

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ResultsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_results)

        val score = intent.getIntExtra("score", 0)
        val totalQuestions = intent.getIntExtra("total_questions", 0)
        val questions = intent.getParcelableArrayListExtra<Question>("questions")
        val selectedAnswers = intent.getIntegerArrayListExtra("selected_answers")

        val scoreTextView: TextView = findViewById(R.id.scoreTextView)
        scoreTextView.text = "You scored $score out of $totalQuestions"

        if (questions != null && selectedAnswers != null) {
            val resultsRecyclerView: RecyclerView = findViewById(R.id.resultsRecyclerView)
            resultsRecyclerView.layoutManager = LinearLayoutManager(this)
            resultsRecyclerView.adapter = ResultsAdapter(questions, selectedAnswers)
        } else {
            // Handle the error case where data is not passed correctly
            scoreTextView.text = "Error: Could not load results."
        }
    }
}
