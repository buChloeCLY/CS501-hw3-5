package com.example.hw3_5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import com.example.hw3_5.ui.theme.Hw35Theme

import androidx.compose.ui.unit.dp
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Hw35Theme {
                LoginForm()
            }
        }
    }
}
@Composable
fun LoginForm() {
    // State for text fields
    var username by remember { mutableStateOf(TextFieldValue("")) }
    var password by remember { mutableStateOf(TextFieldValue("")) }
    // State for error messages
    var usernameError by remember { mutableStateOf(false) }
    var passwordError by remember { mutableStateOf(false) }
    // State for success message
    var successMessage by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(50.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        // Title using theme typography
        Text(
            text = "Login Form",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(15.dp))

        // Username field
        OutlinedTextField(
            value = username,
            onValueChange = {
                username = it
                usernameError = false // reset error on input
            },
            label = { Text("Username") },
            leadingIcon = {
                Icon(
                    Icons.Default.Person,
                    contentDescription = "Username icon",
                    tint = MaterialTheme.colorScheme.primary
                )
            },
            isError = usernameError,
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        if (usernameError) {
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = "Username cannot be empty",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }

        Spacer(modifier = Modifier.height(15.dp))

        // Password field
        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                passwordError = false
            },
            label = { Text("Password") },
            leadingIcon = {
                Icon(
                    Icons.Default.Lock,
                    contentDescription = "Password icon",
                    tint = MaterialTheme.colorScheme.primary
                )
            },
            isError = passwordError,
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )
        if (passwordError) {
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = "Password cannot be empty",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }

        Spacer(modifier = Modifier.height(25.dp))

        // Login button
        Button(
            onClick = {
                var valid = true
                if (username.text.isBlank()) {
                    usernameError = true
                    valid = false
                }
                if (password.text.isBlank()) {
                    passwordError = true
                    valid = false
                }
                if (valid) {
                    successMessage = "Login successful!"
                } else {
                    successMessage = null
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(45.dp),
            shape = MaterialTheme.shapes.medium
        ) {
            Text("Login",
                style = MaterialTheme.typography.titleMedium)
        }

        // Success message
        successMessage?.let {
            Spacer(modifier = Modifier.height(15.dp))
            Text(
                text = it,
                color = MaterialTheme.colorScheme.secondary,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginFormPreview() {
    Hw35Theme {
        LoginForm()
    }
}


