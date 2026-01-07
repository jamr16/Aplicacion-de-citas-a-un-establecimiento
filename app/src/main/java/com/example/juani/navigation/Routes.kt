package com.example.juani.navigation

object Routes {

    //  Autenticación
    const val LOGIN = "login"
    const val REGISTRO = "registro"
    const val CAMBIAR_CONTRASENA = "cambiarContrasena"

    //  Admin
    const val INICIO_ADMIN = "inicioAdmin"
    const val CITAS_ADMIN = "citasAdmin"
    const val CLIENTES_ADMIN = "clientesAdmin"
    const val EMPLEADOS_ADMIN = "empleadosAdmin"
    const val SERVICIOS_ADMIN = "serviciosAdmin"
    const val SUCURSALES_ADMIN = "sucursalesAdmin"
    const val PROMOCIONES_ADMIN = "promocionesAdmin"
    const val LISTA_PRECIOS_ADMIN = "listaPreciosAdmin"

    // Cliente
    const val INICIO_CLIENTE = "inicioCliente"
    const val AGENDAR_CITA = "agendarCita"
    const val CONFIRMACION_CITA = "confirmacionCita/{fecha}/{hora}/{servicio}"
    fun confirmacionCita(
        fecha: String,
        hora: String,
        servicio: String
    ): String {
        return "confirmacionCita/$fecha/$hora/$servicio"
    }

    // Empleado
    const val INICIO_EMPLEADO = "inicioEmpleado"
    const val CITAS_AGENDADAS = "citasAgendadas"
    const val CITA_ESPECIFICA = "citaEspecifica"

    // General
    const val SERVICIOS = "servicios"
    const val NOTIFICACIONES = "notificaciones"
    const val PERFIL = "perfil"
}
