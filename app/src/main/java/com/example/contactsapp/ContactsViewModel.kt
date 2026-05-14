package com.example.contactsapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ContactsViewModel(
    private val repository: ContactRepository
) : ViewModel() {

    private val _state = MutableStateFlow<ContactsUiState>(ContactsUiState.Idle)
    val state: StateFlow<ContactsUiState> = _state

    fun getContacts() {
        viewModelScope.launch {
            _state.value = ContactsUiState.Loading
            try {
                val grouped = repository.getContacts()
                    .sortedBy { it.fullName }
                    .groupBy { contact ->
                        val firstChar = contact.fullName.trim().firstOrNull()

                        if (firstChar != null && firstChar.isLetter()) {
                            firstChar.uppercaseChar()
                        } else {
                            '#'
                        }
                    }
                _state.value = ContactsUiState.Success(grouped)
            } catch (e: Exception) {
                _state.value = ContactsUiState.Error(e.message ?: "Неизвестная ошибка")
            }
        }
    }

    fun callContact(phoneNumber: String) {
        repository.callContact(phoneNumber)
    }
}