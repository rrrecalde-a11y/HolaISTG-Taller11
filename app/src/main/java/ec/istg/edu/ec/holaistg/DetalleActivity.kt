package ec.istg.edu.ec.holaistg

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
class DetalleActivity : AppCompatActivity() {
 companion object {
  const val EXTRA_NOMBRE = "extra_nombre"
  const val EXTRA_DESCRIPCION = "extra_descripcion"
  const val EXTRA_ICONO = "extra_icono"
 }
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  setContentView(R.layout.activity_detalle)
  findViewById<TextView>(R.id.tvNombre).text = intent.getStringExtra(EXTRA_NOMBRE)
  findViewById<TextView>(R.id.tvDescripcion).text = intent.getStringExtra(EXTRA_DESCRIPCION)
  findViewById<ImageView>(R.id.ivIcono).setImageResource(intent.getIntExtra(EXTRA_ICONO, 0))
  findViewById<Button>(R.id.btnVolver).setOnClickListener { finish() }
 }
}
