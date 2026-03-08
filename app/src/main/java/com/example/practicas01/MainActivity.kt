package com.example.practicas01

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModelProvider

class MainActivity : ComponentActivity() {

    private lateinit var viewModel: UserViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Inicializar base de datos y repositorio
        val database = AppDatabase.getDatabase(this)
        val repository = UserRepository(database.userDao())

        // 2. Crear ViewModel con factory para pasar el repositorio
        viewModel = ViewModelProvider(this, object : ViewModelProvider.Factory {
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                if (modelClass.isAssignableFrom(UserViewModel::class.java)) {
                    @Suppress("UNCHECKED_CAST")
                    return UserViewModel(repository) as T
                }
                throw IllegalArgumentException("Unknown ViewModel class")
            }
        }).get(UserViewModel::class.java)

        // 3. Obtener vistas
        val input = findViewById<EditText>(R.id.etUserName)
        val btn = findViewById<Button>(R.id.btnSave)
        val status = findViewById<TextView>(R.id.tvStatus)

        // 4. Configurar click en botón para guardar usuario
        btn.setOnClickListener {
            val name = input.text.toString()
            viewModel.onSaveUser(name)
        }

        // 5. Observar resultado y actualizar UI
        viewModel.resultMessage.observe(this) { mensaje ->
            status.text = mensaje
        }
    }
}