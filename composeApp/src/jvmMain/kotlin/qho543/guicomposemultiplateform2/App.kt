package qho543.guicomposemultiplateform2

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun LazyListExample() {
    /* Create 100 strings to use as the list data.
       it is the index, so it + 1 gives labels from "Item 1" to "Item 100". */
    val listItems = List(100) { "Item ${it + 1}" }

    /* LazyColumn displays the rows vertically and provides scrolling.
       It composes rows as needed as the user scrolls through the list. */
    LazyColumn {
        /* items(listItems) supplies the data to the LazyColumn.
           The lambda receives one string as item and defines how to display it. */
        items(listItems) { item ->
            Text(item)
        }
    }
}

@Composable
fun App() {
    // Apply the Material theme to the list.
    MaterialTheme {
        LazyListExample()
    }
}