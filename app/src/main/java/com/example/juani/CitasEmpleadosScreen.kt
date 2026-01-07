package com.example.juani

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.juani.navigation.Routes
import com.example.juani.ui.theme.JuaniTheme

@Composable
fun CitasAgendadasScreen(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedDay by remember { mutableStateOf("JUE") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "JUANI",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            NavButton("Inicio", activo = false, onClick = { navController.navigate(Routes.INICIO_EMPLEADO) })
            NavButton("Citas", activo = true)
            NavButton("Agenda", activo = false, onClick = { navController.navigate(Routes.CITAS_AGENDADAS) }) // ✅ corregido
        }

        Spacer(modifier = Modifier.height(32.dp))

        Box(
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFE0E0E0))
                .padding(horizontal = 24.dp, vertical = 12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Hoy | 24 Abr. 2025", fontSize = 16.sp, fontWeight = FontWeight.Medium)
                Icon(Icons.Default.ArrowDropDown, contentDescription = "Ver más días", tint = Color.Black)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            listOf(
                "DOM" to "1",
                "LUN" to "2",
                "MAR" to "3",
                "MIE" to "4",
                "JUE" to "5",
                "VIE" to "6",
                "SÁB" to "7"
            ).forEach { (day, number) ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.clickable { selectedDay = day }
                ) {
                    Text(
                        day,
                        fontSize = 16.sp,
                        fontWeight = if (day == selectedDay) FontWeight.Bold else FontWeight.Normal,
                        color = if (day == selectedDay) Color.Black else Color.Gray
                    )
                    Text(
                        number,
                        fontSize = 16.sp,
                        fontWeight = if (day == selectedDay) FontWeight.Bold else FontWeight.Normal,
                        color = if (day == selectedDay) Color.Black else Color.Gray
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFFF0F0F0)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Search, contentDescription = "Buscar", tint = Color.Gray, modifier = Modifier.padding(start = 12.dp))
            Spacer(modifier = Modifier.width(8.dp))
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                singleLine = true,
                placeholder = { Text("Buscar", color = Color.Gray) },
                modifier = Modifier.weight(1f),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color.Transparent,
                    disabledBorderColor = Color.Transparent,
                    errorBorderColor = Color.Transparent,
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent
                )
            )
            Text("Filtrar", fontSize = 14.sp, color = Color.Gray)
            IconButton(onClick = { /* Filtrar */ }) {
                Icon(Icons.Default.FilterList, contentDescription = "Filtrar", tint = Color.Gray)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        CitaAgendadaItem("Daniela Morales", "Terapia relajante", "90 min", R.drawable.img_cliente_1, true, navController)
        CitaAgendadaItem("Selina Salvador", "Masaje relajante", "60 min", R.drawable.img_cliente_2, true, navController)
        CitaAgendadaItem("Brian Herrera", "Spa Premium", "120 min", R.drawable.img_cliente_3, false, navController)
        CitaAgendadaItem("Mariana Sanchez", "Masaje descontracturante", "60 min", R.drawable.img_cliente_4, false, navController)

        Spacer(modifier = Modifier.weight(1f))

        Box(
            modifier = Modifier
                .width(120.dp)
                .height(3.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(Color.Black)
                .align(Alignment.CenterHorizontally)
        )
    }
}

@Composable
fun NavButton(titulo: String, activo: Boolean, onClick: () -> Unit = {}) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(if (activo) Color.Black else Color(0xFFE0E0E0))
            .clickable(onClick = onClick)
            .padding(horizontal = 24.dp, vertical = 8.dp)
    ) {
        Text(
            text = titulo,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = if (activo) Color.White else Color.Black
        )
    }
}

@Composable
fun CitaAgendadaItem(
    nombre: String,
    servicio: String,
    duracion: String,
    imagenId: Int,
    pendiente: Boolean,
    navController: NavController
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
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
                Text(nombre, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text("$servicio • $duracion", fontSize = 13.sp, color = Color.Gray)
            }
            if (pendiente) {
                Button(
                    onClick = { /* Confirmar cita */ },
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
                ) {
                    Text("Confirmar", color = Color.White, fontSize = 13.sp)
                }
            } else {
                Button(
                    onClick = { navController.navigate(Routes.CITA_ESPECIFICA) }, // ✅ navega al detalle
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
                ) {
                    Text("Detalle", color = Color.White, fontSize = 13.sp)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CitasAgendadasPreview() {
    JuaniTheme {
        CitasAgendadasScreen(navController = rememberNavController())
    }
}

