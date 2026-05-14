package com.example.contactsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val repository = ContactsRepositoryImpl(applicationContext)
        val viewModel = ContactsViewModel(repository)
        setContent{
            ContactsScreen(viewModel = viewModel)
        }
    }
}
