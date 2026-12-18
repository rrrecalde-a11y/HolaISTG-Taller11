package ec.istg.edu.ec.holaistg

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.util.Log
import androidx.recyclerview.widget.RecyclerView
import android.graphics.Color
import com.google.android.material.card.MaterialCardView

class DispositivoAdapter(
    private val datos: MutableList<Dispositivo>,
    private val alTocar: (Dispositivo) -> Unit,
    private val alCambiar: () -> Unit
) : RecyclerView.Adapter<DispositivoAdapter.VH>() {

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val icono: ImageView = v.findViewById(R.id.ivIcono)
        val nombre: TextView = v.findViewById(R.id.tvNombre)
        val desc: TextView = v.findViewById(R.id.tvDescripcion)
        val tarjeta: MaterialCardView = v.findViewById(R.id.cardDispositivo)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        Log.d("DispositivoAdapter", "Creando ViewHolder")
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_dispositivo_card, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(h: VH, position: Int) {
        val d = datos[position]
        h.icono.setImageResource(d.icono)
        h.nombre.text = d.nombre
        h.desc.text = d.descripcion
        h.itemView.setOnClickListener { alTocar(d) }
        // Refuerzo 2: restaurar tambien el borde al reutilizar una tarjeta.
        val pantallaGrande = d.icono in setOf(
            R.drawable.ic_tablet, R.drawable.ic_plegable,
            R.drawable.ic_tv, R.drawable.ic_chromebook
        )
        h.tarjeta.strokeColor = if (pantallaGrande) Color.rgb(0, 150, 136) else Color.TRANSPARENT
        h.tarjeta.strokeWidth = if (pantallaGrande)
            (2 * h.itemView.resources.displayMetrics.density).toInt().coerceAtLeast(1) else 0
        h.itemView.setOnLongClickListener {
            val pos = h.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) quitar(pos)
            true
        }
    }

    override fun getItemCount() = datos.size

    fun agregar(d: Dispositivo) {
        datos.add(0, d)
        notifyItemInserted(0)
        alCambiar()
    }

    fun quitar(pos: Int) {
        if (pos in datos.indices) {
            datos.removeAt(pos)
            notifyItemRemoved(pos)
            alCambiar()
        }
    }
 }
