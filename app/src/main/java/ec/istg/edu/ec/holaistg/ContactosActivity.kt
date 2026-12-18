package ec.istg.edu.ec.holaistg

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import androidx.core.widget.doAfterTextChanged
import android.widget.EditText
import android.widget.TextView
import android.view.View
import android.widget.Button
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ContactosActivity : AppCompatActivity() {
    companion object {
        const val EXTRA_GRID = "mostrar_grid"
        const val EXTRA_INTENTS = "intents_implicitos"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_contactos)


        val main = findViewById<android.view.View>(R.id.main)
        val margen = main.paddingLeft
        ViewCompat.setOnApplyWindowInsetsListener(main) { vista, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            vista.setPadding(margen + barras.left, margen + barras.top,
                margen + barras.right, margen + barras.bottom)
            insets
        }

        val rv = findViewById<RecyclerView>(R.id.rvContactos)

        rv.layoutManager = LinearLayoutManager(this)
        if (intent.getBooleanExtra(EXTRA_GRID, false)) {
            rv.layoutManager = GridLayoutManager(this, 2)
        }

        val btnMapa = findViewById<Button>(R.id.btnMapa)
        val modoIntents = intent.getBooleanExtra(EXTRA_INTENTS, !intent.getBooleanExtra(EXTRA_GRID, false))
        val directorio = if (modoIntents) Agenda.proveedores else Agenda.contactos
        val titulo = findViewById<TextView>(R.id.tvTitulo)
        val ayuda = findViewById<TextView>(R.id.ayudaContacto)
        val pista = if (modoIntents) R.string.uso_proveedor else R.string.uso_clase
        val encabezado = if (modoIntents) R.string.titulo_proveedor else R.string.titulo_clase
        if (modoIntents) {
            btnMapa.visibility = View.VISIBLE
            rv.adapter = ContactoAdapter(
                directorio,
                alMantener = { contacto ->
                    val compartir = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, "${contacto.nombre}: ${contacto.telefono}")
                    }
                    try {
                        startActivity(Intent.createChooser(compartir, getString(R.string.compartir_contacto)))
                    } catch (e: ActivityNotFoundException) {
                        Toast.makeText(this, R.string.sin_app, Toast.LENGTH_SHORT).show()
                    }
                },
                alTocar = { contacto ->
                    val marcador = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${contacto.telefono}"))
                    try {
                        startActivity(marcador)
                    } catch (e: ActivityNotFoundException) {
                        Toast.makeText(this, R.string.sin_app, Toast.LENGTH_SHORT).show()
                    }
                }
            )
            btnMapa.setOnClickListener {
                val lugar = Uri.encode("Instituto Superior Tecnológico Guayaquil, Guayaquil, Ecuador")
                val mapa = Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=$lugar"))
                try {
                    startActivity(mapa)
                } catch (e: ActivityNotFoundException) {
                    Toast.makeText(this, R.string.sin_app, Toast.LENGTH_SHORT).show()
                }
            }
        } else {
            btnMapa.visibility = View.GONE
            rv.adapter = ContactoAdapter(directorio) { contacto ->
                Toast.makeText(this, contacto.nombre, Toast.LENGTH_SHORT).show()
            }
        }
        val buscador = findViewById<EditText>(R.id.buscador)
        fun filtrar(consulta: String) {
            val texto = consulta.trim()
            val resultados = directorio.filter {
                it.nombre.contains(texto, ignoreCase = true) || it.telefono.contains(texto)
            }
            (rv.adapter as ContactoAdapter).mostrar(resultados)
            titulo.text = getString(encabezado, resultados.size)
            ayuda.setText(if (resultados.isEmpty()) R.string.sin_resultados else pista)
        }
        buscador.doAfterTextChanged { filtrar(it.toString()) }
        filtrar(buscador.text.toString())
    }
}
