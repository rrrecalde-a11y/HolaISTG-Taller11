package ec.istg.edu.ec.holaistg

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
class LibrosActivity : AppCompatActivity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  setContentView(R.layout.activity_libros)
  val libros = listOf(
   Libro("El principito", "Antoine de Saint-Exupéry", R.drawable.portada_1),
   Libro("Don Quijote de la Mancha", "Miguel de Cervantes", R.drawable.portada_2),
   Libro("La metamorfosis", "Franz Kafka", R.drawable.portada_3),
   Libro("La isla del tesoro", "Robert Louis Stevenson", R.drawable.portada_4),
   Libro("Alicia en el país de las maravillas", "Lewis Carroll", R.drawable.portada_5),
   Libro("Viaje al centro de la Tierra", "Julio Verne", R.drawable.portada_6)
  )
  findViewById<GridView>(R.id.gvLibros).adapter = LibroAdapter(this, libros)
  findViewById<Button>(R.id.btnVolver).setOnClickListener { finish() }
 }
}
