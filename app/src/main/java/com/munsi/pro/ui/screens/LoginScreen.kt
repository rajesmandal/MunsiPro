package com.munsi.pro.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.munsi.pro.ui.theme.YellowPrimary
import com.munsi.pro.R
import androidx.compose.foundation.background

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit = {} // Callback function after successful login
) {
    // State variables for input fields and error message
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var passwordVisible by remember { mutableStateOf(false) } // State to track visibility

    // Background container
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background) // Set background color
    ) {
        // UI Layout: vertically centered Column
        Column(
            modifier = Modifier
                .fillMaxSize()           // Take full screen size
                .padding(24.dp),         // Outer padding
            verticalArrangement = Arrangement.Center, // Vertically center everything
            horizontalAlignment = Alignment.CenterHorizontally // Horizontally center

        ) {

            // App Logo
            Image(
                painter = androidx.compose.ui.res.painterResource(id = R.drawable.munsi_pro_logo), // Replace with your logo resource
                contentDescription = "App Logo", // Accessibility description
                modifier = Modifier
                    .size(200.dp) // Set logo size
                    .padding(bottom = 24.dp) // Space below the logo
            )

            // Email input field
            OutlinedTextField(
                value = email,
                onValueChange = { email = it }, // Update email state
                label = { Text(text = "Email", style = MaterialTheme.typography.bodyLarge) },
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Email, // Show email keyboard
                    imeAction = ImeAction.Next         // Next button on keyboard
                ),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp)) // Space between fields

            // Password input field
            OutlinedTextField(
                value = password,
                onValueChange = { password = it }, // Update password state
                label = { Text(text = "Password", style = MaterialTheme.typography.bodyLarge) },
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(), // Hide input characters
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Password, // Show password keyboard
                    imeAction = ImeAction.Done            // Done button on keyboard
                ),
                trailingIcon = {
                    val image = if (passwordVisible) {
                        androidx.compose.material.icons.Icons.Filled.Visibility
                    } else {
                        androidx.compose.material.icons.Icons.Filled.VisibilityOff
                    }
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(imageVector = image, contentDescription = if (passwordVisible) "Hide password" else "Show password")
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp)) // Space before button

            // Login button
            Button(
                onClick = {
                    // Basic form validation
                    if (email.isBlank() || password.isBlank()) {
                        errorMessage = "Please enter both email and password"
                    } else {
                        errorMessage = null
                        // TODO: Add Firebase login logic here
                        onLoginSuccess() // Call callback on successful login
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = YellowPrimary, // app’s primary color
                    contentColor = Color.White       // Text color on the button
                )
            ) {
                Text(
                    text = "Login", // font style
                    style = MaterialTheme.typography.bodyLarge // Use titleLarge style for button text
                )//button label
            }

            // Error message display
            errorMessage?.let {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error, // Show in error color
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    LoginScreen() // Preview in Android Studio
}
