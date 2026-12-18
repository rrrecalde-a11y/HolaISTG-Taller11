package ec.istg.edu.ec.holaistg

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ListaT11Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_t11)
        val lista = findViewById<ListView>(R.id.lvEquipos)
        val equipos = EquiposT11Adapter(Catalogo.dispositivos)
        lista.adapter = equipos
        lista.setOnItemClickListener { _, _, posicion, _ ->
            val equipo = equipos.getItem(posicion)
            startActivity(Intent(this, DetalleActivity::class.java).apply {
                putExtra(DetalleActivity.EXTRA_NOMBRE, equipo.nombre)
                putExtra(DetalleActivity.EXTRA_DESCRIPCION, equipo.descripcion)
                putExtra(DetalleActivity.EXTRA_ICONO, equipo.icono)
            })
        }
        findViewById<Button>(R.id.btnLibros).setOnClickListener {
            startActivity(Intent(this, LibrosActivity::class.java))
        }
    }
}

private class EquiposT11Adapter(private val datos: List<Dispositivo>) : BaseAdapter() {
    private class ViewHolder(vista: View) {
        val icono = vista.findViewById<ImageView>(R.id.ivIcono)
        val titulo = vista.findViewById<TextView>(R.id.tvNombre)
        val descripcion = vista.findViewById<TextView>(R.id.tvDescripcion)
    }

    override fun getCount() = datos.size
    override fun getItem(position: Int) = datos[position]
    override fun getItemId(position: Int) = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val fila = convertView ?: LayoutInflater.from(parent.context)
            .inflate(R.layout.item_dispositivo, parent, false).also { it.tag = ViewHolder(it) }
        val vistas = fila.tag as ViewHolder
        val equipo = getItem(position)
        vistas.titulo.text = equipo.nombre
        vistas.descripcion.text = equipo.descripcion
        vistas.icono.setImageResource(equipo.icono)
        return fila
    }
}
