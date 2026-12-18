package ec.istg.edu.ec.holaistg

import androidx.annotation.DrawableRes
data class Dispositivo(val nombre: String, val descripcion: String, @DrawableRes val icono: Int)
object Catalogo { val dispositivos = listOf(
    Dispositivo("Teléfono", "Escanear códigos QR de las guías de clase", R.drawable.ic_telefono),
    Dispositivo("Tablet", "Anotar ejercicios sobre una presentación", R.drawable.ic_tablet),
    Dispositivo("Plegable", "Comparar la vista compacta y la vista desplegada", R.drawable.ic_plegable),
    Dispositivo("Reloj con Wear OS", "Controlar el tiempo de una exposición", R.drawable.ic_reloj),
    Dispositivo("Android TV", "Proyectar ejemplos desde el teléfono", R.drawable.ic_tv),
    Dispositivo("Android para autos", "Probar indicaciones de ruta en el simulador", R.drawable.ic_auto),
    Dispositivo("Chromebook", "Consultar el aula virtual y editar informes", R.drawable.ic_chromebook),
    Dispositivo("Visor XR", "Explorar un modelo tridimensional", R.drawable.ic_xr)
) }
