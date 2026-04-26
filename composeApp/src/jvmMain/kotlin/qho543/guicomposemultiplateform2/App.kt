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
fun ShoppingList() {
    val stateList = remember { mutableStateListOf<String>() }
    val currentItem = remember { mutableStateOf("") }

    Column {
        OutlinedTextField(
            value = currentItem.value,
            singleLine = true,
            onValueChange = {
                currentItem.value = it
            },
            label = { Text("Enter Student Name") },
        )

        Button(
            onClick = {
                if (currentItem.value.isNotBlank()) {
                    stateList.add(currentItem.value)
                    currentItem.value = ""
                }
            }
        ) {
            Text("Add Student")
        }

        Button(
            onClick = {
                stateList.clear()
            }
        ) {
            Text("Clear")
        }

        stateList.forEach {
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




