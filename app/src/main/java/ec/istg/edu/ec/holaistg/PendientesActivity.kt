package ec.istg.edu.ec.holaistg

import android.os.Bundle
import com.google.android.material.snackbar.Snackbar
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat

class PendientesActivity : AppCompatActivity() {
    private val tareas = mutableListOf<String>()
    private lateinit var filas: ArrayAdapter<String>
    private lateinit var titulo: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContentView(R.layout.activity_pendientes)
        val raiz = findViewById<android.view.View>(R.id.main)
        val margen = raiz.paddingLeft
        ViewCompat.setOnApplyWindowInsetsListener(raiz) { vista, insets ->
            val espacio = insets.getInsets(WindowInsetsCompat.Type.systemBars() or
                WindowInsetsCompat.Type.ime() or WindowInsetsCompat.Type.displayCutout())
            vista.setPadding(margen + espacio.left, margen + espacio.top,
                margen + espacio.right, margen + espacio.bottom)
            insets
        }

        titulo = findViewById(R.id.tvTitulo)
        val entrada = findViewById<EditText>(R.id.etPendiente)
        val lista = findViewById<ListView>(R.id.lvPendientes)
        val boton = findViewById<Button>(R.id.btnAgregar)
        val iniciales = savedInstanceState?.getStringArrayList("tareas")
            ?: resources.getStringArray(R.array.agenda_inicio).toList()
        tareas.addAll(iniciales)
        filas = ArrayAdapter(this, android.R.layout.simple_list_item_1, tareas)
        lista.adapter = filas
        lista.emptyView = findViewById<TextView>(R.id.tvVacio)
        actualizarTitulo()

        boton.setOnClickListener {
            val texto = entrada.text.toString().trim()
            val error = when {
                texto.isEmpty() -> R.string.agenda_error
                tareas.any { it.equals(texto, ignoreCase = true) } -> R.string.agenda_repetida
                else -> null
            }
            if (error != null) {
                entrada.requestFocus()
                entrada.error = getString(error)
                return@setOnClickListener
            }
            filas.add(texto)
            entrada.text.clear()
            entrada.error = null
            actualizarTitulo()
            lista.setSelection(tareas.lastIndex)
        }

        entrada.imeOptions = android.view.inputmethod.EditorInfo.IME_ACTION_DONE
        entrada.setOnEditorActionListener { _, accion, _ ->
            if (accion == android.view.inputmethod.EditorInfo.IME_ACTION_DONE) {
                boton.performClick()
                true
            } else false
        }

        lista.setOnItemClickListener { _, _, posicion, _ ->
            val mensaje = getString(R.string.agenda_seleccion, tareas[posicion])
            Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
        }

        lista.setOnItemLongClickListener { _, _, posicion, _ ->
            AlertDialog.Builder(this)
                .setTitle(R.string.agenda_quitar)
                .setMessage(tareas[posicion])
                .setNegativeButton(android.R.string.cancel, null)
                .setPositiveButton(R.string.agenda_si) { _, _ ->
                    val eliminada = tareas.removeAt(posicion)
                    filas.notifyDataSetChanged()
                    actualizarTitulo()
                    Snackbar.make(raiz, R.string.t10_borrada, Snackbar.LENGTH_LONG)
                        .setAction(R.string.t10_deshacer) {
                            if (tareas.none { it.equals(eliminada, ignoreCase = true) }) {
                                val indice = posicion.coerceAtMost(tareas.size)
                                filas.insert(eliminada, indice)
                                actualizarTitulo()
                                lista.setSelection(indice)
                            } else {
                                Toast.makeText(this, R.string.agenda_repetida, Toast.LENGTH_SHORT).show()
                            }
                        }.show()
                }.show()
            true
        }
    }

    private fun actualizarTitulo() {
        titulo.text = getString(R.string.agenda_contador, tareas.size)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putStringArrayList("tareas", ArrayList(tareas))
        super.onSaveInstanceState(outState)
    }
}
