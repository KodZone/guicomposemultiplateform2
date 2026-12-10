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

// Data class representing a song with a title and an artist
data class Song(val title: String, val artist: String)

// Composable for adding a new song using a callback function
@Composable
fun AddSong(onSongAdded: (Song) -> Unit) {

    // Store the song title and artist entered by the user
    val curTitle = remember { mutableStateOf("") }
    val curArtist = remember { mutableStateOf("") }

    // Arrange the UI components vertically
    Column {

        // Text field for entering the song title
        OutlinedTextField(
            value = curTitle.value,
            singleLine = true,
            onValueChange = { curTitle.value = it },
            label = { Text("Title") }
        )

        // Text field for entering the artist name
        OutlinedTextField(
            value = curArtist.value,
            singleLine = true,
            onValueChange = { curArtist.value = it },
            label = { Text("Artist") }
        )

        // Button to create and add a new song
        Button(onClick = {

            // Validate that both fields are not blank
            if (curTitle.value.isNotBlank() && curArtist.value.isNotBlank()) {

                // Create a new Song object
                val song = Song(curTitle.value, curArtist.value)

                // Pass the Song object to the parent using the callback
                onSongAdded(song)

                // Clear both text fields
                curTitle.value = ""
                curArtist.value = ""
            }
        }) {
            Text("Add Song")
        }
    }
}

// Composable for searching songs by artist using a callback function
@Composable
fun SearchForSong(onArtistEntered: (String) -> Unit) {

    // Store the artist name entered for searching
    val curArtist = remember { mutableStateOf("") }

    Column {

        // Text field for entering the artist name
        OutlinedTextField(
            value = curArtist.value,
            singleLine = true,
            onValueChange = { curArtist.value = it },
            label = { Text("Search by Artist") }
        )

        // Button to perform the search
        Button(onClick = {

            // Pass the artist name to the parent using the callback
            onArtistEntered(curArtist.value)
        }) {
            Text("Search")
        }
    }
}

// Composable for displaying a list of songs
@Composable
fun DisplaySongs(songs: List<Song>) {

    Column {

        // Iterate through all songs in the provided list
        songs.forEach {

            // Display the title and artist of each song
            Text("${it.title} - ${it.artist}")
        }
    }
}

// Main composable that manages the application state
@Composable
fun App() {

    // Create an observable list to store Song objects
    val songs = remember { mutableStateListOf<Song>() }

    // Apply Material Design styling
    MaterialTheme {

        Column {

            // Handle the callback from the AddSong composable
            AddSong(onSongAdded = {

                // Add the received Song object to the observable list
                songs.add(it)
            })

            // Handle the callback from the SearchForSong composable
            SearchForSong(onArtistEntered = { artist ->

                // Filter songs that exactly match the entered artist name
                val foundSongs = songs.filter { song ->
                    song.artist == artist
                }

                // Remove all songs from the current list
                songs.clear()

                // Populate the list with the matching songs
                songs.addAll(foundSongs)
            })

            // Pass a read-only list of songs to the display composable
            DisplaySongs(songs.toList())
        }
    }
}

