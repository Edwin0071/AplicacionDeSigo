package com.example.aplicaciondesigo // ¡IMPORTANTE! Revisa que este sea tu paquete

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import android.widget.EditText
import android.widget.TextView

class LoginActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: MaterialButton
    private lateinit var tvForgot: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // 1. Inicialización de componentes (Conexión con activity_login.xml)
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        tvForgot = findViewById(R.id.tvForgot)

        // 2. Evento del botón de Login
        btnLogin.setOnClickListener {
            attemptLogin()
        }

        // 3. Evento de "Olvidaste contraseña"
        tvForgot.setOnClickListener {
            Toast.makeText(this, "Funcionalidad de recuperar contraseña", Toast.LENGTH_SHORT).show()
        }
    }

    private fun attemptLogin() {
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString()

        // Validaciones básicas
        if (email.isEmpty()) {
            etEmail.error = "Ingresa correo"
            etEmail.requestFocus()
            return
        }
        if (password.isEmpty()) {
            etPassword.error = "Ingresa contraseña"
            etPassword.requestFocus()
            return
        }

        // Simulación de autenticación: Credenciales de prueba
        if (email == "user@example.com" && password == "1234") {
            // Login exitoso - navegar a HomeActivity
            Toast.makeText(this, "¡Inicio de sesión exitoso!", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish() // Cierra LoginActivity
        } else {
            Toast.makeText(this, "Correo o contraseña incorrectos", Toast.LENGTH_SHORT).show()
        }
    }
}