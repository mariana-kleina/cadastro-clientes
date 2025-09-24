package com.example.cadastroclientes.data

import android.util.Log
import com.example.cadastroclientes.network.ApiService

class ClientRepository(
    private val clientDao: ClientDao,
    private val apiService: ApiService
) {
    val allClients = clientDao.getAllClients()

    suspend fun insert(client: Client) {
        clientDao.insert(client)
    }

    suspend fun refreshClientsFromServer() {
        try {
            val usersFromApi = apiService.getUsers()
            usersFromApi.forEach { userApi ->
                val client = Client(name = userApi.name, email = userApi.email)
                clientDao.insert(client)
            }
        } catch (e: Exception) {
            Log.e("ClientRepository", "Falha ao buscar dados da API", e)
        }
    }
}