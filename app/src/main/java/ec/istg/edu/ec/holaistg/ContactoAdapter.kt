package ec.istg.edu.ec.holaistg

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ContactoAdapter(
    private var datos: List<Contacto>,
    private val alMantener: ((Contacto) -> Unit)? = null,
    private val alTocar: (Contacto) -> Unit
) : RecyclerView.Adapter<ContactoAdapter.ContactoViewHolder>() {
    // Guarda las dos vistas para reutilizarlas al desplazar la lista.
    class ContactoViewHolder(vista: View) : RecyclerView.ViewHolder(vista) {
        val nombre: TextView = vista.findViewById(R.id.tvNombre)
        val telefono: TextView = vista.findViewById(R.id.tvTelefono)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactoViewHolder {
        val fila = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_contacto, parent, false)
        return ContactoViewHolder(fila)
    }

    override fun onBindViewHolder(holder: ContactoViewHolder, position: Int) {
        val contacto = datos[position]
        holder.nombre.text = contacto.nombre
        holder.telefono.text = contacto.telefono
        holder.itemView.setOnClickListener { alTocar(contacto) }
        if (alMantener != null) {
            holder.itemView.setOnLongClickListener {
                alMantener.invoke(contacto)
                true
            }
        } else {
            holder.itemView.setOnLongClickListener(null)
            holder.itemView.isLongClickable = false
        }
    }

    fun mostrar(resultados: List<Contacto>) {
        datos = resultados
        notifyDataSetChanged()
    }

    override fun getItemCount(): Int = datos.size
}
