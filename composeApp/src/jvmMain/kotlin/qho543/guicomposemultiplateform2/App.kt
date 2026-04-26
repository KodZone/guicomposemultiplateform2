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
    Column {
        Text(
            text = "Hello World!",
            color = Color.Red,
            fontStyle = FontStyle.Italic,
            fontSize = 24.sp,
            fontFamily = FontFamily.Serif
        )

        Spacer(
            modifier = Modifier.height(32.dp)
        )

        Text(
            text = "Welcome to Compose Multiplatform Development",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )
    }
}

@Composable
fun App() {
    MaterialTheme {
        TwoTextsWithSpacer()
    }
}