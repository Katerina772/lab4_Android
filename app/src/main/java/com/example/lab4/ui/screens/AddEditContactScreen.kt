package com.example.lab4.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab4.ui.viewmodel.ContactsViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditContactScreen(
    viewModel: ContactsViewModel,
    onSave: () -> Unit,
    onCancel: () -> Unit,
    contactId: Int? = null
) {

    val contact by viewModel
        .getContactById(contactId ?: 0)
        .collectAsState(initial = null)

//    var name by remember {
//        mutableStateOf(contact?.name ?: "")
//    }
//
//    var phone by remember {
//        mutableStateOf(contact?.phone ?: "")
//    }
//
//    var email by remember {
//        mutableStateOf(contact?.email ?: "")
//    }

    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    LaunchedEffect(contact) {

        contact?.let {

            name = it.name
            phone = it.phone
            email = it.email
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (contactId == null)
                            "Додати контакт"
                        else
                            "Редагування"
                    )
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Ім’я") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },
                label = { Text("Телефон") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row {

                Button(
                    onClick = {

                        if (contactId == null) {

                            viewModel.addContact(
                                name,
                                phone,
                                email
                            )

                        } else {

                            viewModel.updateContact(
                                contactId,
                                name,
                                phone,
                                email
                            )
                        }

                        onSave()
                    }
                ) {
                    Text("Зберегти")
                }

                Spacer(modifier = Modifier.width(12.dp))

                OutlinedButton(
                    onClick = onCancel
                ) {
                    Text("Скасувати")
                }
            }
        }
    }
}