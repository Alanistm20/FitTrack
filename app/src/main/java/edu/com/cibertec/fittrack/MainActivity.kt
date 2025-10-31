package edu.com.cibertec.fittrack

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import edu.com.cibertec.fittrack.data.remote.RetrofitClient
import edu.com.cibertec.fittrack.ui.theme.HabitAdapter
import edu.com.cibertec.fittrack.data.remote.HabitDto
import edu.com.cibertec.fittrack.ui.theme.HabitFormActivity
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: HabitAdapter
    private lateinit var fabAdd: FloatingActionButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerViewHabits)
        fabAdd = findViewById(R.id.fabAdd)

        // Configurar RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = HabitAdapter(mutableListOf()) // Usa lista mutable
        recyclerView.adapter = adapter

        // Botón flotante abre el formulario para agregar hábito
        fabAdd.setOnClickListener {
            val intent = Intent(this, HabitFormActivity::class.java)
            startActivity(intent)
        }

        //  Cargar hábitos al iniciar
        loadHabits()
    }

    override fun onResume() {
        super.onResume()
        // Recargar lista al volver del formulario
        loadHabits()
    }

    /** Carga la lista de hábitos desde el backend */
    private fun loadHabits() {
        lifecycleScope.launch {
            try {
                val habits: List<HabitDto> = RetrofitClient.instance.list()
                adapter.updateData(habits)
                Log.d("FitTrack", "✅ Hábitos obtenidos: ${habits.size}")
            } catch (e: Exception) {
                Log.e("FitTrack", "❌ Error cargando hábitos", e)
            }
        }
    }
}
