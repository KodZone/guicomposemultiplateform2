package qho543.guicomposemultiplateform2

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

@Composable
fun BetterGreetingBox() {
    /* mutableStateOf("") creates observable state for the name, initially empty.
       remember keeps the same state object across recompositions. */
    val nameState = remember { mutableStateOf("") }

    // Column places the input field above the greeting.
    Column {
        OutlinedTextField(
            // The field displays the current name stored in the state.
            value = nameState.value,
            singleLine = true,

            /* onValueChange runs when the user edits the field.
               it contains the full updated text, which we save in nameState.value. */
            onValueChange = {
                nameState.value = it
            },
            label = { Text("Enter your name") }
        )

        /* The greeting reads the same state as the input field.
           When the name changes, Compose recomposes the affected UI so the greeting updates. */
        Text("Hello ${nameState.value}!")
    }
}

@Composable
fun App() {
    // Apply the Material theme to the greeting interface.
    MaterialTheme {
        BetterGreetingBox()
    }
}

