package edu.com.cibertec.fittrack.ui.theme

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import edu.com.cibertec.fittrack.R
import edu.com.cibertec.fittrack.data.remote.HabitDto
import edu.com.cibertec.fittrack.data.remote.RetrofitClient
import kotlinx.coroutines.launch

class HabitFormActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etType: EditText
    private lateinit var etTarget: EditText
    private lateinit var etUnit: EditText
    private lateinit var btnSave: Button

    private var habitId: String? = null // para detectar modo edición

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_habit_form)

        etName = findViewById(R.id.etName)
        etType = findViewById(R.id.etType)



        etTarget = findViewById(R.id.etTarget)
        etUnit = findViewById(R.id.etUnit)
        btnSave = findViewById(R.id.btnSave)

        // Detectar si estamos editando
        habitId = intent.getStringExtra("id")
        if (habitId != null) {
            etName.setText(intent.getStringExtra("name"))
            etType.setText(intent.getStringExtra("type"))
            etTarget.setText(intent.getDoubleExtra("target", 0.0).toString())
            etUnit.setText(intent.getStringExtra("unit"))
            btnSave.text = "Actualizar hábito"
        }

        btnSave.setOnClickListener {
            val name = etName.text.toString().trim()
            val type = etType.text.toString().trim().uppercase()
            val target = etTarget.text.toString().toDoubleOrNull()
            val unit = etUnit.text.toString().trim()

            if (name.isEmpty() || type.isEmpty()) {
                Toast.makeText(this, "Completa los campos requeridos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                try {
                    val dto = HabitDto(
                        id = habitId,
                        name = name,
                        type = type,
                        target = target,
                        unit = unit
                    )

                    if (habitId == null) {
                        RetrofitClient.instance.create(dto)
                        Toast.makeText(this@HabitFormActivity, "✅ Hábito creado", Toast.LENGTH_SHORT).show()
                    } else {
                        RetrofitClient.instance.update(habitId!!, dto)
                        Toast.makeText(this@HabitFormActivity, "✅ Hábito actualizado", Toast.LENGTH_SHORT).show()
                    }

                    finish() // volver a MainActivity
                } catch (e: Exception) {
                    Toast.makeText(this@HabitFormActivity, "❌ Error: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}

