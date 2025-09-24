package com.example.cadastroclientes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cadastroclientes.data.Client
import com.example.cadastroclientes.ui.clients.ClientViewModel
import com.example.cadastroclientes.ui.clients.ClientViewModelFactory
import com.example.cadastroclientes.ui.theme.CadastroClientesTheme

class MainActivity : ComponentActivity() {

    private val clientViewModel: ClientViewModel by viewModels {
        ClientViewModelFactory((application as ClientsApplication).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CadastroClientesTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val clientList by clientViewModel.uiState.collectAsState()

                    ClientsAppScreen(
                        clientList = clientList,
                        onAddClient = { name, email ->
                            clientViewModel.addClient(name, email)
                        },
                        onFetchClients = {
                            clientViewModel.fetchClientsFromApi()
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ClientsAppScreen(
    clientList: List<Client>,
    onAddClient: (String, String) -> Unit,
    onFetchClients: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Cadastro de Clientes", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        AddClientForm(onAddClient = onAddClient)

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onFetchClients,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Buscar Clientes da API")
        }

        Spacer(modifier = Modifier.height(16.dp))

        ClientList(clientList = clientList)
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddClientForm(onAddClient: (String, String) -> Unit) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    Column {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Nome") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = {
                if (name.isNotBlank() && email.isNotBlank()) {
                    onAddClient(name, email)
                    name = ""
                    email = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Adicionar Cliente")
        }
    }
}


@Composable
fun ClientList(clientList: List<Client>) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(clientList) { client ->
            ClientCard(client)
        }
    }
}

@Composable
fun ClientCard(client: Client) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp)) {
            Text(text = "${client.id}", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = client.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(text = client.email, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}