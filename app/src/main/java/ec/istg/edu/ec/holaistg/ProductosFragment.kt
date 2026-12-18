package ec.istg.edu.ec.holaistg

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class ProductosFragment : Fragment(R.layout.fragment_productos) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val lista = view.findViewById<LinearLayout>(R.id.lista)
        Datos.productos.forEach { nombre ->
            val boton = Button(requireContext()).apply {
                text = nombre + " · " + Datos.precios.getValue(nombre)
                isAllCaps = false
            }
            boton.setOnClickListener {
                findNavController().navigate(R.id.action_productos_to_detalle, bundleOf("producto" to nombre))
            }
            lista.addView(boton)
        }
    }
}
