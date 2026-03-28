package com.example.bibliotecavirtualu

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var tvBienvenida: TextView
    private lateinit var tvInicialUsuario: TextView
    private lateinit var btnLogout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        auth = FirebaseAuth.getInstance()


        tvBienvenida = findViewById(R.id.tvBienvenida)
        tvInicialUsuario = findViewById(R.id.tvInicialUsuario)
        btnLogout = findViewById(R.id.btnLogout)


        val usuarioFirebase = auth.currentUser
        val nombreUsuario = intent.getStringExtra("usuario")

        if (!nombreUsuario.isNullOrEmpty()) {
            tvBienvenida.text = "Bienvenido, $nombreUsuario"
            tvInicialUsuario.text = nombreUsuario.first().uppercase()
        } else if (usuarioFirebase != null) {
            val correo = usuarioFirebase.email ?: "Usuario"
            tvBienvenida.text = "Bienvenido, $correo"
            tvInicialUsuario.text = correo.first().uppercase()
        } else {
            tvBienvenida.text = "Bienvenido"
            tvInicialUsuario.text = "U"
        }


        btnLogout.setOnClickListener {
            auth.signOut()
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
