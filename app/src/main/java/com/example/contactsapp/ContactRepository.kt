package com.example.contactsapp

interface ContactRepository {
    suspend fun getContacts(): List<Contact>
    fun callContact(phoneNumber: String)
}