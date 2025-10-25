package edu.unikom.apipublik.viewModel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.unikom.apipublik.model.ResponseUser
import edu.unikom.apipublik.repository.UserRepository
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HeroViewModel @Inject constructor(
    private val repository: UserRepository
) : ViewModel() {
    private val _users = MutableLiveData<ResponseUser?>()
    val users: LiveData<ResponseUser?> get() = _users

    fun fetchUsers() {
        viewModelScope.launch {
            try {
                val result = repository.getUsers() // return List<ResponseUser>?
                _users.postValue(result)
            } catch (e: Exception) {
                Log.e("UserViewModel", e.message ?: "Unknown error")
            }
        }
    }
}
