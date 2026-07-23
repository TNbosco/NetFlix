package ca.genitech.netflix.screen

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import ca.genitech.netflix.R
import ca.genitech.netflix.ui.theme.NoirNetflix

@Composable
fun InscriptionNetflix(navController: NavController) {

    var nom by rememberSaveable { mutableStateOf("") }
    var prenom by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var mdp by rememberSaveable { mutableStateOf("") }
    var cmdp by rememberSaveable { mutableStateOf("") }

    val vertNetflix = Color(0xFF028342)
    val context = LocalContext.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(NoirNetflix)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // Logo
            Image(
                painter = painterResource(id = R.drawable.netflix),
                contentDescription = null,
                modifier = Modifier.size(width = 500.dp, height = 100.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Inscription",
                color = vertNetflix,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(30.dp))

            // 5 OutlinedTextFields selon les nouvelles consignes
            MyField(label = "Saisissez un nom", value = nom, onValueChange = { nom = it }, vertColor = vertNetflix)
            MyField(label = "Saisissez un prénom", value = prenom, onValueChange = { prenom = it }, vertColor = vertNetflix)
            MyField(label = "Saisissez un email", value = email, onValueChange = { email = it }, keyboard = KeyboardOptions(keyboardType = KeyboardType.Email), vertColor = vertNetflix)
            
            MyField(
                label = "Saisissez un mot de passe", 
                value = mdp, 
                onValueChange = { mdp = it }, 
                keyboard = KeyboardOptions(keyboardType = KeyboardType.Password), 
                isPassword = true,
                vertColor = vertNetflix
            )
            
            MyField(
                label = "Confirmez le mot de passe", 
                value = cmdp, 
                onValueChange = { cmdp = it }, 
                keyboard = KeyboardOptions(keyboardType = KeyboardType.Password), 
                isPassword = true,
                vertColor = vertNetflix
            )

            Spacer(modifier = Modifier.height(30.dp))

            // Bouton de validation
            Button(
                onClick = {
                    if (nom.isBlank() || prenom.isBlank() || email.isBlank() || mdp.isBlank() || cmdp.isBlank()) {
                        Toast.makeText(context, "Tous les champs sont obligatoires", Toast.LENGTH_SHORT).show()
                    } else if (mdp != cmdp) {
                        Toast.makeText(context, "Mot de passe non identique", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(context, "Inscription réussie", Toast.LENGTH_SHORT).show()
                        navController.navigate("connexion") {
                            popUpTo("inscription") { inclusive = true }
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = vertNetflix,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(4.dp)
            ) {
                Text(text = "S'INSCRIRE", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = { navController.navigate("connexion") },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
            ) {
                Text(text = "Déjà un compte ? Connectez-vous", color = Color.Gray)
            }
        }
    }
}

@Composable
fun MyField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    keyboard: KeyboardOptions = KeyboardOptions.Default,
    isPassword: Boolean = false,
    vertColor: Color
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        label = { Text(label) },
        visualTransformation = if (isPassword) PasswordVisualTransformation() else androidx.compose.ui.text.input.VisualTransformation.None,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = vertColor,
            unfocusedBorderColor = Color.Gray,
            focusedLabelColor = vertColor,
            unfocusedLabelColor = Color.Gray,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            cursorColor = vertColor
        ),
        keyboardOptions = keyboard,
        singleLine = true
    )
    Spacer(modifier = Modifier.height(16.dp))
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun InscriptionNetflixPreview() {
    InscriptionNetflix(NavController(LocalContext.current))
}
