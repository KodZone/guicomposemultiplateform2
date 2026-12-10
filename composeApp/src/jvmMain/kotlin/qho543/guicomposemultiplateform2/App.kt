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

// The caller supplies a Modifier to control how the greeting is laid out or styled.
@Composable
fun GreetingComponent(modifier: Modifier) {
    /* Pass the modifier to the Column so the border surrounds both messages.
       The Column places the messages one below the other. */
    Column(modifier) {
        Text("Hello World!")
        Text("Welcome to Compose Multiplatform")
    }
}

@Composable
fun App() {
    MaterialTheme {
        GreetingComponent(
            /* Chain both modifiers on the same Column.
               Calling border() before padding() puts the padding inside the border. */
            modifier = Modifier
                .border(BorderStroke(2.dp, Color.Blue)) // Draw a blue border 2 dp thick.
                .padding(16.dp)                        // Inset the content by 16 dp on all sides.
        )
    }
}

