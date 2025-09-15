package com.example.semana4_tarea2

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ContadorApp()
        }
    }
}

@Composable
fun ContadorApp() {
    // Estados
    var countRemember by remember { mutableStateOf(0) }
    var countSaveable by rememberSaveable { mutableStateOf(0) }
    var bloqueado by remember { mutableStateOf(true) }

    val gradient = Brush.horizontalGradient(
        colors = listOf(Color(0xFFBBDEFB), Color(0xFF1565C0))
    )

    val configuration = LocalConfiguration.current
    val context = LocalContext.current
    var lastOrientation by remember { mutableStateOf(configuration.orientation) }
    LaunchedEffect(configuration.orientation) {
        if (configuration.orientation != lastOrientation) {
            Toast.makeText(
                context,
                "Rotación → remember se reinicia; rememberSaveable persiste.",
                Toast.LENGTH_SHORT
            ).show()
            lastOrientation = configuration.orientation
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEEEEEE)) // fondo gris bajito en toda la pantalla
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Título con pequeño icono (tipo 1234)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("\uD83D\uDD22", fontSize = 20.sp)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Comparando estados", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Contadores
        ContadorItem(
            titulo = "Ephemeral (remember)",
            valor = countRemember,
            enabled = !bloqueado,
            gradient = gradient
        ) { countRemember++ }

        Spacer(modifier = Modifier.height(16.dp))

        ContadorItem(
            titulo = "Persistente (rememberSaveable)",
            valor = countSaveable,
            enabled = !bloqueado,
            gradient = gradient
        ) { countSaveable++ }

        Spacer(modifier = Modifier.height(16.dp))

        RotationInstruction(
            text = "Rota la pantalla y observa qué contador se reinicia."
        )

        Spacer(modifier = Modifier.height(24.dp))

        GradientButton(
            text = if (bloqueado) "Desbloquear" else "Bloquear",
            onClick = { bloqueado = !bloqueado },
            enabled = true,
            gradient = gradient,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .clip(RoundedCornerShape(25.dp))
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (bloqueado) {
            Text("🔒 Contador bloqueado", color = Color.Red, fontSize = 16.sp)
        }
    }
}

@Composable
fun RotationInstruction(text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(28.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(Color(0xFFFFA726)) // naranja
        ) {
            Text("🔁", fontSize = 14.sp)
        }

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = text,
            fontSize = 14.sp
        )
    }
}

@Composable
fun GradientButton(
    text: String,
    onClick: () -> Unit,
    enabled: Boolean = true,
    gradient: Brush,
    modifier: Modifier = Modifier
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(gradient)
            .clickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Text(text = text, color = Color.White, fontSize = 16.sp)
    }
}

@Composable
fun ContadorItem(
    titulo: String,
    valor: Int,
    enabled: Boolean,
    gradient: Brush,
    onIncrement: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("$titulo: $valor", fontSize = 18.sp)
        // GradientButton para que SOLO se vea el azulado
        GradientButton(
            text = "+1",
            onClick = onIncrement,
            enabled = enabled,
            gradient = gradient,
            modifier = Modifier
                .width(72.dp)
                .height(40.dp)
                .clip(RoundedCornerShape(50))
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ContadorAppPreview() {
    ContadorApp()
}

