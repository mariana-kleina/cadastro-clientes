package com.example.cadastroclientes


import android.app.Application
import com.example.cadastroclientes.data.AppDatabase
import com.example.cadastroclientes.data.ClientRepository
import com.example.cadastroclientes.network.RetrofitInstance

class ClientsApplication : Application() {
    private val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { ClientRepository(database.clientDao(), RetrofitInstance.api) }
}