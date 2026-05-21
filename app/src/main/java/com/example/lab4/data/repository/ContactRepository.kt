package com.example.lab4.data.repository

import com.example.lab4.data.local.ContactEntity

import com.example.lab4.data.local.ContactDao


class ContactRepository(
    private val contactDao: ContactDao
) {

    val contacts = contactDao.getAllContacts()

    fun getContactById(id: Int) =
        contactDao.getContactById(id)

    suspend fun addContact(contact: ContactEntity) {
        contactDao.insertContact(contact)
    }

    suspend fun updateContact(contact: ContactEntity) {
        contactDao.updateContact(contact)
    }

    suspend fun deleteContact(contact: ContactEntity) {
        contactDao.deleteContact(contact)
    }
}