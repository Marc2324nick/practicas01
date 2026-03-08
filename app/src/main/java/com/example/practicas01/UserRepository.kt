package com.example.practicas01

class UserRepository(private val userDao: UserDao) {

    suspend fun processAndSave(rawName: String): String {

        // 1. Limpiamos espacios
        val cleanName = rawName.trim()

        // 2. Validamos si está vacío
        if (cleanName.isEmpty()) {
            return "El nombre no puede estar vacío"
        }

        // 3. Convertimos a MAYÚSCULAS
        val upperName = cleanName.uppercase()

        // 4. Guardamos en la base de datos
        userDao.insert(User(name = upperName))

        return "Guardado como: $upperName"
    }
}