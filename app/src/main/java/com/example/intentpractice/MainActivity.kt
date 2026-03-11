package com.example.intentpractice

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import com.example.intentpractice.ui.theme.IntentPracticeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            IntentPracticeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreen()
                }
            }
        }
    }
}

@Composable
fun MainScreen() {
    var inputText by remember { mutableStateOf("") }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Работа с интентами",
            fontSize = 24.sp,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        OutlinedTextField(
            value = inputText,
            onValueChange = { inputText = it },
            label = { Text("Введите текст или номер") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Кнопка 1: Явный Intent
        Button(
            onClick = {
                if (inputText.isNotBlank()) {
                    val intent = Intent(context, SecondActivity::class.java).apply {
                        putExtra("USER_TEXT", inputText)
                    }
                    context.startActivity(intent)
                } else {
                    Toast.makeText(context, "Введите текст", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Открыть вторую Activity")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Кнопка 2: Неявный Intent (звонок)
        Button(
            onClick = {
                val phoneRegex = Regex("^\\+?[0-9]{10,15}$")
                if (phoneRegex.matches(inputText)) {
                    val intent = Intent(Intent.ACTION_DIAL).apply {
                        data = "tel:$inputText".toUri()
                    }
                    context.startActivity(intent)
                } else {
                    Toast.makeText(context, "Введите корректный номер телефона", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Позвонить другу")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Кнопка 3: Системный Intent (поделиться)
        Button(
            onClick = {
                if (inputText.isNotBlank()) {
                    val intent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, inputText)
                    }
                    context.startActivity(Intent.createChooser(intent, "Поделиться через..."))
                } else {
                    Toast.makeText(context, "Введите текст", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Поделиться текстом")
        }
    }
}