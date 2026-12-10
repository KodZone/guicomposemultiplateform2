package qho543.guicomposemultiplateform2

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*

// Reusable composable for displaying a dropdown list
@Composable
fun DropdownList(
    // List of available options
    items: List<String>,

    // Callback function with an empty default implementation
    onItemSelected: (String) -> Unit = {}
) {

    // Store the visibility state of the dropdown menu
    val dropDownVisible = remember { mutableStateOf(false) }

    // Arrange the UI components vertically
    Column {

        // Button to open or close the dropdown menu
        Button(onClick = {

            // Toggle the visibility of the dropdown menu
            dropDownVisible.value = !dropDownVisible.value
        }) {
            Text("Please select...")
        }

        // Create the dropdown menu
        DropdownMenu(

            // Control whether the menu is visible
            expanded = dropDownVisible.value,

            // Close the menu when the user clicks outside it
            onDismissRequest = { dropDownVisible.value = false }
        ) {

            // Iterate through the list of available options
            items.forEach { item ->

                // Create a selectable menu item for each option
                DropdownMenuItem(
                    text = { Text(item) },
                    onClick = {

                        // Pass the selected item to the parent using the callback
                        onItemSelected(item)

                        // Close the dropdown menu after selection
                        dropDownVisible.value = false
                    }
                )
            }
        }
    }
}

// Main composable that manages the application state
@Composable
fun App() {

    // Store the currently selected item
    val selectedItem = remember { mutableStateOf("Nothing selected") }

    // Apply Material Design styling
    MaterialTheme {

        Column {

            // Display the dropdown list with available user roles
            DropdownList(
                items = listOf("Regular User", "Admin"),

                // Handle the callback from the DropdownList composable
                onItemSelected = {

                    // Update the state with the selected item
                    selectedItem.value = it
                }
            )

            // Display the selected item on the screen
            // Automatically updates when the state changes
            Text("Selected: ${selectedItem.value}")
        }
    }
}


