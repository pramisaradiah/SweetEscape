import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.sweetescape.R
import com.example.sweetescape.Dessert

class DessertAdapter(private val listDessert: ArrayList<Dessert>) : RecyclerView.Adapter<DessertAdapter.ListViewHolder>() {

    class ListViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgFoto: ImageView = itemView.findViewById(R.id.img_dessert)
        val tvNama: TextView = itemView.findViewById(R.id.tv_name)
        val tvHarga: TextView = itemView.findViewById(R.id.tv_price)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_dessert, parent, false)
        return ListViewHolder(view)
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val (name, price, image) = listDessert[position]
        holder.imgFoto.setImageResource(image)
        holder.tvNama.text = name
        holder.tvHarga.text = price

        // Fitur Klik
        holder.itemView.setOnClickListener {
            Toast.makeText(holder.itemView.context, "Kamu memilih $name", Toast.LENGTH_SHORT).show()
        }
    }

    override fun getItemCount(): Int = listDessert.size
}