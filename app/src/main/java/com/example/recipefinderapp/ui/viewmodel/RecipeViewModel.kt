package com.example.recipefinderapp.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipefinderapp.data.model.Meal
import com.example.recipefinderapp.repository.ReciepiRepository
import kotlinx.coroutines.launch

class RecipeViewModel: ViewModel() {
    private val reciepiRepository = ReciepiRepository()

    private val  _meals = MutableLiveData<List<Meal>?>()
    val meals : LiveData<List<Meal>?> =  _meals

    private val _error = MutableLiveData<String>()
    val error : LiveData<String> = _error


    fun searchReciepes(query: String){
        viewModelScope.launch {
            try {
                val response = reciepiRepository.searchMeal(query )
                if(response.meals!=null){
                    _meals.value = response.meals

                }
                else{
                    _error.value = "No reciepe found"
                }
            }
            catch (e: Exception){
                _error.value = e.message

            }
        }
    }
}