package com.example.midterm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.midterm.ui.theme.MidtermTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MidtermTheme {
                CounterScreen()
            }
        }
    }
}

@Composable
fun CounterScreen() {
    val countState = rememberSaveable { mutableStateOf(0) }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 24.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            PersonalMessage(
                text = "Interactable counter created by Pardesh Dhakal for Midterm."
            )

            Spacer(Modifier.height(24.dp))

            NumberCount(
                text = countState.value.toString(),
                modifier = Modifier,
            )

            Spacer(Modifier.height(24.dp))

            Row(
                horizontalArrangement = Arrangement.Center
            ) {
                CounterButton(
                    text = "Decrement",
                    onClick = { countState.value-- },
                    modifier = Modifier.padding(end = 16.dp)
                )
                CounterButton(
                    text = "Increment",
                    onClick = { countState.value++ },
                    modifier = Modifier.padding(end = 16.dp)
                )

            }

            Row(
                horizontalArrangement = Arrangement.Center
            ) {
                CounterButton(
                    text = "Reset",
                    onClick = { countState.value = 0 },
                    modifier = Modifier.padding(top = 15.dp, end = 16.dp)
                )
            }
        }
    }
}

@Composable
fun PersonalMessage(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.onBackground,
    style: TextStyle = MaterialTheme.typography.bodyLarge,
    overflow: TextOverflow = TextOverflow.Ellipsis
) {
    Text(
        text = text,
        modifier = modifier,
        color = color,
        style = style,
        overflow = overflow
    )
}

@Composable
fun NumberCount(
    text: String,
    modifier: Modifier = Modifier,
) {
    Text(
        text = text,
        modifier = modifier,
        style = MaterialTheme.typography.headlineMedium
    )
}

@Composable
fun CounterButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier,
    ) {
        Text(text = text)
    }
}

@Preview(showBackground = true)
@Composable
fun CounterScreenPreview() {
    MidtermTheme {
        CounterScreen()
    }
}
