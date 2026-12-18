package ec.istg.edu.ec.holaistg

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment

class MenuTaller15Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu_t15)
        if (savedInstanceState == null) mostrar(ClientesFragment(), pila = false)
        findViewById<Button>(R.id.btnClientes).setOnClickListener { mostrar(ClientesFragment()) }
        findViewById<Button>(R.id.btnProveedores).setOnClickListener { mostrar(ProveedoresFragment()) }
        findViewById<Button>(R.id.btnProductos).setOnClickListener { mostrar(ProductosTaller15Fragment()) }
    }

    private fun mostrar(f: Fragment, pila: Boolean = true) {
        val tx = supportFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.contenedor, f)
        if (pila) tx.addToBackStack(null)
        tx.commit()
    }
}
