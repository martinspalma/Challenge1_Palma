package ar.com.challenge1.ui.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ar.com.challenge1.R


@Composable
fun LoginScreen(modifier: Modifier = Modifier) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(40.dp))

        // Título: "Login here"
        Text(
            text = "Login here",
            fontSize = 30.sp,
            fontFamily = FontFamily(Font(R.font.poppins_bold)),
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A4CFF), // Azul
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Subtítulo
        Text(
            text = "Welcome back you’ve\nbeen missed!",
            fontSize = 20.sp,
            fontFamily = FontFamily(Font(R.font.poppins_bold)),
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(70.dp))

        // Campo Email
        OutlinedTextField(
            value = "",
            onValueChange = { },
            placeholder = {
                Text(
                    "Email",
                    fontFamily = FontFamily(Font(R.font.poppins_regular))
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                disabledContainerColor = Color.White,
                focusedIndicatorColor = Color(0xFF1A4CFF),
                unfocusedIndicatorColor = Color.Gray,
                cursorColor = Color(0xFF1A4CFF)
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Campo Password
        OutlinedTextField(
            value = "",
            onValueChange = { },
            placeholder = {
                Text(
                    "Password",
                    fontFamily = FontFamily(Font(R.font.poppins_regular))
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                disabledContainerColor = Color.White,
                focusedIndicatorColor = Color(0xFF1A4CFF),
                unfocusedIndicatorColor = Color.Gray,
                cursorColor = Color(0xFF1A4CFF)
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        // "Forgot your password?"
        Text(
            text = "Forgot your password?",
            fontSize = 14.sp,
            fontFamily = FontFamily(Font(R.font.poppins_regular)),
            fontWeight = FontWeight.Medium,
            color = Color(0xFF1A4CFF),
            modifier = Modifier
                .align(Alignment.End)
                .padding(end = 4.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Botón "Sign in"
        Button(
            onClick = { },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF1A4CFF),
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(12.dp),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 6.dp,
                pressedElevation = 2.dp
            )
        ) {
            Text(
                text = "Sign in",
                fontFamily = FontFamily(Font(R.font.poppins_bold)),
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // "Create new account"
        Text(
            text = "Create new account",
            fontSize = 14.sp,
            fontFamily = FontFamily(Font(R.font.poppins_regular)),
            fontWeight = FontWeight.Medium,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(48.dp))

        // "Or continue with"
        Text(
            text = "Or continue with",
            fontSize = 14.sp,
            fontFamily = FontFamily(Font(R.font.poppins_medium)),
            fontWeight = FontWeight.Medium,
            color = Color(0xFF1A4CFF)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Iconos sociales
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            SocialIcon(R.drawable.google, "Google")
            SocialIcon(R.drawable.facebook, "Facebook")
            SocialIcon(R.drawable.apple, "Apple")
        }
    }
}

@Composable
fun SocialIcon(icon: Int, contentDescription: String) {
    IconButton(
        onClick = { },
        modifier = Modifier
            .size(48.dp)
            .background(Color.White, RoundedCornerShape(12.dp))
            .border(1.dp, Color.Gray, RoundedCornerShape(12.dp))
    ) {
        Icon(
            painter = painterResource(id = icon),
            contentDescription = contentDescription,
            tint = Color.Unspecified
        )
    }
}
