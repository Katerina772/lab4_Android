package com.example.lab4.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.lab4.ui.screens.AddEditContactScreen
import com.example.lab4.ui.screens.ContactDetailsScreen
import com.example.lab4.ui.screens.ContactsListScreen
import com.example.lab4.ui.viewmodel.ContactsViewModel
import androidx.compose.ui.platform.LocalContext
import com.example.lab3.ui.viewmodel.ContactsViewModelFactory
import com.example.lab4.data.local.DatabaseProvider
import com.example.lab4.data.repository.ContactRepository

object AppRoutes {

    const val CONTACTS = "contacts"
    const val ADD_CONTACT = "add_contact"
    const val DETAILS = "details/{contactId}"
    const val EDIT = "edit/{contactId}"

    fun details(contactId: Int) = "details/$contactId"

    fun edit(contactId: Int) = "edit/$contactId"
}

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val context = LocalContext.current

    val database =
        DatabaseProvider.getDatabase(context)

    val repository =
        ContactRepository(database.contactDao())

    val viewModel: ContactsViewModel = viewModel(
        factory = ContactsViewModelFactory(repository)
    )

    NavHost(
        navController = navController,
        startDestination = AppRoutes.CONTACTS
    ) {

        composable(AppRoutes.CONTACTS) {

            ContactsListScreen(
                viewModel = viewModel,
                onAddClick = {
                    navController.navigate(AppRoutes.ADD_CONTACT)
                },
                onContactClick = { id ->
                    navController.navigate(AppRoutes.details(id))
                }
            )
        }

        composable(AppRoutes.ADD_CONTACT) {

            AddEditContactScreen(
                viewModel = viewModel,
                onSave = {
                    navController.popBackStack()
                },
                onCancel = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = AppRoutes.DETAILS,
            arguments = listOf(
                navArgument("contactId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val contactId =
                backStackEntry.arguments?.getInt("contactId") ?: 0

            ContactDetailsScreen(
                contactId = contactId,
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                },
                onEdit = {
                    navController.navigate(AppRoutes.edit(contactId))
                },
                onDelete = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = AppRoutes.EDIT,
            arguments = listOf(
                navArgument("contactId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val contactId =
                backStackEntry.arguments?.getInt("contactId") ?: 0

            AddEditContactScreen(
                contactId = contactId,
                viewModel = viewModel,
                onSave = {
                    navController.popBackStack()
                },
                onCancel = {
                    navController.popBackStack()
                }
            )
        }
    }
}