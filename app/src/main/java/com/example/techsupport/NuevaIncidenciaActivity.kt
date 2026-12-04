package com.example.techsupport

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.widget.doAfterTextChanged
import androidx.core.view.WindowInsetsCompat
import com.example.techsupport.databinding.ActivityNuevaIncidenciaBinding
import com.example.techsupport.model.Incidencia
import com.example.techsupport.model.TipoIncidencia
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter

class NuevaIncidenciaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNuevaIncidenciaBinding
    private var fecha: LocalDate = LocalDate.now()
    private var hora: LocalTime = LocalTime.now().withSecond(0).withNano(0)
    private val formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy")
    private val formatoHora = DateTimeFormatter.ofPattern("HH:mm")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityNuevaIncidenciaBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime())
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets
        }

        binding.toolbar.setNavigationOnClickListener { finish() }

        binding.spTipo.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            TipoIncidencia.entries
        )

        actualizarFecha()
        actualizarHora()

        binding.btnFecha.setOnClickListener {
            DatePickerDialog(
                this,
                { _, anio, mes, dia ->
                    fecha = LocalDate.of(anio, mes + 1, dia)
                    actualizarFecha()
                },
                fecha.year,
                fecha.monthValue - 1,
                fecha.dayOfMonth
            ).show()
        }

        binding.btnHora.setOnClickListener {
            TimePickerDialog(
                this,
                { _, h, m ->
                    hora = LocalTime.of(h, m)
                    actualizarHora()
                },
                hora.hour,
                hora.minute,
                true
            ).show()
        }

        binding.etTitulo.doAfterTextChanged { binding.tilTitulo.error = null }
        binding.etEquipo.doAfterTextChanged { binding.tilEquipo.error = null }
        binding.etDescripcion.doAfterTextChanged { binding.tilDescripcion.error = null }

        binding.btnGuardar.setOnClickListener { guardar() }
    }

    private fun actualizarFecha() {
        binding.btnFecha.text = getString(R.string.fecha_formato, fecha.format(formatoFecha))
    }

    private fun actualizarHora() {
        binding.btnHora.text = getString(R.string.hora_formato, hora.format(formatoHora))
    }

    private fun guardar() {
        val titulo = binding.etTitulo.text.toString().trim()
        val equipo = binding.etEquipo.text.toString().trim()
        val descripcion = binding.etDescripcion.text.toString().trim()
        val tipo = binding.spTipo.selectedItem as? TipoIncidencia

        binding.tilTitulo.error = if (titulo.isEmpty()) getString(R.string.campo_obligatorio) else null
        binding.tilEquipo.error = if (equipo.isEmpty()) getString(R.string.campo_obligatorio) else null
        binding.tilDescripcion.error = if (descripcion.isEmpty()) getString(R.string.campo_obligatorio) else null
        binding.tvErrorImagen.visibility = if (tipo == null) View.VISIBLE else View.GONE

        if (titulo.isEmpty() || equipo.isEmpty() || descripcion.isEmpty() || tipo == null) return

        val incidencia = Incidencia(
            id = System.currentTimeMillis(),
            titulo = titulo,
            equipoAula = equipo,
            descripcion = descripcion,
            fecha = fecha.format(formatoFecha),
            hora = hora.format(formatoHora),
            tipo = tipo
        )
        setResult(RESULT_OK, Intent().putExtra(MainActivity.EXTRA_INCIDENCIA, incidencia))
        finish()
    }
}
