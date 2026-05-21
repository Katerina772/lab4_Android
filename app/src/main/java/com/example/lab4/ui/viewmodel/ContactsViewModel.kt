package com.example.lab4.ui.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import com.example.lab4.data.local.ContactEntity
import com.example.lab4.data.repository.ContactRepository

class ContactsViewModel(
    private val repository: ContactRepository
) : ViewModel() {

    val contacts = repository.contacts.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun addContact(
        name: String,
        phone: String,
        email: String
    ) {

        viewModelScope.launch {

            repository.addContact(
                ContactEntity(
                    name = name,
                    phone = phone,
                    email = email
                )
            )
        }
    }

    fun updateContact(
        id: Int,
        name: String,
        phone: String,
        email: String
    ) {

        viewModelScope.launch {

            repository.updateContact(
                ContactEntity(
                    id = id,
                    name = name,
                    phone = phone,
                    email = email
                )
            )
        }
    }

    fun deleteContact(contact: ContactEntity) {

        viewModelScope.launch {
            repository.deleteContact(contact)
        }
    }

    fun getContactById(id: Int) =
        repository.getContactById(id)
}