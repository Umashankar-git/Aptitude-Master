package com.aptitude.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class QuizActivity : AppCompatActivity() {

    private lateinit var questionText: TextView
    private lateinit var questionNumberText: TextView
    private lateinit var optionsRadioGroup: RadioGroup
    private lateinit var previousButton: Button
    private lateinit var nextButton: Button
    private lateinit var submitButton: Button

    private var questions: ArrayList<Question> = arrayListOf()
    private var currentQuestionIndex = 0
    private var selectedAnswers: ArrayList<Int> = arrayListOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        val categoryId = intent.getIntExtra("category_id", 1)
        val categoryName = intent.getStringExtra("category_name") ?: "Quiz"

        supportActionBar?.title = categoryName
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        questions = ArrayList(QuestionRepository.getQuestionsForCategory(categoryId))
        selectedAnswers = ArrayList(List(questions.size) { -1 })

        questionText = findViewById(R.id.questionText)
        questionNumberText = findViewById(R.id.questionNumberText)
        optionsRadioGroup = findViewById(R.id.optionsRadioGroup)
        previousButton = findViewById(R.id.previousButton)
        nextButton = findViewById(R.id.nextButton)
        submitButton = findViewById(R.id.submitButton)

        previousButton.setOnClickListener { showPreviousQuestion() }
        nextButton.setOnClickListener { showNextQuestion() }
        submitButton.setOnClickListener { submitQuiz() }

        displayQuestion(0)
    }

    private fun displayQuestion(index: Int) {
        if (index < 0 || index >= questions.size) return

        currentQuestionIndex = index
        val question = questions[index]

        questionNumberText.text = "Question ${index + 1} of ${questions.size}"
        questionText.text = question.questionText

        optionsRadioGroup.removeAllViews()

        question.options.forEachIndexed { optionIndex, option ->
            val radioButton = RadioButton(this)
            radioButton.text = option
            radioButton.id = optionIndex
            optionsRadioGroup.addView(radioButton)
        }

        if (selectedAnswers[index] != -1) {
            optionsRadioGroup.check(selectedAnswers[index])
        }

        previousButton.isEnabled = index > 0
        nextButton.isEnabled = index < questions.size - 1
        submitButton.visibility = if (index == questions.size - 1) Button.VISIBLE else Button.GONE
    }

    private fun saveCurrentAnswer() {
        val selectedId = optionsRadioGroup.checkedRadioButtonId
        if (selectedId != -1) {
            selectedAnswers[currentQuestionIndex] = selectedId
        }
    }

    private fun showPreviousQuestion() {
        saveCurrentAnswer()
        displayQuestion(currentQuestionIndex - 1)
    }

    private fun showNextQuestion() {
        saveCurrentAnswer()
        displayQuestion(currentQuestionIndex + 1)
    }

    private fun submitQuiz() {
        saveCurrentAnswer()

        var score = 0
        questions.forEachIndexed { index, question ->
            if (selectedAnswers[index] == question.correctOption) {
                score++
            }
        }

        val intent = Intent(this, ResultsActivity::class.java)
        intent.putExtra("score", score)
        intent.putExtra("total_questions", questions.size)
        intent.putParcelableArrayListExtra("questions", questions)
        intent.putIntegerArrayListExtra("selected_answers", selectedAnswers)
        startActivity(intent)
        finish()
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}
