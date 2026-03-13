package com.example.myapplication.repository

import com.example.myapplication.database.UserDao
import com.example.myapplication.model.User

class UserRepository(private val userDao: UserDao) {

    // Inserta un usuario en la base de datos
    suspend fun insert(user: User) {
        userDao.insert(user)
    }

    // Login: retorna el usuario si las credenciales son correctas
    suspend fun login(username: String, password: String): User? {
        return userDao.getUser(username, password)
    }

    // Verifica si un usuario ya existe por nombre de usuario
    suspend fun userExists(username: String): Boolean {
        return userDao.getUserByUsername(username) != null
    }
}