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
    val stateList = remember { mutableStateListOf<String>() }
    val currentItem = remember { mutableStateOf("") }

    Column {

        OutlinedTextField(
            value = currentItem.value,
            singleLine = true,
            onValueChange = { currentItem.value = it },
            label = { Text("Enter Student Name") }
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

        // LazyColumn limited to ~5 lines
        LazyColumn(
            modifier = Modifier.height(150.dp)
        ) {
            items(stateList) { item ->
                Text(item)
            }
        }
    }
}

@Composable
fun App() {
    MaterialTheme {
        StudentsList()
    }
}

