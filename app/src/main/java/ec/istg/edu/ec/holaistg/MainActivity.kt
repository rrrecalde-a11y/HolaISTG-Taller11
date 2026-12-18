package ec.istg.edu.ec.holaistg

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        findViewById<Button>(R.id.menu_saludo).setOnClickListener {
            startActivity(Intent(this, SaludoActivity::class.java))
        }
        findViewById<Button>(R.id.menu_cliente).setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Taller 8 y prácticas")
                .setItems(arrayOf("Ficha adaptable", "Diseño inicial", "Práctica con estilos", "Práctica: diseño inicial")) { _, opcion ->
                    val destino = when (opcion) {
                        0 -> Intent(this, ClienteActivity::class.java)
                        1 -> Intent(this, ClienteActivity::class.java).putExtra(ClienteActivity.EXTRA_ORIGINAL, true)
                        2 -> Intent(this, ClientePracticaActivity::class.java)
                        else -> Intent(this, ClientePracticaActivity::class.java).putExtra(ClientePracticaActivity.EXTRA_ORIGINAL, true)
                    }
                    startActivity(destino)
                }.show()
        }
        findViewById<Button>(R.id.menu_pendientes).setOnClickListener {
            startActivity(Intent(this, PendientesActivity::class.java))
        }
        findViewById<Button>(R.id.menu_taller13).setOnClickListener {
            startActivity(Intent(this, DispositivosActivity::class.java))
        }
        findViewById<Button>(R.id.menu_dispositivos).setOnClickListener {
            AlertDialog.Builder(this).setTitle("Taller 11")
                .setItems(arrayOf("Dispositivos", "Libros")) { _, opcion ->
                    if (opcion == 0) startActivity(Intent(this, ListaT11Activity::class.java))
                    else startActivity(Intent(this, LibrosActivity::class.java))
                }.show()
        }
        findViewById<Button>(R.id.menu_contactos).setOnClickListener {
            AlertDialog.Builder(this).setTitle("Taller 12")
                .setItems(arrayOf("Lista", "Cuadrícula")) { _, opcion ->
                    startActivity(Intent(this, ContactosActivity::class.java)
                        .putExtra(ContactosActivity.EXTRA_GRID, opcion == 1)
                        .putExtra(ContactosActivity.EXTRA_INTENTS, false))
                }.show()
        }
        findViewById<Button>(R.id.menu_taller15).setOnClickListener {
            startActivity(Intent(this, MenuTaller15Activity::class.java))
        }
        findViewById<Button>(R.id.menu_tarea16).setOnClickListener {
            startActivity(Intent(this, MenuActivity::class.java))
        }
        findViewById<Button>(R.id.menu_taller14).setOnClickListener {
            startActivity(Intent(this, ContactosActivity::class.java).putExtra(ContactosActivity.EXTRA_INTENTS, true))
        }
    }
}
