package br.com.melhorarfotosia

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

private val Ink = Color(0xFF10131B)
private val Panel = Color(0xFF1B2230)
private val Accent = Color(0xFF8B9CFF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MelhorarFotosApp() }
    }
}

@Composable
private fun MelhorarFotosApp() {
    var photo by remember { mutableStateOf<Uri?>(null) }
    val picker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri -> photo = uri }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Ink, surface = Panel, primary = Accent
    )) {
        Surface(Modifier.fillMaxSize(), color = Ink) {
            Column(
                modifier = Modifier.fillMaxSize().padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(Modifier.height(28.dp))
                Icon(Icons.Default.AutoAwesome, null, tint = Accent, modifier = Modifier.size(42.dp))
                Spacer(Modifier.height(12.dp))
                Text("Melhorar Fotos IA", style = MaterialTheme.typography.headlineMedium)
                Text("Deixe suas fotos mais nítidas e naturais", color = Color.LightGray)
                Spacer(Modifier.height(28.dp))

                Surface(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    color = Panel,
                    shape = RoundedCornerShape(24.dp)
                ) {
                    if (photo == null) {
                        Column(
                            Modifier.fillMaxSize().padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(Icons.Default.PhotoLibrary, null, tint = Accent, modifier = Modifier.size(58.dp))
                            Spacer(Modifier.height(14.dp))
                            Text("Escolha uma fotografia", style = MaterialTheme.typography.titleLarge)
                            Text("JPG, PNG ou outra imagem da sua galeria", color = Color.LightGray)
                        }
                    } else {
                        AsyncImage(
                            model = photo,
                            contentDescription = "Foto selecionada",
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }

                Spacer(Modifier.height(20.dp))
                Button(
                    onClick = { picker.launch("image/*") },
                    modifier = Modifier.fillMaxWidth().height(54.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.Default.PhotoLibrary, null)
                    Spacer(Modifier.width(8.dp))
                    Text(if (photo == null) "Escolher foto" else "Trocar foto")
                }
                Spacer(Modifier.height(12.dp))
                OutlinedButton(
                    onClick = { },
                    enabled = false,
                    modifier = Modifier.fillMaxWidth().height(54.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.Default.AutoAwesome, null)
                    Spacer(Modifier.width(8.dp))
                    Text("Melhorar com IA — integração em preparação")
                }
                Spacer(Modifier.height(14.dp))
                Text(
                    "O processamento online gratuito será ativado após configurar o serviço de IA.",
                    color = Color.Gray,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}
