package com.example.firebaseuidesafio

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.firebase.ui.auth.AuthUI
import com.firebase.ui.auth.FirebaseAuthUIActivityResultContract
import com.firebase.ui.auth.data.model.FirebaseAuthUIAuthenticationResult
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    private lateinit var txtStatus: TextView
    private lateinit var btnLogin: Button
    private lateinit var btnResetSenha: Button
    private lateinit var btnLogout: Button

    private lateinit var signInLauncher: ActivityResultLauncher<android.content.Intent>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txtStatus = findViewById(R.id.txtStatus)
        btnLogin = findViewById(R.id.btnLogin)
        btnResetSenha = findViewById(R.id.btnResetSenha)
        btnLogout = findViewById(R.id.btnLogout)

        signInLauncher = registerForActivityResult(
            FirebaseAuthUIActivityResultContract()
        ) { result -> onSignInResult(result) }

        btnLogin.setOnClickListener { abrirFirebaseUI() }
        btnResetSenha.setOnClickListener { mostrarDialogResetSenha() }
        btnLogout.setOnClickListener { sair() }

        atualizarTela()
    }

    private fun abrirFirebaseUI() {
        val providers = arrayListOf(
            AuthUI.IdpConfig.EmailBuilder().build(),   // Cadastrar, logar e recuperar senha
            AuthUI.IdpConfig.GoogleBuilder().build()   // Outro método de login: Google
        )

        val signInIntent = AuthUI.getInstance()
            .createSignInIntentBuilder()
            .setAvailableProviders(providers)
            .setIsSmartLockEnabled(false)
            .build()

        signInLauncher.launch(signInIntent)
    }

    private fun onSignInResult(result: FirebaseAuthUIAuthenticationResult) {
        val response = result.idpResponse

        if (result.resultCode == RESULT_OK) {
            val user = FirebaseAuth.getInstance().currentUser
            Toast.makeText(this, "Login realizado: ${user?.email}", Toast.LENGTH_LONG).show()
        } else {
            if (response == null) {
                Toast.makeText(this, "Login cancelado.", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Erro: ${response.error?.message}", Toast.LENGTH_LONG).show()
            }
        }

        atualizarTela()
    }

    private fun mostrarDialogResetSenha() {
        val input = android.widget.EditText(this)
        input.hint = "Digite seu e-mail"

        AlertDialog.Builder(this)
            .setTitle("Redefinir senha")
            .setMessage("Informe o e-mail cadastrado para receber o link de redefinição.")
            .setView(input)
            .setPositiveButton("Enviar") { _, _ ->
                val email = input.text.toString().trim()
                if (email.isEmpty()) {
                    Toast.makeText(this, "Digite um e-mail válido.", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                FirebaseAuth.getInstance().sendPasswordResetEmail(email)
                    .addOnSuccessListener {
                        Toast.makeText(this, "E-mail de redefinição enviado.", Toast.LENGTH_LONG).show()
                    }
                    .addOnFailureListener { erro ->
                        Toast.makeText(this, "Erro: ${erro.message}", Toast.LENGTH_LONG).show()
                    }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun sair() {
        AuthUI.getInstance()
            .signOut(this)
            .addOnCompleteListener {
                Toast.makeText(this, "Usuário desconectado.", Toast.LENGTH_SHORT).show()
                atualizarTela()
            }
    }

    private fun atualizarTela() {
        val user = FirebaseAuth.getInstance().currentUser

        if (user == null) {
            txtStatus.text = "Nenhum usuário logado"
            btnLogin.isEnabled = true
            btnResetSenha.isEnabled = true
            btnLogout.isEnabled = false
        } else {
            txtStatus.text = "Usuário logado:\n${user.email ?: user.displayName ?: user.uid}"
            btnLogin.isEnabled = false
            btnResetSenha.isEnabled = true
            btnLogout.isEnabled = true
        }
    }
}
