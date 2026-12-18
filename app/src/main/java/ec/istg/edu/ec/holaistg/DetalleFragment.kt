package ec.istg.edu.ec.holaistg

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class DetalleFragment : Fragment(R.layout.fragment_detalle) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val nombre = requireArguments().getString("producto") ?: return
        view.findViewById<TextView>(R.id.tvNombre).text = nombre
        val precio = Datos.precios[nombre] ?: return
        view.findViewById<TextView>(R.id.tvPrecio).text = getString(R.string.precio_unitario, precio)
    }
}
