package edu.com.cibertec.fittrack.ui.theme

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import edu.com.cibertec.fittrack.R
import edu.com.cibertec.fittrack.data.remote.HabitDto
import edu.com.cibertec.fittrack.ui.theme.HabitFormActivity

class HabitAdapter(
    private val items: MutableList<HabitDto>
) : RecyclerView.Adapter<HabitAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.tvName)
        val type: TextView = view.findViewById(R.id.tvType)
    }
//construye la tarjeta visual que mostrara un ahbito
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_habit, parent, false)
        return ViewHolder(view)
    }
//llena la tarjeta con los datos
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val habit = items[position]
        holder.name.text = habit.name
        holder.type.text = "${habit.type} - ${habit.target ?: "-"} ${habit.unit ?: ""}"

        //  Clic en el ítem → abrir modo edición
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, HabitFormActivity::class.java).apply {
                putExtra("id", habit.id)
                putExtra("name", habit.name)
                putExtra("type", habit.type)
                putExtra("target", habit.target)
                putExtra("unit", habit.unit)
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = items.size// devuelve la cantidad total de habitos

    fun updateData(newItems: List<HabitDto>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged() //refresca la pantalla con los habitos mas recientes
    }
}
