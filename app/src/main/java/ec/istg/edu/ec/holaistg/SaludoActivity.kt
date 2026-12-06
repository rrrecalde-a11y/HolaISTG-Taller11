package ec.istg.edu.ec.holaistg

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SaludoActivity : AppCompatActivity() {
    private var contador = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_saludo)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val resultado = findViewById<TextView>(R.id.etResultado)
        findViewById<Button>(R.id.etSaludar).setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            contador++
            val saludo = if (nombre.isEmpty()) {
                getString(R.string.saludo_anonimo)
            } else {
                getString(R.string.saludo_nombre, nombre)
            }
            resultado.text = getString(R.string.saludo_contador, saludo, contador)
        }
        findViewById<Button>(R.id.btnAbrirFicha).setOnClickListener {
            startActivity(Intent(this, ClienteActivity::class.java))
        }
        findViewById<Button>(R.id.btnAbrirFichaOriginal).setOnClickListener {
            startActivity(Intent(this, ClienteActivity::class.java).putExtra(ClienteActivity.EXTRA_ORIGINAL, true))
        }
    }
}
