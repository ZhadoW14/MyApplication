package com.example.myapplication.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.database.AppDatabase
import com.example.myapplication.model.User
import com.example.myapplication.repository.UserRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.security.MessageDigest

class UserViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: UserRepository

    init {
        val userDao = AppDatabase.getDatabase(application).userDao()
        repository = UserRepository(userDao)
    }

    /**
     * Registra un usuario solo si no existe previamente.
     * La contraseña se almacena como hash SHA-256.
     */
    fun registerUser(username: String, password: String, onResult: (Boolean, String) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            if (repository.userExists(username)) {
                // Usuario ya existe → devolvemos mensaje en Main thread
                withContext(Dispatchers.Main) {
                    onResult(false, "El usuario ya existe")
                }
            } else {
                val hashedPassword = hashPassword(password)
                repository.insert(User(username = username, password = hashedPassword))
                withContext(Dispatchers.Main) {
                    onResult(true, "Usuario registrado exitosamente")
                }
            }
        }
    }

    /**
     * Intenta hacer login con el usuario y contraseña.
     * Compara el hash de la contraseña ingresada con la almacenada.
     */
    fun loginUser(username: String, password: String, onResult: (Boolean, String) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val hashedPassword = hashPassword(password)
            val user = repository.login(username, hashedPassword)
            withContext(Dispatchers.Main) {
                if (user != null) {
                    onResult(true, "Login exitoso")
                } else {
                    onResult(false, "Usuario o contraseña incorrecta")
                }
            }
        }
    }

    /**
     * Genera un hash SHA-256 de la contraseña
     */
    private fun hashPassword(password: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hashBytes = digest.digest(password.toByteArray(Charsets.UTF_8))
        return hashBytes.joinToString("") { "%02x".format(it) }
    }
}