package qho543.guicomposemultiplateform2

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

@Composable
fun ShoppingList() {
    /* listState stores the items already added, starting with an empty list.
       remember keeps the state object across recompositions. */
    val listState = remember { mutableStateOf(listOf<String>()) }

    // currentItem stores the text the user is currently typing.
    val currentItem = remember { mutableStateOf("") }

    Column {
        OutlinedTextField(
            value = currentItem.value,
            singleLine = true,

            // Save the full updated text, passed to the lambda as it.
            onValueChange = { currentItem.value = it },
            label = { Text("Enter item") }
        )

        Button(onClick = {
            // Add the item only if the input contains a non-whitespace character.
            if (currentItem.value.isNotBlank()) {
                /* The + operator creates a new list with the item at the end.
                   Assigning it back to listState.value tells Compose the list has changed. */
                listState.value = listState.value + currentItem.value

                // Clear the input field ready for the next item.
                currentItem.value = ""
            }
        }) {
            Text("Add Item")
        }

        Button(onClick = {
            // Replace the current list with an empty list.
            listState.value = emptyList()
        }) {
            Text("Clear")
        }

        /* forEach creates one Text element per item, and Column stacks them vertically.
           When listState.value changes, Compose recomposes this part of the UI. */
        listState.value.forEach {
            Text(it)
        }
    }
}

@Composable
fun App() {
    MaterialTheme {
        ShoppingList()
    }
}