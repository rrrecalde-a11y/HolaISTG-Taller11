package ec.istg.edu.ec.holaistg

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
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

        // Conserva el margen del XML sin tapar la lista con las barras del sistema.
        val main = findViewById<android.view.View>(R.id.main)
        val margen = main.paddingLeft
        ViewCompat.setOnApplyWindowInsetsListener(main) { vista, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            vista.setPadding(margen + barras.left, margen + barras.top,
                margen + barras.right, margen + barras.bottom)
            insets
        }

        val rv = findViewById<RecyclerView>(R.id.rvContactos)

        // Prueba del profesor: cambia temporalmente esta línea a GridLayoutManager(this, 2).
        rv.layoutManager = LinearLayoutManager(this)
        // Acceso adicional a la cuadrícula desde el menú unificado.
        if (intent.getBooleanExtra(EXTRA_GRID, false)) {
            rv.layoutManager = GridLayoutManager(this, 2)
        }

        val btnMapa = findViewById<Button>(R.id.btnMapa)
        val modoIntents = intent.getBooleanExtra(EXTRA_INTENTS, !intent.getBooleanExtra(EXTRA_GRID, false))
        if (modoIntents) {
            btnMapa.visibility = View.VISIBLE
            rv.adapter = ContactoAdapter(
                Agenda.contactos,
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
            rv.adapter = ContactoAdapter(Agenda.contactos) { contacto ->
                Toast.makeText(this, contacto.nombre, Toast.LENGTH_SHORT).show()
            }
        }
    }
}
