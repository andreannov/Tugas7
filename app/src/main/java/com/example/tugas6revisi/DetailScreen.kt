package com.example.tugas6revisi

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DetailScreen(
    email: String?,
    nim: String?,
    nama: String?,
    alamat: String?,
    onRegisterClick: () -> Unit
) {
    val isFromLogin = email != null
    val isFromRegister = nim != null && nama != null && email != null && alamat != null

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Halaman Detail", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(32.dp))

        Card(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                if (isFromRegister) {
                    Text("Data dari Pendaftaran:", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("NIM:", style = MaterialTheme.typography.titleMedium)
                    Text(nim ?: "N/A", style = MaterialTheme.typography.bodyLarge)
                    Text("Nama:", style = MaterialTheme.typography.titleMedium)
                    Text(nama ?: "N/A", style = MaterialTheme.typography.bodyLarge)
                    Text("Alamat:", style = MaterialTheme.typography.titleMedium)
                    Text(alamat ?: "N/A", style = MaterialTheme.typography.bodyLarge)
                    Text("Email:", style = MaterialTheme.typography.titleMedium)
                    Text(email ?: "N/A", style = MaterialTheme.typography.bodyLarge)
                } else if (isFromLogin) {
                    Text("Data dari Login:", style = MaterialTheme.typography.titleMedium)
                    Text("Email: ${email ?: "N/A"}", style = MaterialTheme.typography.bodyLarge)
                } else {
                    Text("Data tidak ditemukan.", style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onRegisterClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("KEMBALI KE DAFTAR")
        }
    }
}