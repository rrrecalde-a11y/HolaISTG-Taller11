package ec.istg.edu.ec.holaistg

data class Contacto(val nombre: String, val telefono: String)

// Datos ficticios de la guía del taller.
object Agenda {
    val proveedores = Datos.proveedores.mapIndexed { indice, nombre ->
        Contacto(nombre, "000000000" + (indice + 1))
    }

    val contactos = listOf(
        Contacto("Ana Morales", "0990000001"),
        Contacto("Bruno Salazar", "0990000002"),
        Contacto("Carla Vera", "0990000003"),
        Contacto("Diego Paredes", "0990000004"),
        Contacto("Elena Cedeño", "0990000005"),
        Contacto("Fabián Ortiz", "0990000006"),
        Contacto("Gabriela León", "0990000007"),
        Contacto("Héctor Ruiz", "0990000008")
    )
}
