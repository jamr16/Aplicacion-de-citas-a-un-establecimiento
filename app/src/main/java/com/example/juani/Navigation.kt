package com.example.juani

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.juani.navigation.Routes

@Composable
fun AppNavHost(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ) {

        composable(Routes.LOGIN) {
            LoginScreen(navController = navController)
        }

        composable(Routes.REGISTRO) {
            RegistroScreen(navController)
        }

        composable(Routes.CAMBIAR_CONTRASENA) {
            CambiarContraseñaScreen(navController = navController)
        }

        composable(Routes.INICIO_ADMIN) {
            InicioAdminScreen(navController)
        }

        composable(Routes.CITAS_ADMIN) {
            CitasAdminScreen(navController)
        }

        composable(Routes.CLIENTES_ADMIN) {
            ClientesAdminScreen(navController)
        }

        composable(Routes.EMPLEADOS_ADMIN) {
            EmpleadosAdminScreen(navController)
        }

        composable(Routes.SERVICIOS_ADMIN) {
            ServiciosAdminScreen(navController)
        }

        composable(Routes.SUCURSALES_ADMIN) {
            SucursalesAdminScreen(navController)
        }

        composable(Routes.PROMOCIONES_ADMIN) {
            PromocionesAdminScreen(navController)
        }

        composable(Routes.LISTA_PRECIOS_ADMIN) {
            ListaPreciosAdminScreen(navController)
        }

        composable(Routes.INICIO_CLIENTE) {
            InicioScreen(navController)
        }

        composable(Routes.AGENDAR_CITA) {
            AgendarCitaScreen(navController)
        }

        composable(
            route = Routes.CONFIRMACION_CITA,
            arguments = listOf(
                navArgument("fecha") { type = NavType.StringType },
                navArgument("hora") { type = NavType.StringType },
                navArgument("servicio") { type = NavType.StringType }
            )
        ) { backStackEntry ->

            val fecha = backStackEntry.arguments?.getString("fecha") ?: ""
            val hora = backStackEntry.arguments?.getString("hora") ?: ""
            val servicio = backStackEntry.arguments?.getString("servicio") ?: ""

            ConfirmacionCitaScreen(
                navController = navController,
                fecha = fecha,
                hora = hora,
                servicio = servicio
            )
        }

        composable(Routes.INICIO_EMPLEADO) {
            InicioEmpleadoScreen(navController = navController)
        }

        composable(Routes.CITAS_AGENDADAS) {
            CitasAgendadasScreen(navController)
        }

        composable(Routes.CITA_ESPECIFICA) {
            CitaEspecificaEmpleadoScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.SERVICIOS) {
            ServiciosScreen(navController)
        }

        composable(Routes.NOTIFICACIONES) {
            NotificacionesScreen(navController)
        }

        composable(Routes.PERFIL) {
            PerfilScreen(navController)
        }
    }
}