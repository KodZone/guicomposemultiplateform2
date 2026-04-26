package qho543.guicomposemultiplateform2

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun GreetingComponent(modifier: Modifier) {
    Column(modifier) {
        Text("Hello World!")
        Text("Welcome to Compose Multiplatform")
    }
}

@Composable
fun App() {
    MaterialTheme {
        GreetingComponent(
            modifier = Modifier
                .border(BorderStroke(2.dp, Color.Blue))
                .padding(16.dp)
        )
    }
}

