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

// Data class
data class Song(val title: String, val artist: String)

@Composable
fun AddSong(onSongAdded: (Song) -> Unit) {
    val curTitle = remember { mutableStateOf("") }
    val curArtist = remember { mutableStateOf("") }

    Column {
        OutlinedTextField(
            value = curTitle.value,
            singleLine = true,
            onValueChange = { curTitle.value = it },
            label = { Text("Title") }
        )

        OutlinedTextField(
            value = curArtist.value,
            singleLine = true,
            onValueChange = { curArtist.value = it },
            label = { Text("Artist") }
        )

        Button(onClick = {
            if (curTitle.value.isNotBlank() && curArtist.value.isNotBlank()) {
                val song = Song(curTitle.value, curArtist.value)
                onSongAdded(song)
                curTitle.value = ""
                curArtist.value = ""
            }
        }) {
            Text("Add Song")
        }
    }
}

@Composable
fun SearchForSong(onArtistEntered: (String) -> Unit) {
    val curArtist = remember { mutableStateOf("") }

    Column {
        OutlinedTextField(
            value = curArtist.value,
            singleLine = true,
            onValueChange = { curArtist.value = it },
            label = { Text("Search by Artist") }
        )

        Button(onClick = {
            onArtistEntered(curArtist.value)
        }) {
            Text("Search")
        }
    }
}

@Composable
fun DisplaySongs(songs: List<Song>) {
    Column {
        songs.forEach {
            Text("${it.title} - ${it.artist}")
        }
    }
}

@Composable
fun App() {
    val songs = remember { mutableStateListOf<Song>() }

    MaterialTheme {
        Column {
            AddSong(onSongAdded = {
                songs.add(it)
            })

            SearchForSong(onArtistEntered = { artist ->
                val foundSongs = songs.filter { song ->
                    song.artist == artist
                }
                songs.clear()
                songs.addAll(foundSongs)
            })

            DisplaySongs(songs.toList())
        }
    }
}


