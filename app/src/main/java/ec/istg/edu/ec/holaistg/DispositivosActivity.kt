package ec.istg.edu.ec.holaistg

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.GridLayoutManager
import com.google.android.material.button.MaterialButton
import android.widget.EditText
import android.widget.TextView

class DispositivosActivity : AppCompatActivity() {
    private lateinit var rv: RecyclerView
    private lateinit var adaptador: DispositivoAdapter
    private lateinit var btnModo: MaterialButton
    private var enLista = true
    private lateinit var datos: MutableList<Dispositivo>
    private lateinit var titulo: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dispositivos)
        rv = findViewById(R.id.rvDispositivos)
        datos = restaurarDatos(savedInstanceState)
        titulo = findViewById(R.id.tvTituloCatalogo)
        adaptador = DispositivoAdapter(datos, { d ->
            startActivity(Intent(this, DetalleActivity::class.java).apply {
                putExtra(DetalleActivity.EXTRA_NOMBRE, d.nombre)
                putExtra(DetalleActivity.EXTRA_DESCRIPCION, d.descripcion)
                putExtra(DetalleActivity.EXTRA_ICONO, d.icono)
            })
        }, { actualizarTitulo() })
        rv.adapter = adaptador
        btnModo = findViewById(R.id.btnModo)
        enLista = savedInstanceState?.getBoolean("enLista", true) ?: true
        aplicarModo()
        btnModo.setOnClickListener {
            enLista = !enLista
            aplicarModo()
        }
        actualizarTitulo()
        val etNuevo = findViewById<EditText>(R.id.etNuevo)
        findViewById<MaterialButton>(R.id.btnAgregar).setOnClickListener {
            val nombre = etNuevo.text.toString().trim()
            if (nombre.isEmpty()) {
                etNuevo.error = getString(R.string.pista_nuevo)
                return@setOnClickListener
            }
            if (datos.any { it.nombre.equals(nombre, ignoreCase = true) }) {
                etNuevo.error = getString(R.string.equipo_duplicado)
                return@setOnClickListener
            }
            adaptador.agregar(Dispositivo(nombre, getString(R.string.descripcion_nueva), R.drawable.ic_telefono))
            rv.scrollToPosition(0)
            etNuevo.text.clear()
        }
        findViewById<Button>(R.id.btnLibros).setOnClickListener {
            startActivity(Intent(this, LibrosActivity::class.java))
        }
    }

    private fun aplicarModo() {
        rv.layoutManager = if (enLista) LinearLayoutManager(this)
        else GridLayoutManager(this, resources.getInteger(R.integer.columnas))
        btnModo.setText(if (enLista) R.string.ver_cuadricula else R.string.ver_lista)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean("enLista", enLista)
        outState.putStringArrayList("nombres", ArrayList(datos.map { it.nombre }))
        outState.putStringArrayList("descripciones", ArrayList(datos.map { it.descripcion }))
        outState.putIntArray("iconos", datos.map { it.icono }.toIntArray())
    }

    // Refuerzo 1: el contador se actualiza al insertar y eliminar.
    private fun actualizarTitulo() {
        titulo.text = getString(R.string.titulo_catalogo_contador, adaptador.itemCount)
    }

    private fun restaurarDatos(estado: Bundle?): MutableList<Dispositivo> {
        val nombres = estado?.getStringArrayList("nombres")
        val descripciones = estado?.getStringArrayList("descripciones")
        val iconos = estado?.getIntArray("iconos")
        if (nombres != null && descripciones != null && iconos != null &&
            nombres.size == descripciones.size && nombres.size == iconos.size) {
            return nombres.indices.map { Dispositivo(nombres[it], descripciones[it], iconos[it]) }.toMutableList()
        }
        return Catalogo.dispositivos.toMutableList()
    }
}
