package com.turkcell.libraryapp.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.turkcell.libraryapp.ui.viewmodel.AuthState
import com.turkcell.libraryapp.ui.viewmodel.AuthViewModel

@Composable
fun RegisterScreen(navController: NavController, viewModel: AuthViewModel) {
    // Ekrandaki kutucuklara yazılan metinleri hafızada tutacak değişkenler
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    // 2. ViewModel'daki AuthState'i dinle
    val authState by viewModel.authState.collectAsState()

    // 3. Başarılı olma durumunu yakala ve ekran değiştir
    LaunchedEffect(authState) {
        if (authState is AuthState.Success) {
            // Kayıt başarılıysa Giriş ekranına dön
            navController.popBackStack()
        }
    }

    // Sign Up ekran tasarımı
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Yeni Hesap Oluştur", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("E-posta Adresi") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Şifre") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Gelen duruma göre butonun yerine ne göstereceğimize karar veriyoruz
        when (authState) {
            is AuthState.Loading -> {
                // Eğer yükleniyorsa, dönen animasyonu göster
                CircularProgressIndicator()
            }
            is AuthState.Error -> {
                // Hata varsa kırmızı yazıyla hatayı göster ve butonu tekrar çiz
                val hataMesaji = (authState as AuthState.Error).message
                Text(text = hataMesaji, color = Color.Red)

                Spacer(modifier = Modifier.height(16.dp))

                Button(onClick = { viewModel.signUp(email, password) }) {
                    Text("Tekrar Dene")
                }
            }
            else -> {
                // Bekleme veya boşta durumundaysa normal butonu göster
                Button(
                    onClick = { viewModel.signUp(email, password) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Kayıt Ol")
                }
            }
        }
    }
}