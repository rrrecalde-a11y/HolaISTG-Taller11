package ec.istg.edu.ec.holaistg

import android.os.Bundle
import android.view.ViewGroup.LayoutParams.MATCH_PARENT
import android.view.ViewGroup.LayoutParams.WRAP_CONTENT
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ScrollView
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ClientePracticaActivity : AppCompatActivity() {
    companion object {
        const val EXTRA_ORIGINAL = "original"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = if (intent.getBooleanExtra(EXTRA_ORIGINAL, false)) {
            R.layout.activity_cliente_practica_inicial
        } else {
            R.layout.activity_cliente_practica
        }

        val scroll = ScrollView(this).apply { isFillViewport = true }
        val form = layoutInflater.inflate(layout, scroll, false)
        scroll.addView(form, MATCH_PARENT, WRAP_CONTENT)
        setContentView(scroll)

        val nombre = findViewById<EditText>(R.id.etNombre)
        val telefono = findViewById<EditText>(R.id.etTelefono)
        val ciudad = findViewById<Spinner>(R.id.spCiudad)
        val activo = findViewById<CheckBox>(R.id.cbActivo)

        findViewById<Button>(R.id.btnGuardar).setOnClickListener {
            val estado = if (activo.isChecked) R.string.activo else R.string.inactivo
            val resumen = getString(
                R.string.resumen_cliente,
                nombre.text.toString().trim(),
                telefono.text.toString().trim(),
                ciudad.selectedItem.toString(),
                getString(estado),
            )
            Toast.makeText(this, resumen, Toast.LENGTH_LONG).show()
        }
        findViewById<Button>(R.id.btnCancelar).setOnClickListener { finish() }
    }
}
