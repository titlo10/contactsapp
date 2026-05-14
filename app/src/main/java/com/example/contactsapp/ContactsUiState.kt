package com.example.contactsapp

sealed class ContactsUiState {
    object Idle : ContactsUiState()

    object Loading : ContactsUiState()

    data class Error(val message: String) : ContactsUiState()

    data class Success(val contacts: Map<Char, List<Contact>>) : ContactsUiState()
}