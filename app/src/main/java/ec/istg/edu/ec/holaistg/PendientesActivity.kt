package ec.istg.edu.ec.holaistg

import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PendientesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pendientes)
        val margen = (16 * resources.displayMetrics.density).toInt()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(barras.left + margen, barras.top + margen,
                barras.right + margen, barras.bottom + margen)
            insets
        }
        val etPendiente = findViewById<EditText>(R.id.etPendiente)
        val btnAgregar = findViewById<Button>(R.id.btnAgregar)
        val lvPendientes = findViewById<ListView>(R.id.lvPendientes)
        val tvVacio = findViewById<TextView>(R.id.tvVacio)
        val pendientes = mutableListOf(
            "Realizar taller de Kotlin",
            "Repasar ConstraintLayout",
            "Estudiar ListView"
        )
        val adaptador = ArrayAdapter(this, android.R.layout.simple_list_item_1, pendientes)
        lvPendientes.adapter = adaptador
        lvPendientes.emptyView = tvVacio
        btnAgregar.setOnClickListener {
            val texto = etPendiente.text.toString().trim()
            if (texto.isEmpty()) {
                etPendiente.error = getString(R.string.error_pendiente_vacio)
            } else {
                adaptador.add(texto)
                etPendiente.text.clear()
            }
        }
        lvPendientes.setOnItemClickListener { _, _, position, _ ->
            val pendiente = adaptador.getItem(position)
            Toast.makeText(this, getString(R.string.elegiste, pendiente), Toast.LENGTH_SHORT).show()
        }
        lvPendientes.setOnItemLongClickListener { _, _, position, _ ->
            pendientes.removeAt(position)
            adaptador.notifyDataSetChanged()
            true
        }
    }
}
