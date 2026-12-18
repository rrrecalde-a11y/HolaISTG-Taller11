package ec.istg.edu.ec.holaistg

// Datos de ejemplo para la papelería.
object Datos {
    val clientes = listOf("Irene Peña", "Marcos Rivas", "Lucía Solís", "José Cano", "Diana Vera")
    val proveedores = listOf("Papel del Río", "Tintas del Aula", "Cartones del Sur", "Lápices del Valle")
    val precios = linkedMapOf(
        "Cuaderno de 100 hojas" to "USD 2,40",
        "Lápiz de grafito" to "USD 0,35",
        "Caja de colores" to "USD 3,80",
        "Regla de 30 cm" to "USD 0,75",
        "Carpeta de cartón" to "USD 0,60",
        "Resma de papel A4" to "USD 5,50"
    )
    val productos = precios.keys.toList()
}
