package com.turkcell.libraryapp.ui.viewmodel

import androidx.compose.ui.semantics.Role
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.turkcell.libraryapp.data.model.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/* Ekrandaki tıklamaları dinlemek, arka plandaki işlemleri yönetmek ve ekrana "Şu an bekle",
"Giriş başarılı" veya "Hata var" diyerek ne çizeceğini söylemek */
//Repository ile haberleşir.

//Sistem bu 4 ünden birinde olabilir.
sealed class AuthState { //içinde bulunduğu durumları önceden tanımladık.
    object Idle : AuthState()
    object Loading: AuthState()
    data class Success(val role: String) : AuthState()
    data class Error(val message: String) : AuthState()
}


class AuthViewModel : ViewModel()
{
    private val repository = AuthRepository()//AuthRepository'i buraya bağladık ki yeri gelince ona emir verebilelim

    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState;

    fun signIn(email: String, password: String)
    {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            repository
                .signIn(email, password)
                .onSuccess { result -> _authState.value = AuthState.Success("student") }
                .onFailure { ex -> _authState.value =
                    AuthState.Error(ex.message ?: "Giriş Başarısız")
                }
        }
    }

    // Sign up fonksiyonunu tanımladım
    fun signUp(email: String, password: String)
    {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            repository
                .signUp(email, password)
                .onSuccess { result -> _authState.value = AuthState.Success("new_user") }
                .onFailure { ex -> _authState.value = AuthState.Error(ex.message ?: "Bir sorun oluştu.") }
        }
    }
}