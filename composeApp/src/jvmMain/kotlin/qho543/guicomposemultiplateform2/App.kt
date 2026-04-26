package qho543.guicomposemultiplateform2

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun LazyListExample() {
    val listItems = List(100) { "Item ${it + 1}" }

    Column {
        Text("Lazy List:")

        LazyColumn {
            items(listItems) { item ->
                Text(item)
            }
        }
    }
}

@Composable
fun App() {
    MaterialTheme {
        LazyListExample()
    }
}

