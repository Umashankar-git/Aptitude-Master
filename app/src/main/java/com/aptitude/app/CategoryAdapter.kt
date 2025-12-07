package com.aptitude.app

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

class CategoryAdapter(
    private val categories: List<AptitudeCategory>,
    private val onItemClick: (AptitudeCategory) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {
    
    class CategoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val cardView: CardView = itemView.findViewById(R.id.categoryCard)
        val iconText: TextView = itemView.findViewById(R.id.categoryIcon)
        val nameText: TextView = itemView.findViewById(R.id.categoryName)
        val descText: TextView = itemView.findViewById(R.id.categoryDescription)
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_category, parent, false)
        return CategoryViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val category = categories[position]
        holder.iconText.text = category.icon
        holder.nameText.text = category.name
        holder.descText.text = category.description
        
        holder.cardView.setOnClickListener {
            onItemClick(category)
        }
    }
    
    override fun getItemCount() = categories.size
}

