package com.example.lab4.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab4.ui.viewmodel.ContactsViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactDetailsScreen(
    contactId: Int,
    viewModel: ContactsViewModel,
    onBack: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {

    val contact by viewModel
        .getContactById(contactId)
        .collectAsState(initial = null)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Деталі контакту")
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            Text(
                text = "Ім’я: ${contact?.name}"
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Телефон: ${contact?.phone}"
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Email: ${contact?.email}"
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row {

                Button(
                    onClick = onEdit
                ) {
                    Text("Редагувати")
                }

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = {

                        contact?.let {
                            viewModel.deleteContact(it)
                        }

                        onDelete()
                    }
                ) {
                    Text("Видалити")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = onBack
            ) {
                Text("Назад")
            }
        }
    }
}