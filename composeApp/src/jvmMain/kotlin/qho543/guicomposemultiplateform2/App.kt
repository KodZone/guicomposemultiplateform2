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
    val listState = remember { mutableStateOf(listOf<String>()) }
    val currentItem = remember { mutableStateOf("") }

    Column {
        OutlinedTextField(
            value = currentItem.value,
            singleLine = true,
            onValueChange = { currentItem.value = it },
            label = { Text("Enter item") }
        )

        Button(onClick = {
            if (currentItem.value.isNotBlank()) {
                listState.value = listState.value + currentItem.value
                currentItem.value = ""
            }
        }) {
            Text("Add Item")
        }

        Button(onClick = {
            listState.value = emptyList()
        }
        ) {
            Text("Clear")
        }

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

