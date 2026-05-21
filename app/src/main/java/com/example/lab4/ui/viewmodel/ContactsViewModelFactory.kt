package com.example.lab3.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.lab4.data.repository.ContactRepository
import com.example.lab4.ui.viewmodel.ContactsViewModel

class ContactsViewModelFactory(
    private val repository: ContactRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(ContactsViewModel::class.java)) {

            @Suppress("UNCHECKED_CAST")
            return ContactsViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}