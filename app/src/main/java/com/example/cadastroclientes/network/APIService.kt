package com.example.cadastroclientes.network

import retrofit2.http.GET

interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<UserApiResponse>
}