package qho543.guicomposemultiplateform2

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StudentsList() {

    // Create an observable list to store student names
    val stateList = remember { mutableStateListOf<String>() }

    // Store the student name currently entered by the user
    val currentItem = remember { mutableStateOf("") }

    // Arrange the UI components vertically
    Column {

        // Text field for entering a student name
        OutlinedTextField(
            value = currentItem.value,
            singleLine = true,

            // Update the state whenever the user types
            onValueChange = { currentItem.value = it },
            label = { Text("Enter Student Name") }
        )

        // Button to add a student to the list
        Button(
            onClick = {

                // Ensure the entered name is not empty or blank
                if (currentItem.value.isNotBlank()) {

                    // Add the student name to the observable list
                    stateList.add(currentItem.value)

                    // Reset the text field after adding
                    currentItem.value = ""
                }
            }
        ) {
            Text("Add Student")
        }

        // Button to remove all students from the list
        Button(
            onClick = {
                stateList.clear()
            }
        ) {
            Text("Clear")
        }

        // Display student names in a scrollable vertical list
        LazyColumn(

            // Limit the height of the list to 150 dp
            modifier = Modifier.height(150.dp)
        ) {

            // Iterate through the list of student names
            items(stateList) { item ->

                // Display each student name
                Text(item)
            }
        }
    }
}

@Composable
fun App() {

    // Apply Material Design styling
    MaterialTheme {

        // Display the StudentsList composable
        StudentsList()
    }
}

