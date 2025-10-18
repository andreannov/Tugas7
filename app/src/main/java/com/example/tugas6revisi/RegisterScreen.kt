package com.example.tugas6revisi

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun RegisterScreen(
    viewModel: AuthViewModel,
    onSaveClick: () -> Unit,
    onLoginClick: () -> Unit
) {

    val uiState by viewModel.registerUiState.collectAsState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Halaman Pendaftaran", fontSize = 24.sp)
        Spacer(modifier = Modifier.height(32.dp))
        OutlinedTextField(
            value = uiState.nim,
            onValueChange = { viewModel.onRegisterNimChanged(it) },
            label = { Text("NIM") }
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = uiState.nama,
            onValueChange = { viewModel.onRegisterNamaChanged(it) },
            label = { Text("Nama Lengkap") }
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = uiState.email,
            onValueChange = { viewModel.onRegisterEmailChanged(it) },
            label = { Text("Email") }
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = uiState.alamat,
            onValueChange = { viewModel.onRegisterAlamatChanged(it) },
            label = { Text("Alamat") }
        )
        Spacer(modifier = Modifier.height(32.dp))
        Button(
            onClick = onSaveClick
        ) {
            Text("SIMPAN")
        }

        Spacer(modifier = Modifier.height(8.dp))

        TextButton(onClick = onLoginClick) {
            Text("Sudah punya akun? Login di sini")
        }
    }
}