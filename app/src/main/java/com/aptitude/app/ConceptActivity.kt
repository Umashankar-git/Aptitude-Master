package com.aptitude.app

import android.os.Build
import android.os.Bundle
import android.text.Html
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConceptActivity : AppCompatActivity() {

    private lateinit var conceptTitle: TextView
    private lateinit var conceptContent: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_concept)

        conceptTitle = findViewById(R.id.conceptTitle)
        conceptContent = findViewById(R.id.conceptContent)

        val categoryId = intent.getIntExtra("category_id", 0)
        val categoryName = intent.getStringExtra("category_name")

        conceptTitle.text = categoryName
        
        val conceptText = QuestionRepository.getConceptForCategory(categoryId)
        
        // Use fromHtml to render basic HTML tags for better formatting.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            conceptContent.text = Html.fromHtml(conceptText, Html.FROM_HTML_MODE_LEGACY)
        } else {
            @Suppress("DEPRECATION")
            conceptContent.text = Html.fromHtml(conceptText)
        }
    }
}
