package com.aptitude.app

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class FormulaActivity : AppCompatActivity() {

    private lateinit var formulaTitle: TextView
    private lateinit var formulaContent: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_formula)

        formulaTitle = findViewById(R.id.formulaTitle)
        formulaContent = findViewById(R.id.formulaContent)

        val categoryId = intent.getIntExtra("category_id", 0)
        val categoryName = intent.getStringExtra("category_name")

        formulaTitle.text = categoryName
        formulaContent.text = QuestionRepository.getConceptForCategory(categoryId)
    }
}
