package com.example.recipefinderapp

import android.os.Bundle
import android.widget.SearchView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.recipefinderapp.ui.viewmodel.MealAdapter
import com.example.recipefinderapp.ui.viewmodel.RecipeViewModel
import retrofit2.http.Query

class MainActivity : AppCompatActivity() {
    private  lateinit var viewModel: RecipeViewModel
    private  lateinit var adatper: MealAdapter



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }



        val searchView = findViewById<TextView>(R.id.searchView)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerview)

        adatper = MealAdapter(emptyList())
        recyclerView.layoutManager = LinearLayoutManager(this
        )
        recyclerView.adapter = adatper

        viewModel = ViewModelProvider(this).get(RecipeViewModel::class.java)


        viewModel.meals.observe(this){
            adatper.updateData(it)
        }

        viewModel.error.observe(this){
            Toast.makeText("","", Toast.LENGTH_LONG).show()
        }

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener){

            fun onQueryTextSubmit(query: String?): Boolean{
                if(!query.isNullOrEmpty()){
                    viewModel.searchReciepes(query)
                }
                return true
            }
        }

    }
}