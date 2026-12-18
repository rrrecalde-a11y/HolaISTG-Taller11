package ec.istg.edu.ec.holaistg

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class ProveedoresFragment : Fragment(R.layout.fragment_proveedores) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<TextView>(R.id.tvLista).text = Datos.proveedores.mapIndexed { i, valor -> "${i + 1}.  $valor" }.joinToString("\n")
        Log.d("FRAG", "Proveedores: onViewCreated")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d("FRAG", "Proveedores: onDestroyView")
    }
}
