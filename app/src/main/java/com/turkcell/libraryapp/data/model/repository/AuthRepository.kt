package com.turkcell.libraryapp.data.model.repository

import kotlinx.coroutines.delay
import kotlin.random.Random

//Class dosyası açtık çünkü arka planda çalışacak mantık ve veri depoları sınıf (class) olarak oluşturulur.
class AuthRepository { //Bu dosyada giriş işlemlerini kontrol ediyoruz.

    suspend fun signIn(email: String, password: String) : Result<Unit> = runCatching {
        //Fake giriş işlemi
        delay(2000) //dışarıya istek atıyormuş gibi

        val isSuccess = Random.nextBoolean() // %50 %50

        if (isSuccess)
            Unit
        else
            throw Exception("Fake login failed")
    }

    //Sign up fonksiyonu
    suspend fun signUp(email: String, password: String) : Result<Unit> = runCatching {
        delay(2000)

        val isSuccess = Random.nextBoolean()

        if(isSuccess)
            Unit
        else
            throw Exception("Bir sorun oluştu.")
    }
}