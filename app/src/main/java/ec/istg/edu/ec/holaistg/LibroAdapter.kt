package ec.istg.edu.ec.holaistg

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
class LibroAdapter(private val context: Context, private val libros: List<Libro>) : BaseAdapter() {
 private class ViewHolder(v: View) {
  val ivPortada: ImageView = v.findViewById(R.id.ivPortada)
  val tvTitulo: TextView = v.findViewById(R.id.tvTitulo)
  val tvAutor: TextView = v.findViewById(R.id.tvAutor)
 }
 override fun getCount() = libros.size
 override fun getItem(position: Int) = libros[position]
 override fun getItemId(position: Int) = position.toLong()
 override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
  val celda = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_libro, parent, false).also { it.tag = ViewHolder(it) }
  val h = celda.tag as ViewHolder
  val libro = getItem(position)
  h.ivPortada.setImageResource(libro.portada)
  h.tvTitulo.text = libro.titulo
  h.tvAutor.text = libro.autor
  return celda
 }
}
