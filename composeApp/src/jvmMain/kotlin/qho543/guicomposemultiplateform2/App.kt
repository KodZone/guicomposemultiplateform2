package qho543.guicomposemultiplateform2

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

@Composable
fun StudentsList() {
    /* mutableStateListOf<String>() creates an empty SnapshotStateList.
       Compose observes changes to its contents, and remember keeps it across recompositions. */
    val stateList = remember { mutableStateListOf<String>() }

    // currentItem.value stores the name currently entered in the text field.
    val currentItem = remember { mutableStateOf("") }

    Column {
        OutlinedTextField(
            value = currentItem.value,
            singleLine = true,
            onValueChange = {
                // it contains the full updated text from the field.
                currentItem.value = it
            },
            label = { Text("Enter Student Name") },
        )

        Button(
            onClick = {
                // Add the name only if it contains a non-whitespace character.
                if (currentItem.value.isNotBlank()) {
                    /* stateList is the observable list itself, so call add() directly on it.
                       Compose detects the addition to the existing list. */
                    stateList.add(currentItem.value)

                    // Empty the input field ready for the next name.
                    currentItem.value = ""
                }
            }
        ) {
            Text("Add Student")
        }

        Button(
            onClick = {
                // clear() removes every name from the same observable list.
                stateList.clear()
            }
        ) {
            Text("Clear")
        }

        /* forEach displays one Text element per name, with Column stacking them vertically.
           Adding or clearing items triggers recomposition of the UI that reads the list. */
        stateList.forEach {
            Text(it)
        }
    }
}

@Composable
fun App() {
    MaterialTheme {
        StudentsList()
    }
}