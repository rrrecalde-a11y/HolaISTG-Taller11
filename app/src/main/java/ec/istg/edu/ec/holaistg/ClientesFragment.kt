package ec.istg.edu.ec.holaistg

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class ClientesFragment : Fragment(R.layout.fragment_clientes) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<TextView>(R.id.tvLista).text = Datos.clientes.mapIndexed { i, valor -> "${i + 1}.  $valor" }.joinToString("\n")
        Log.d("FRAG", "Clientes: onViewCreated")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d("FRAG", "Clientes: onDestroyView")
    }
}
