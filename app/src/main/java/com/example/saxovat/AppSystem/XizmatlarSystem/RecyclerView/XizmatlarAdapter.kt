package com.example.saxovat.AppSystem.XizmatlarSystem.RecyclerView

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.saxovat.R

class XizmatlarAdapter(
    val context: Context,
    val activity: FragmentActivity,
    val xizmat_nomi: ArrayList<String>,
    val path_urll: ArrayList<String>,
    val icon: ArrayList<String>,
): RecyclerView.Adapter<XizmatlarAdapter.ViewHolder>() {

    class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val xizmat_name: TextView = itemView.findViewById(R.id.xizmat_name)
        val xizmat_icon: ImageView = itemView.findViewById(R.id.xizmat_icon)
        val xizmat_view: CardView = itemView.findViewById(R.id.xizmat_view)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.xizmat_item,parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return xizmat_nomi.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.xizmat_name.text = xizmat_nomi[position]
        Glide.with(context).load(icon[position]).into(holder.xizmat_icon)
        holder.xizmat_view.setOnClickListener{
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse(path_urll[position])
            activity.startActivity(intent)

        }
    }
    fun addItem(
        xizmat_nom: List<String>,
        xizmat_ic: List<String>,
        xizmat_pth: List<String>
    ){
        val oldSize = xizmat_nomi.size
        xizmat_nomi.addAll(xizmat_nom)
        icon.addAll(xizmat_ic)
        path_urll.addAll(xizmat_pth)
        notifyItemRangeInserted(oldSize, xizmat_nom.size)
    }
    fun clearItem(){
        xizmat_nomi.clear()
        icon.clear()
        path_urll.clear()
        notifyDataSetChanged()
    }
}