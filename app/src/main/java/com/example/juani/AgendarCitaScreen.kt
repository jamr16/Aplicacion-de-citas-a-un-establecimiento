package com.example.juani

import com.example.juani.navigation.Routes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
import com.example.juani.ui.theme.JuaniTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AgendarCitaScreen(navController: NavController, modifier: Modifier = Modifier) {
    var horarioSeleccionado by remember { mutableStateOf("11:00 AM") }

    val paquetes = listOf("Paquete Relajación Total", "Masaje Descontracturante", "Spa Premium", "Terapia Facial")
    var paqueteSeleccionado by remember { mutableStateOf(paquetes[0]) }
    var menuAbierto by remember { mutableStateOf(false) }

    val meses = listOf(
        "Enero","Febrero","Marzo","Abril","Mayo","Junio",
        "Julio","Agosto","Septiembre","Octubre","Noviembre","Diciembre"
    )
    var mesActual by remember { mutableIntStateOf(0) } // Enero
    var anioActual by remember { mutableIntStateOf(2026) } // ✅ inicia en 2026
    var diaSeleccionado by remember { mutableIntStateOf(1) }

    fun diasEnMes(mes: Int, anio: Int): Int {
        return when (mes) {
            1 -> if (anio % 4 == 0) 29 else 28 // Febrero
            3,5,8,10 -> 30 // Abril, Junio, Septiembre, Noviembre
            else -> 31
        }
    }
    val diasDelMes = (1..diasEnMes(mesActual, anioActual)).toList()

    Scaffold(
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(top = 8.dp, bottom = 16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconoNavInferior(R.drawable.ic_inicio, "Inicio", isSelected = false) {
                    navController.navigate(Routes.INICIO_EMPLEADO)
                }
                IconoNavInferior(R.drawable.ic_calendario_r, "Calendario", isSelected = true) { }
                IconoNavInferior(R.drawable.ic_megaphone, "Servicios", isSelected = false) {
                    navController.navigate(Routes.SERVICIOS)
                }
                IconoNavInferior(R.drawable.ic_bell, "Notificaciones", isSelected = false) {
                    navController.navigate(Routes.NOTIFICACIONES)
                }
                IconoNavInferior(R.drawable.ic_user, "Perfil", isSelected = false) {
                    navController.navigate(Routes.PERFIL)
                }
            }
        }
    ) { innerPadding ->
        Column(
            verticalArrangement = Arrangement.Top,
            modifier = modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .background(Color.White)
                .padding(16.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            Text("Agendar cita", fontSize = 22.sp, fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(16.dp))

            ExposedDropdownMenuBox(
                expanded = menuAbierto,
                onExpandedChange = { menuAbierto = !menuAbierto }
            ) {
                TextField(
                    value = paqueteSeleccionado,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Tipo de Servicio") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = menuAbierto) },
                    modifier = Modifier.fillMaxWidth()
                )
                DropdownMenu(
                    expanded = menuAbierto,
                    onDismissRequest = { menuAbierto = false }
                ) {
                    paquetes.forEach { paquete ->
                        DropdownMenuItem(
                            text = { Text(paquete) },
                            onClick = {
                                paqueteSeleccionado = paquete
                                menuAbierto = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text("Selecciona Día y Fecha", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(onClick = {
                    if (mesActual == 0) {
                        mesActual = 11
                        anioActual--
                    } else {
                        mesActual--
                    }
                }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Mes anterior")
                }
                Text("${meses[mesActual]} $anioActual", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                IconButton(onClick = {
                    if (mesActual == 11) {
                        mesActual = 0
                        anioActual++
                    } else {
                        mesActual++
                    }
                }) {
                    Icon(Icons.Default.ArrowForward, contentDescription = "Mes siguiente")
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            LazyRow {
                items(diasDelMes) { dia ->
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (dia == diaSeleccionado) Color.Black else Color(0xFFE0E0E0))
                            .clickable { diaSeleccionado = dia },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = dia.toString(),
                            color = if (dia == diaSeleccionado) Color.White else Color.Black,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                }
            }
            Spacer(modifier = Modifier.height(24.dp))

            Text("Horarios", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                listOf("9:00 AM", "10:00 AM", "11:00 AM", "12:00 PM").forEach { hora ->
                    HorarioItem(
                        hora = hora,
                        seleccionado = horarioSeleccionado,
                        onSelect = { horarioSeleccionado = hora },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            Spacer(modifier = Modifier.height(24.dp))

            Text("Dirección", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Calle Serenidad 128, Col. Jardines del Lago.\nAlcaldía Miguel Hidalgo",
                fontSize = 14.sp,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    navController.navigate(Routes.CONFIRMACION_CITA)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
            ) {
                Text("Continuar", fontSize = 16.sp, color = Color.White)
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun HorarioItem(
    hora: String,
    seleccionado: String,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val isSelected = hora == seleccionado
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(
                if (isSelected) Color(0xFFB0B0B0)
                else Color(0xFF81C784)
            )
            .clickable { onSelect(hora) }
            .padding(vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            hora,
            fontSize = 14.sp,
            color = if (isSelected) Color.White else Color.Black
        )
    }
}

@Composable
fun IconoNavInferior(
    iconId: Int,
    contentDescription: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Icon(
        painter = painterResource(id = iconId),
        contentDescription = contentDescription,
        modifier = Modifier
            .size(26.dp)
            .clickable { onClick() },
        tint = if (isSelected) Color.Black else Color(0xFFB0B0B0)
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AgendarCitaPreview() {
    val fakeNavController = rememberNavController()
    JuaniTheme {
        AgendarCitaScreen(navController = fakeNavController)
    }
}