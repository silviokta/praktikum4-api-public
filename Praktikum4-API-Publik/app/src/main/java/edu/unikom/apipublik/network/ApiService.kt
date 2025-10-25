package edu.unikom.apipublik.network

import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import edu.unikom.apipublik.model.ResponseUser
import retrofit2.Call
import retrofit2.http.*

interface ApiService {
    @GET("/api/aa3155a2ef8443c496e8349208222943/730")
    suspend fun getListUsers(): ResponseUser
}