package com.example.juani

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.juani.navigation.Routes
import com.example.juani.ui.theme.JuaniTheme

@Composable
fun PromocionesAdminScreen(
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
        Spacer(modifier = Modifier.height(16.dp))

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

        AdminTabsBar(navController, current = Routes.PROMOCIONES_ADMIN)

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
                imageVector = Icons.Filled.Search,
                contentDescription = "Buscar",
                tint = Color.Gray,
                modifier = Modifier.padding(start = 12.dp)
            )

            Text(
                text = "Buscar",
                color = Color.Gray,
                fontSize = 14.sp,
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        PromocionCard(
            titulo = "Pack Relax",
            fechas = "20 Abril – 30 Abril 2025",
            servicios = "Masajes",
            ubicacion = "Spa Premium",
            descuento = "20%",
            codigo = "EPRODA 5090/23",
            estado = null
        )

        PromocionCard(
            titulo = "Especial Día de la Madre",
            fechas = "05 Mayo – 10 Abril 2024",
            servicios = "Masajes, Faciales",
            ubicacion = "Spa Premium",
            descuento = "25%",
            codigo = "EPRODA 5090/23",
            estado = null
        )

        PromocionCard(
            titulo = "Facial Express",
            fechas = "01 Marzo 2024",
            servicios = "Faciales",
            ubicacion = null,
            descuento = "70%",
            codigo = null,
            estado = "Popular, Expirada"
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { /* Acción agregar nueva promoción */ },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "+ Agregar nueva promoción", color = Color.White)
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun PromocionCard(
    titulo: String,
    fechas: String,
    servicios: String,
    ubicacion: String?,
    descuento: String,
    codigo: String?,
    estado: String?
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(titulo, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text("Fechas: $fechas", fontSize = 14.sp)
                    Text("Servicios: $servicios", fontSize = 14.sp)
                    ubicacion?.let { Text("Ubicación: $it", fontSize = 14.sp) }
                }

                Column(horizontalAlignment = Alignment.End) {
                    val descuentoColor = when {
                        descuento.contains("70") -> Color(0xFFFF7043)
                        descuento.contains("50") -> Color(0xFFFFB74D)
                        else -> Color(0xFFA5D6A7)
                    }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(descuentoColor)
                            .padding(horizontal = 9.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = "💲 $descuento OFF",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(5.dp))

                    codigo?.let {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(Color(0xFFE0E0E0))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text("🎟️ $it", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            estado?.let {
                Spacer(modifier = Modifier.height(8.dp))

                val estadoColor = when {
                    it.contains("Popular", true) -> Color(0xFF64B5F6)
                    it.contains("Expirada", true) -> Color(0xFFFFCDD2)
                    else -> Color.Gray
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(estadoColor)
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text("Estado: $it", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PromocionesAdminPreview() {
    JuaniTheme {
        PromocionesAdminScreen(navController = rememberNavController())
    }
}


