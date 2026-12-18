package ec.istg.edu.ec.holaistg

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
class LibrosActivity : AppCompatActivity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  setContentView(R.layout.activity_libros)
  val libros = listOf(
   Libro("Ficciones", "Jorge Luis Borges", R.drawable.portada_1),
   Libro("Pedro Páramo", "Juan Rulfo", R.drawable.portada_2),
   Libro("Rayuela", "Julio Cortázar", R.drawable.portada_3),
   Libro("Crimen y castigo", "Fiódor Dostoyevski", R.drawable.portada_4),
   Libro("El Señor de los Anillos", "J. R. R. Tolkien", R.drawable.portada_5),
   Libro("Un mundo feliz", "Aldous Huxley", R.drawable.portada_6)
  )
  val biblioteca = findViewById<GridView>(R.id.gvLibros)
  biblioteca.adapter = LibroAdapter(this, libros)
  biblioteca.setOnItemClickListener { _, _, posicion, _ ->
   val libro = libros[posicion]
   Toast.makeText(this, libro.titulo + " · " + libro.autor, Toast.LENGTH_SHORT).show()
  }
  findViewById<Button>(R.id.btnVolver).setOnClickListener { finish() }
 }
}
