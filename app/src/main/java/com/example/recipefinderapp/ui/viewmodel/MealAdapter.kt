package com.example.recipefinderapp.ui.viewmodel

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.recipefinderapp.R
import com.example.recipefinderapp.data.model.Meal

class MealAdapter(private var meal: List<Meal>)

    : RecyclerView.Adapter<MealAdapter.MyViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyViewHolder {
      val view = LayoutInflater.from(parent.context).inflate(R.layout.item,parent,false)
        return MyViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: MyViewHolder,
        position: Int
    ) {
        val meals = meal[position]
        holder.mealName.text = meals.strMeal
        holder.mealdesc.text = meals.strInstructions.take(100)+".."
        Glide.with(holder.itemView.context).load(meals.strMealThumb).into(holder.mealImage)
    }

    override fun getItemCount(): Int {
       return meal.size
    }

    inner class MyViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val mealImage = itemView.findViewById<ImageView>(R.id.mealImage)
        val mealName = itemView.findViewById<TextView>(R.id.mealname)
        val mealdesc = itemView.findViewById<TextView>(R.id.mealdesc)



    }

    fun updateData(newList: List<Meal>?){
        meal = newList
        notifyDataSetChanged()
    }


}