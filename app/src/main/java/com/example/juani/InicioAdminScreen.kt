package com.example.juani

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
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
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.juani.navigation.Routes
import com.example.juani.ui.theme.JuaniTheme

@Composable
fun InicioAdminScreen(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(12.dp))

                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "JUANI",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                AdminTabsBar(navController, current = Routes.INICIO_ADMIN)

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState())
                ) {
                    MetricCard(
                        titulo = "Ganancias mes",
                        valor = "$60,000",
                        cambio = "+20% vs mes pasado"
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    MetricCard(
                        titulo = "Personas registradas",
                        valor = "2405",
                        cambio = "+15%"
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    MetricCard(
                        titulo = "Servicios activos",
                        valor = "32",
                        cambio = "+5%"
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Ventas de los últimos días",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(8.dp))

                Image(
                    painter = painterResource(id = R.drawable.img_grafico_ventas),
                    contentDescription = "Gráfico de ventas",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp)
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Clientes frecuentes",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(12.dp))

                ClienteItem(
                    nombre = "Selina Salvador",
                    correo = "selindj2819@gmail.com",
                    imagenId = R.drawable.img_perfil_selina
                )

                ClienteItem(
                    nombre = "Daniel Sánchez",
                    correo = "daniel04@gmail.com",
                    imagenId = R.drawable.img_perfil_daniel
                )

                ClienteItem(
                    nombre = "Carlo Emilion",
                    correo = "emilcar67@gmail.com",
                    imagenId = R.drawable.img_perfil_carlo
                )

                Spacer(modifier = Modifier.height(60.dp))
            }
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
fun AdminTabsBar(navController: NavController, current: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TabItem("Inicio", current == Routes.INICIO_ADMIN) { navController.navigate(Routes.INICIO_ADMIN) }
        TabItem("Citas", current == Routes.CITAS_ADMIN) { navController.navigate(Routes.CITAS_ADMIN) }
        TabItem("Clientes", current == Routes.CLIENTES_ADMIN) { navController.navigate(Routes.CLIENTES_ADMIN) }
        TabItem("Servicios", current == Routes.SERVICIOS_ADMIN) { navController.navigate(Routes.SERVICIOS_ADMIN) }
        TabItem("Empleados", current == Routes.EMPLEADOS_ADMIN) { navController.navigate(Routes.EMPLEADOS_ADMIN) }
        TabItem("Sucursales", current == Routes.SUCURSALES_ADMIN) { navController.navigate(Routes.SUCURSALES_ADMIN) }
        TabItem("Promociones", current == Routes.PROMOCIONES_ADMIN) { navController.navigate(Routes.PROMOCIONES_ADMIN) }
        TabItem("Lista precios", current == Routes.LISTA_PRECIOS_ADMIN) { navController.navigate(Routes.LISTA_PRECIOS_ADMIN) }
    }
}

@Composable
fun TabItem(
    titulo: String,
    activo: Boolean,
    onClick: () -> Unit
) {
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
fun MetricCard(
    titulo: String,
    valor: String,
    cambio: String
) {
    Column(
        modifier = Modifier
            .width(160.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFF5F5F5))
            .padding(12.dp)
    ) {
        Text(titulo, fontSize = 14.sp, fontWeight = FontWeight.Medium)
        Text(valor, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text(cambio, fontSize = 12.sp, color = Color.Gray)
    }
}

@Composable
fun ClienteItem(
    nombre: String,
    correo: String,
    imagenId: Int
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
                .size(40.dp)
                .clip(CircleShape)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(nombre, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            Text(correo, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun InicioAdminPreview() {
    JuaniTheme {
        InicioAdminScreen(navController = rememberNavController())
    }
}
