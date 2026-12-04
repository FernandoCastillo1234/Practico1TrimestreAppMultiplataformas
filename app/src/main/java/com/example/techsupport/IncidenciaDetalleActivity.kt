package com.example.techsupport

import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.IntentCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.techsupport.databinding.ActivityIncidenciaDetalleBinding
import com.example.techsupport.model.Incidencia

class IncidenciaDetalleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityIncidenciaDetalleBinding
    private lateinit var incidencia: Incidencia

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityIncidenciaDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        incidencia = IntentCompat.getSerializableExtra(
            intent, MainActivity.EXTRA_INCIDENCIA, Incidencia::class.java
        ) ?: run {
            finish()
            return
        }

        binding.toolbar.setNavigationOnClickListener { devolverIncidencia() }
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                devolverIncidencia()
            }
        })

        binding.tvTitulo.text = incidencia.titulo
        binding.tvEquipo.text = getString(R.string.equipo_formato, incidencia.equipoAula)
        binding.tvFecha.text = getString(R.string.fecha_formato, incidencia.fecha)
        binding.tvHora.text = getString(R.string.hora_formato, incidencia.hora)
        binding.ivImagen.setImageResource(incidencia.imagen)
        binding.tvDescripcion.text = incidencia.descripcion

        binding.btnCambiarEstado.setOnClickListener {
            incidencia = incidencia.copy(resuelta = !incidencia.resuelta)
            mostrarEstado()
        }

        mostrarEstado()
    }

    private fun mostrarEstado() {
        binding.tvEstado.setText(if (incidencia.resuelta) R.string.resuelta else R.string.pendiente)
        binding.tvEstado.backgroundTintList = ColorStateList.valueOf(
            ContextCompat.getColor(
                this,
                if (incidencia.resuelta) R.color.estado_resuelta else R.color.estado_pendiente
            )
        )
        binding.btnCambiarEstado.setText(
            if (incidencia.resuelta) R.string.marcar_pendiente else R.string.marcar_resuelta
        )
    }

    private fun devolverIncidencia() {
        setResult(RESULT_OK, Intent().putExtra(MainActivity.EXTRA_INCIDENCIA, incidencia))
        finish()
    }
}
