package com.aptitude.app

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var welcomeTitle: TextView
    private lateinit var welcomeSubtitle: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        welcomeTitle = findViewById(R.id.welcomeTitle)
        welcomeSubtitle = findViewById(R.id.welcomeSubtitle)
        recyclerView = findViewById(R.id.categoriesRecyclerView)

        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        welcomeTitle.startAnimation(fadeIn)
        welcomeSubtitle.startAnimation(fadeIn)
        recyclerView.startAnimation(fadeIn)

        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val categories = QuestionRepository.getCategories()
        val adapter = CategoryAdapter(categories) { category ->
            val intent = Intent(this, CategoryActivity::class.java)
            intent.putExtra("category_id", category.id)
            intent.putExtra("category_name", category.name)
            startActivity(intent)
        }

        recyclerView.layoutManager = GridLayoutManager(this, 2)
        recyclerView.adapter = adapter
    }
}
