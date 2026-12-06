package ec.istg.edu.ec.holaistg

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import android.util.Log
class DispositivoAdapter(private val context: Context, private val datos: List<Dispositivo>) : BaseAdapter() {
 private class ViewHolder(v: View) {
  val ivIcono: ImageView = v.findViewById(R.id.ivIcono)
  val tvNombre: TextView = v.findViewById(R.id.tvNombre)
  val tvDescripcion: TextView = v.findViewById(R.id.tvDescripcion)
 }
 override fun getCount() = datos.size
 override fun getItem(position: Int) = datos[position]
 override fun getItemId(position: Int) = position.toLong()
 override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
  val fila: View
  val holder: ViewHolder
  if (convertView == null) {
   Log.d("DispositivoAdapter", "Inflando fila para la posición $position")
   fila = LayoutInflater.from(context).inflate(R.layout.item_dispositivo, parent, false)
   holder = ViewHolder(fila)
   fila.tag = holder
  } else {
   Log.d("DispositivoAdapter", "Reutilizando fila para la posición $position")
   fila = convertView
   holder = fila.tag as ViewHolder
  }
  val d = getItem(position)
  holder.ivIcono.setImageResource(d.icono)
  holder.tvNombre.text = d.nombre
  holder.tvDescripcion.text = d.descripcion
  return fila
 }
}
