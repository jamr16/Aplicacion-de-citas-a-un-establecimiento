package com.example.juani

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.juani.ui.theme.JuaniTheme
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.juani.navigation.Routes

@Composable
fun InicioEmpleadoScreen(navController: NavController, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "JUANI",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TabButton("Inicio", true)
                TabButton("Citas", false, onClick = { navController.navigate(Routes.CITAS_AGENDADAS) })
                TabButton("Agenda", false, onClick = { navController.navigate(Routes.CITAS_AGENDADAS) })
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = R.drawable.img_empleado),
                    contentDescription = "Empleado",
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text("Hola Laura Gómez 👋", fontSize = 22.sp, fontWeight = FontWeight.Medium)
                    Text("Bienvenida de nuevo", fontSize = 14.sp, color = Color.Gray)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Este es tu resumen de hoy",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(24.dp))

            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Tus citas de hoy (4 de 7)", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        TextButton(onClick = { navController.navigate(Routes.CITAS_AGENDADAS) }) {
                            Text("Ver agenda", fontSize = 14.sp)
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    CitaItem(
                        hora = "9:00",
                        nombre = "Daniela Morales",
                        servicio = "Terapia relajante",
                        sucursal = "Central",
                        imagenId = R.drawable.img_cliente_1,
                        activo = true
                    )

                    CitaItem(
                        hora = "11:00",
                        nombre = "Selina Salvador",
                        servicio = "Masaje relajante",
                        sucursal = "Central",
                        imagenId = R.drawable.img_cliente_2,
                        activo = true
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Próximos días", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(12.dp))

                    ContactoItem(
                        nombre = "Selina Salvador",
                        telefono = "555-123-4567",
                        imagenId = R.drawable.img_cliente_2
                    )

                    ContactoItem(
                        nombre = "Mariana Sanchez",
                        telefono = "555-123-4564",
                        imagenId = R.drawable.img_cliente_3
                    )
                }
            }

            Spacer(modifier = Modifier.height(48.dp))
        }

        IconButton(
            onClick = {
                navController.navigate(Routes.LOGIN) {
                    popUpTo(Routes.LOGIN) { inclusive = true }
                }
            },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(Icons.Default.ExitToApp, contentDescription = "Salir", tint = Color.Black)
        }
    }
}

@Composable
fun TabButton(titulo: String, activo: Boolean, onClick: () -> Unit = {}) {
    TextButton(onClick = onClick) {
        Text(
            text = titulo,
            fontSize = 14.sp,
            fontWeight = if (activo) FontWeight.Bold else FontWeight.Normal,
            color = if (activo) Color.Black else Color.Gray,
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .background(if (activo) Color(0xFFE0E0E0) else Color.Transparent)
                .padding(horizontal = 12.dp, vertical = 8.dp)
        )
    }
}

@Composable
fun CitaItem(
    hora: String,
    nombre: String,
    servicio: String,
    sucursal: String,
    imagenId: Int,
    activo: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = imagenId),
            contentDescription = nombre,
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("$hora - $nombre", fontWeight = FontWeight.Bold)
                if (activo) {
                    Spacer(modifier = Modifier.width(6.dp))
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF4CAF50))
                    )
                }
            }
            Text("$servicio, $sucursal", fontSize = 13.sp, color = Color.Gray)
        }

        IconButton(onClick = { }) {
            Icon(Icons.Default.Call, contentDescription = "Llamar")
        }
        IconButton(onClick = { }) {
            Icon(Icons.Default.Message, contentDescription = "Mensaje")
        }
    }
}

@Composable
fun ContactoItem(nombre: String, telefono: String, imagenId: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = imagenId),
            contentDescription = nombre,
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(nombre, fontWeight = FontWeight.Medium)
            Text(telefono, fontSize = 13.sp, color = Color.Gray)
        }

        IconButton(onClick = { }) {
            Icon(Icons.Default.Call, contentDescription = "Llamar")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun InicioEmpleadoPreview() {
    JuaniTheme {
        InicioEmpleadoScreen(navController = rememberNavController())
    }
}

