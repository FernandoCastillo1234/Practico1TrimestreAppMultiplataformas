package com.example.techsupport

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.IntentCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.techsupport.adapter.IncidenciaAdapter
import com.example.techsupport.databinding.ActivityMainBinding
import com.example.techsupport.model.Incidencia
import com.example.techsupport.model.TipoIncidencia

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val incidencias = mutableListOf<Incidencia>()
    private lateinit var adapter: IncidenciaAdapter

    private val nuevaIncidenciaLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { resultado ->
            if (resultado.resultCode == RESULT_OK) {
                val incidencia = resultado.data?.let {
                    IntentCompat.getSerializableExtra(it, EXTRA_INCIDENCIA, Incidencia::class.java)
                } ?: return@registerForActivityResult
                incidencias.add(0, incidencia)
                adapter.notifyItemInserted(0)
                binding.rvIncidencias.scrollToPosition(0)
                Toast.makeText(this, R.string.incidencia_guardada, Toast.LENGTH_SHORT).show()
            }
        }

    private val detalleLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { resultado ->
            if (resultado.resultCode == RESULT_OK) {
                val actualizada = resultado.data?.let {
                    IntentCompat.getSerializableExtra(it, EXTRA_INCIDENCIA, Incidencia::class.java)
                } ?: return@registerForActivityResult
                val posicion = incidencias.indexOfFirst { it.id == actualizada.id }
                if (posicion != -1) {
                    incidencias[posicion] = actualizada
                    adapter.notifyItemChanged(posicion)
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setSupportActionBar(binding.toolbar)

        cargarDatosEjemplo()

        adapter = IncidenciaAdapter(incidencias) { incidencia ->
            val intent = Intent(this, IncidenciaDetalleActivity::class.java)
            intent.putExtra(EXTRA_INCIDENCIA, incidencia)
            detalleLauncher.launch(intent)
        }
        binding.rvIncidencias.layoutManager = LinearLayoutManager(this)
        binding.rvIncidencias.adapter = adapter

        binding.swipeRefresh.setColorSchemeResources(R.color.tech_primary)
        binding.swipeRefresh.setOnRefreshListener {
            ordenarIncidencias()
            binding.swipeRefresh.isRefreshing = false
        }
    }

    override fun onCreateOptionsMenu(menu: android.view.Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: android.view.MenuItem): Boolean {
        if (item.itemId == R.id.action_nueva) {
            nuevaIncidenciaLauncher.launch(Intent(this, NuevaIncidenciaActivity::class.java))
            return true
        }
        return super.onOptionsItemSelected(item)
    }

    private fun ordenarIncidencias() {
        val ordenadas = incidencias.sortedWith(
            compareBy<Incidencia> { it.resuelta }.thenByDescending { it.fechaHora() }
        )
        incidencias.clear()
        incidencias.addAll(ordenadas)
        adapter.notifyItemRangeChanged(0, incidencias.size)
        binding.rvIncidencias.scrollToPosition(0)
    }

    private fun cargarDatosEjemplo() {
        incidencias.addAll(
            listOf(
                Incidencia(
                    id = 1L,
                    titulo = "Proyector sin imagen",
                    equipoAula = "Aula 12",
                    descripcion = "El proyector no muestra señal desde el portátil del docente.",
                    fecha = "27/11/2026",
                    hora = "10:35",
                    resuelta = false,
                    tipo = TipoIncidencia.PROYECTOR
                ),
                Incidencia(
                    id = 2L,
                    titulo = "Wi-Fi intermitente",
                    equipoAula = "Laboratorio A",
                    descripcion = "La conexión inalámbrica se cae cada pocos minutos.",
                    fecha = "26/11/2026",
                    hora = "12:10",
                    resuelta = true,
                    tipo = TipoIncidencia.CONEXION
                ),
                Incidencia(
                    id = 3L,
                    titulo = "Impresora atascada",
                    equipoAula = "Sala de profesores",
                    descripcion = "La impresora muestra error de papel atascado.",
                    fecha = "25/11/2026",
                    hora = "09:15",
                    resuelta = false,
                    tipo = TipoIncidencia.IMPRESORA
                ),
                Incidencia(
                    id = 4L,
                    titulo = "Pizarra digital no responde",
                    equipoAula = "Aula 5",
                    descripcion = "El tacto no responde en la zona inferior de la pizarra.",
                    fecha = "24/11/2026",
                    hora = "16:40",
                    resuelta = true,
                    tipo = TipoIncidencia.PANTALLA_DIGITAL
                ),
                Incidencia(
                    id = 5L,
                    titulo = "Windows no inicia",
                    equipoAula = "Aula 3",
                    descripcion = "El equipo se queda en la pantalla de arranque de Windows.",
                    fecha = "23/11/2026",
                    hora = "11:20",
                    resuelta = false,
                    tipo = TipoIncidencia.SOFTWARE
                ),
                Incidencia(
                    id = 6L,
                    titulo = "Ratón sin respuesta",
                    equipoAula = "Aula 8",
                    descripcion = "El ratón inalámbrico no mueve el cursor.",
                    fecha = "22/11/2026",
                    hora = "09:05",
                    resuelta = false,
                    tipo = TipoIncidencia.PERIFERICO
                ),
                Incidencia(
                    id = 7L,
                    titulo = "Monitor sin imagen",
                    equipoAula = "Laboratorio B",
                    descripcion = "El monitor permanece en negro aunque el equipo está encendido.",
                    fecha = "21/11/2026",
                    hora = "13:45",
                    resuelta = true,
                    tipo = TipoIncidencia.MONITOR
                )
            )
        )
    }

    companion object {
        const val EXTRA_INCIDENCIA = "incidencia"
    }
}
