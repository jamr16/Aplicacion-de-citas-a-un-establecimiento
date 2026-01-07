package com.example.juani

import com.example.juani.navigation.Routes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.juani.ui.theme.JuaniTheme

@Composable
fun SucursalesAdminScreen(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(Color.White)
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "JUANI",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(24.dp))

        AdminTabsBar(navController, current = Routes.SUCURSALES_ADMIN)

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFFF0F0F0)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Default.Search,
                contentDescription = "Buscar",
                tint = Color.Gray,
                modifier = Modifier.padding(start = 12.dp)
            )

            Text(
                text = "Buscar",
                color = Color.Gray,
                fontSize = 14.sp,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 8.dp)
            )

            Button(
                onClick = { /* TODO: agregar sucursal */ },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                modifier = Modifier
                    .height(56.dp)
                    .clip(RoundedCornerShape(topEnd = 12.dp, bottomEnd = 12.dp))
            ) {
                Text("Agregar sucursal", color = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        SucursalCard(
            nombre = "Central",
            direccion = "Av. Principal 123, Ciudad",
            telefono = "555-123-4567",
            servicios = "6 servicios",
            imagenId = R.drawable.img_sucursal_central,
            estadoInicial = false,
            horarios = "9:00 am - 8:00 pm",
            prestadores = "10 prestadores",
            botonesExtras = true
        )

        SucursalCard(
            nombre = "Norte",
            direccion = "Paseo de la Luna 789",
            telefono = "555-997-6543",
            servicios = "Masajes y Spa",
            imagenId = R.drawable.img_sucursal_norte,
            estadoInicial = true,
            horarios = "9:00 am - 8:00 pm",
            prestadores = "9 prestadores",
            botonesExtras = true
        )

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun SucursalCard(
    nombre: String,
    direccion: String,
    telefono: String,
    servicios: String?,
    imagenId: Int,
    estadoInicial: Boolean,
    horarios: String?,
    prestadores: String?,
    botonesExtras: Boolean
) {
    var inactiva by remember { mutableStateOf(estadoInicial) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Image(
                painter = painterResource(id = imagenId),
                contentDescription = nombre,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .clip(RoundedCornerShape(8.dp))
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(nombre, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text("Teléfono: $telefono", fontSize = 14.sp)
            Text("Dirección: $direccion", fontSize = 14.sp)

            servicios?.let { Text("Servicios: $it", fontSize = 13.sp, color = Color.Gray) }
            horarios?.let { Text("Horario: $it", fontSize = 13.sp, color = Color.Gray) }
            prestadores?.let { Text("Personal: $it", fontSize = 13.sp, color = Color.Gray) }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (botonesExtras) {
                    Button(
                        onClick = { inactiva = !inactiva },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
                    ) {
                        Text(
                            if (inactiva) "Activar" else "Desactivar",
                            fontSize = 12.sp,
                            color = Color.White
                        )
                    }
                }

                IconButton(onClick = { /* Llamar */ }) {
                    Icon(Icons.Default.Call, contentDescription = "Llamar")
                }

                IconButton(onClick = { /* Mensaje */ }) {
                    Icon(Icons.Default.Message, contentDescription = "Mensaje")
                }

                Button(
                    onClick = { /* Ver detalles */ },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
                ) {
                    Text("Ver detalles", fontSize = 12.sp, color = Color.White)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SucursalesAdminPreview() {
    JuaniTheme {
        SucursalesAdminScreen(navController = rememberNavController())
    }
}
