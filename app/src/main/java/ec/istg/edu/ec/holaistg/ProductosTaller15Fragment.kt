package ec.istg.edu.ec.holaistg

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class ProductosTaller15Fragment : Fragment(R.layout.fragment_productos_t15) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<TextView>(R.id.tvLista).text = Datos.productos.mapIndexed { i, valor -> "${i + 1}.  $valor" }.joinToString("\n")
        Log.d("FRAG", "Productos: onViewCreated")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d("FRAG", "Productos: onDestroyView")
    }
}
