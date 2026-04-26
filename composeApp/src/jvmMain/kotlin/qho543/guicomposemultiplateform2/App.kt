package qho543.guicomposemultiplateform2

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*

@Composable
fun DropdownList(
    items: List<String>,
    onItemSelected: (String) -> Unit = {}
) {
    val dropDownVisible = remember { mutableStateOf(false) }

    Column {
        Button(onClick = {
            dropDownVisible.value = !dropDownVisible.value
        }) {
            Text("Please select...")
        }

        DropdownMenu(
            expanded = dropDownVisible.value,
            onDismissRequest = { dropDownVisible.value = false }
        ) {
            items.forEach { item ->
                DropdownMenuItem(
                    text = { Text(item) },
                    onClick = {
                        onItemSelected(item)
                        dropDownVisible.value = false
                    }
                )
            }
        }
    }
}

@Composable
fun App() {
    val selectedItem = remember { mutableStateOf("Nothing selected") }

    MaterialTheme {
        Column {

            DropdownList(
                items = listOf("Regular User", "Admin"),
                onItemSelected = {
                    selectedItem.value = it   // ✅ store selection
                }
            )

            Text("Selected: ${selectedItem.value}")  // ✅ display on screen
        }
    }
}


