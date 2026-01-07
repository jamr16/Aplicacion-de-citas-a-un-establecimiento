package com.example.juani

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.juani.navigation.Routes
import com.example.juani.ui.theme.JuaniTheme

@Composable
fun ConfirmacionCitaScreen(
    navController: NavHostController,
    fecha: String,
    hora: String,
    servicio: String
) {
    Scaffold(
        bottomBar = {
            BottomNavigationConfirmacion(navController)
        }
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            item {
                Text(
                    text = "¡Confirma tu cita!",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            item {
                InfoRow(
                    icon = R.drawable.ic_calendario,
                    titulo = "Fecha",
                    valor = fecha
                )
            }

            item {
                InfoRow(
                    icon = R.drawable.ic_hora,
                    titulo = "Hora",
                    valor = hora
                )
            }

            item {
                Text("Tipo de Servicio", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                Text(servicio, fontSize = 14.sp, color = Color.DarkGray)
            }

            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFFF0F0F0))
                        .padding(16.dp)
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {

                        Image(
                            painter = painterResource(id = R.drawable.img_spa_relajacion),
                            contentDescription = null,
                            modifier = Modifier
                                .size(120.dp)
                                .clip(RoundedCornerShape(12.dp))
                        )

                        Column(modifier = Modifier.weight(1f)) {
                            Text("Descripción", fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text("- Masaje relajante")
                            Text("- Terapia con piedras calientes")
                            Text("- Aromaterapia")
                            Spacer(modifier = Modifier.height(6.dp))
                            Text("Precio: $1,600 MXN", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            item {
                InfoRow(
                    icon = R.drawable.ic_ubicacion,
                    titulo = "Dirección",
                    valor = "Calle Serenidad 128, Jardines del Lago"
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {

                    Button(
                        onClick = { navController.popBackStack() },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF9CAC7D)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Reagendar", color = Color.White)
                    }

                    Button(
                        onClick = {
                            navController.navigate(Routes.INICIO_CLIENTE) {
                                popUpTo(Routes.AGENDAR_CITA) { inclusive = true }
                            }
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Confirmar", color = Color.White)
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

@Composable
private fun InfoRow(icon: Int, titulo: String, valor: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Image(
            painter = painterResource(id = icon),
            contentDescription = null,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(titulo, fontWeight = FontWeight.SemiBold)
            Text(valor, fontSize = 14.sp, color = Color.DarkGray)
        }
    }
}

@Composable
fun BottomNavigationConfirmacion(navController: NavHostController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {

        IconNav(R.drawable.ic_inicio, false) {
            navController.navigate(Routes.INICIO_CLIENTE)
        }

        IconNav(R.drawable.ic_calendario_r, true) {}

        IconNav(R.drawable.ic_megaphone, false) {
            navController.navigate(Routes.SERVICIOS)
        }

        IconNav(R.drawable.ic_bell, false) {
            navController.navigate(Routes.NOTIFICACIONES)
        }

        IconNav(R.drawable.ic_user, false) {
            navController.navigate(Routes.PERFIL)
        }
    }
}

@Composable
fun IconNav(icon: Int, selected: Boolean, onClick: () -> Unit) {
    Icon(
        painter = painterResource(id = icon),
        contentDescription = null,
        tint = if (selected) Color.Black else Color(0xFFB0B0B0),
        modifier = Modifier
            .size(26.dp)
            .clickable { onClick() }
    )
}

@Preview(showBackground = true)
@Composable
fun ConfirmacionPreview() {
    JuaniTheme {
        ConfirmacionCitaScreen(
            navController = rememberNavController(),
            fecha = "24/10/2025",
            hora = "10:00 AM",
            servicio = "Paquete Relajación Total"
        )
    }
}
