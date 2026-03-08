package com.example.practicas01

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class UserViewModel(private val repository: UserRepository) : ViewModel() {

    val resultMessage = MutableLiveData<String>()

    fun onSaveUser(name: String) {
        viewModelScope.launch {
            val response = repository.processAndSave(name)
            resultMessage.value = response
        }
    }
}