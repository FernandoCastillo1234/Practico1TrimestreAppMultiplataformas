package com.example.techsupport.adapter

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.techsupport.R
import com.example.techsupport.databinding.ItemIncidenciaBinding
import com.example.techsupport.model.Incidencia

class IncidenciaAdapter(
    private val incidencias: List<Incidencia>,
    private val onClick: (Incidencia) -> Unit
) : RecyclerView.Adapter<IncidenciaAdapter.IncidenciaViewHolder>() {

    inner class IncidenciaViewHolder(private val binding: ItemIncidenciaBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(incidencia: Incidencia) {
            val context = binding.root.context
            binding.ivImagen.setImageResource(incidencia.imagen)
            binding.tvTitulo.text = incidencia.titulo
            binding.tvEquipo.text = incidencia.equipoAula
            binding.tvFechaHora.text =
                context.getString(R.string.fecha_hora_formato, incidencia.fecha, incidencia.hora)
            binding.tvEstado.setText(if (incidencia.resuelta) R.string.resuelta else R.string.pendiente)
            binding.tvEstado.backgroundTintList = ColorStateList.valueOf(
                ContextCompat.getColor(
                    context,
                    if (incidencia.resuelta) R.color.estado_resuelta else R.color.estado_pendiente
                )
            )
            binding.root.setOnClickListener { onClick(incidencia) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IncidenciaViewHolder {
        val binding = ItemIncidenciaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return IncidenciaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: IncidenciaViewHolder, position: Int) {
        holder.bind(incidencias[position])
    }

    override fun getItemCount() = incidencias.size
}
