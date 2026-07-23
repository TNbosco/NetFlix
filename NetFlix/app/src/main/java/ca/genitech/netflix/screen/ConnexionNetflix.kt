package ca.genitech.netflix.screen

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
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
fun ConnexionNetflix(navController: NavController = NavController(LocalContext.current)) {

    var email by rememberSaveable { mutableStateOf("") }
    var mdp by rememberSaveable { mutableStateOf("") }

    val vertNetflix = Color(0xFF028342)
    val context = LocalContext.current

    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(NoirNetflix)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Image 1: Logo
            Image(
                painter = painterResource(id = R.drawable.netflix),
                contentDescription = null,
                modifier = Modifier.size(width = 200.dp, height = 100.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Text 1: Connexion (Vert, 28.sp)
            Text(
                text = "Connexion",
                color = vertNetflix,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(30.dp))

            // TextField 1: Email
            TextField(
                value = email,
                onValueChange = { email = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Saisissez votre adresse Email") },
                placeholder = { Text("exemple@mail.com") },
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedLabelColor = vertNetflix,
                    unfocusedLabelColor = Color.Gray,
                    cursorColor = vertNetflix
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            // TextField 2: Mot de passe
            TextField(
                value = mdp,
                onValueChange = { mdp = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Saisissez un mot de passe") },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedLabelColor = vertNetflix,
                    unfocusedLabelColor = Color.Gray,
                    cursorColor = vertNetflix
                )
            )

            Spacer(modifier = Modifier.height(30.dp))

            // Bouton: Se connecter
            Button(
                onClick = {
                    if (email.isBlank() || mdp.isBlank()) {
                        Toast.makeText(context, "Veuillez remplir tous les champs requis", Toast.LENGTH_SHORT).show()
                    } else {
                        navController.navigate("acceuil") {
                            popUpTo("connexion") { inclusive = true }
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = vertNetflix,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(text = "Se connecter", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Navigation vers InscriptionNetflix
            Button(
                onClick = { navController.navigate("inscription") },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
            ) {
                Text(text = "Pas de compte ? S'inscrire ici", color = Color.Gray, fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Les 3 images alignées en bas (Remises)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Image(painter = painterResource(id = R.drawable.n), contentDescription = null, modifier = Modifier.size(50.dp))
                Image(painter = painterResource(id = R.drawable.n), contentDescription = null, modifier = Modifier.size(50.dp))
                Image(painter = painterResource(id = R.drawable.n), contentDescription = null, modifier = Modifier.size(50.dp))
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ConnexionNetflixPreview() {
    ConnexionNetflix()
}
