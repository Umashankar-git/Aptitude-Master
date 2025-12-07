package com.aptitude.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CategoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_category)

        val categoryId = intent.getIntExtra("category_id", 1)
        val categoryName = intent.getStringExtra("category_name") ?: "Category"

        supportActionBar?.title = categoryName
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val startQuizButton: Button = findViewById(R.id.startQuizButton)
        val conceptsButton: Button = findViewById(R.id.conceptsButton)
        val questionCountText: TextView = findViewById(R.id.questionCountText)

        val questions = QuestionRepository.getQuestionsForCategory(categoryId)
        questionCountText.text = "Total Questions: ${questions.size}"

        startQuizButton.setOnClickListener {
            val intent = Intent(this, QuizActivity::class.java)
            intent.putExtra("category_id", categoryId)
            intent.putExtra("category_name", categoryName)
            startActivity(intent)
        }

        conceptsButton.setOnClickListener {
            val intent = Intent(this, ConceptActivity::class.java)
            intent.putExtra("category_id", categoryId)
            intent.putExtra("category_name", categoryName)
            startActivity(intent)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}
