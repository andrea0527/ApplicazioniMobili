package com.assa.login.com.assa.login.viewmodel

import android.content.Intent
import android.widget.Toast
import com.assa.login.Home
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

val auth = Firebase.auth
auth.signInWithEmailAndPassword(email, passwordState.text.toString())
.addOnCompleteListener { task ->
    if (task.isSuccessful) {
        // 1. Email e password corretti!
        val user = auth.currentUser
        context.startActivity(Intent(context, Home::class.java))

    } else {
        // 2. Errore: password sbagliata, utente non registrato o problemi di rete
        val errorMessage = task.exception?.message

        Toast.makeText(context, "Mail o password errati", Toast.LENGTH_SHORT)
        // Qui mostri un messaggio di errore all'utente (es. in un Text di errore o Snackbar)
    }
}