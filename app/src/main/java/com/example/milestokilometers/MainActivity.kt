package com.example.milestokilometers

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.milestokilometers.ui.theme.MilesToKilometersTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
            setContent {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MilesToKilometers(
                        modifier = Modifier.padding(innerPadding)
                    )
                }

            }

    }
}

@Composable
fun MilesToKilometers(modifier: Modifier = Modifier) {

    var milesInput by remember { mutableStateOf("") }

    val miles = milesInput.toFloatOrNull() ?: 0f
    val kilometers = if (miles > 0) miles * 1.609f else 0f
    val kilometersFormatted = String.format("%.2f", kilometers)

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        Text(
            text = stringResource(R.string.title),
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center

        )


        OutlinedTextField(
            value = milesInput,
            onValueChange = { milesInput = it },
            label = { Text(stringResource(R.string.miles)) },
            modifier = Modifier.fillMaxWidth()
        )


        Text(
            text = "  $kilometersFormatted "
        )
    }
}






