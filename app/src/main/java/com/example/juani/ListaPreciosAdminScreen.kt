package com.example.juani

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.juani.navigation.Routes
import com.example.juani.ui.theme.JuaniTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaPreciosAdminScreen(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    var selectedSucursal by remember { mutableStateOf("Central") }
    val sucursales = listOf("Central", "Norte", "Sur", "Premium")

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(Color.White)
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Text(text = "JUANI", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(16.dp))

        AdminTabsBar(navController, current = Routes.LISTA_PRECIOS_ADMIN)

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Sucursal", fontWeight = FontWeight.Medium)

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            TextField(
                value = selectedSucursal,
                onValueChange = {},
                readOnly = true,
                label = { Text("Selecciona sucursal") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor()
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                sucursales.forEach { opcion ->
                    DropdownMenuItem(
                        text = { Text(opcion) },
                        onClick = {
                            selectedSucursal = opcion
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Servicio", fontWeight = FontWeight.Bold)
            Text("Duración", fontWeight = FontWeight.Bold)
            Text("Precio", fontWeight = FontWeight.Bold)
            Text("Estado", fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(8.dp))

        ServicioFilaLP("Facial Básico", "60 min", "$500", true)
        ServicioFilaLP("Masaje Relax", "90 min", "$850", false)
        ServicioFilaLP("Spa Premium", "120 min", "$1200", false)

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(onClick = { }) { Text("Editar") }
            Button(onClick = { }) { Text("Duplicar lista") }
            Button(onClick = { }) { Text("Ver uso") }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("+ Nueva lista de precios", color = Color.White)
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun ServicioFilaLP(
    servicio: String,
    duracion: String,
    precio: String,
    activo: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(servicio)
        Text(duracion)
        Text(precio)
        Switch(
            checked = activo,
            onCheckedChange = {},
            colors = SwitchDefaults.colors(
                checkedTrackColor = Color(0xFF81C784),
                uncheckedTrackColor = Color(0xFFE57373),
                checkedThumbColor = Color.White,
                uncheckedThumbColor = Color.White
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ListaPreciosAdminPreview() {
    JuaniTheme {
        ListaPreciosAdminScreen(navController = rememberNavController())
    }
}
