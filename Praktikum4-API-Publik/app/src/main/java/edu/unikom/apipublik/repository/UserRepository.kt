package edu.unikom.apipublik.repository

import edu.unikom.apipublik.model.ResponseUser
import edu.unikom.apipublik.network.ApiService
import javax.inject.Inject

class UserRepository @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun getUsers() : ResponseUser {
        val response = apiService.getListUsers()
        return response
    }
}
