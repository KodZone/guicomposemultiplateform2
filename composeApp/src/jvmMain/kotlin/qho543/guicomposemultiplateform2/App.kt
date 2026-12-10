package qho543.guicomposemultiplateform2

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TwoTextsWithSpacer() {
    // Column places the first text, the spacer and the second text in vertical order.
    Column {
        /* Set the first message in red italics using a serif font.
           sp means scalable pixels, the unit used for text size. */
        Text(
            text = "Hello World!",
            color = Color.Red,
            fontStyle = FontStyle.Italic,
            fontSize = 24.sp,
            fontFamily = FontFamily.Serif
        )

        /* Spacer adds empty space between the two text elements.
           Modifier.height(32.dp) gives the spacer a height of 32 density-independent pixels. */
        Spacer(
            modifier = Modifier.height(32.dp)
        )

        // Use a smaller font size and bold weight for the second message.
        Text(
            text = "Welcome to Compose Multiplatform Development",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )
    }
}

@Composable
fun App() {
    // MaterialTheme supplies defaults for styling options left unspecified.
    MaterialTheme {
        TwoTextsWithSpacer()
    }
}