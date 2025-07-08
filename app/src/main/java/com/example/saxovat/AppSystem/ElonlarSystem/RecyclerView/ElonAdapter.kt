package com.example.saxovat.ui.app_systems.ElonlarFragment.RecyclerView

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.saxovat.R
import com.example.saxovat.activityes.ElonActivity

class ElonAdapter(
    val context: Context,
    val title_name: ArrayList<String>,
    val image_path: ArrayList<String>,
    val image_path2: ArrayList<String>,
    val image_path3: ArrayList<String>,
    val image_path4: ArrayList<String>,
    val elon_data_l: ArrayList<String>,
    val tel_raqam: ArrayList<String>,
    val karta_raqam: ArrayList<String>
) : RecyclerView.Adapter<ElonAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title_view: TextView = itemView.findViewById(R.id.name_)
        val image_view: ImageView = itemView.findViewById(R.id.card_imageView)
        val base_card: CardView = itemView.findViewById(R.id.cardView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.elon_item, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return title_name.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.title_view.text = title_name[position]
        holder.base_card.setOnClickListener {
            val intent_ = Intent(context, ElonActivity::class.java)
            intent_.putExtra("ism_familya", title_name[position])
            intent_.putExtra("elon_rasm", image_path[position])
            intent_.putExtra("elon_rasm2", image_path2[position])
            intent_.putExtra("elon_rasm3", image_path3[position])
            intent_.putExtra("elon_rasm4", image_path4[position])
            intent_.putExtra("elon_data", elon_data_l[position])
            intent_.putExtra("tel_raqam", tel_raqam[position])
            intent_.putExtra("karta_raqam", karta_raqam[position])

            context.startActivity(intent_)
        }

        Glide.with(context)
            .load(image_path[position])
            .placeholder(R.drawable.icon_account_box_24)
            .fallback(R.drawable.icon_account_box_24)
            .error(R.drawable.icon_account_box_24)
            .into(holder.image_view)
    }

    fun addItems(
        names: List<String>,
        img1: List<String>,
        img2: List<String>,
        img3: List<String>,
        img4: List<String>,
        elon_data: List<String>,
        tel: List<String>,
        card: List<String>
    ) {
        val oldSize = title_name.size
        title_name.addAll(names)
        image_path.addAll(img1)
        image_path2.addAll(img2)
        image_path3.addAll(img3)
        image_path4.addAll(img4)
        elon_data_l.addAll(elon_data)
        tel_raqam.addAll(tel)
        karta_raqam.addAll(card)
        notifyItemRangeInserted(oldSize, names.size)
    }
    fun clearItems() {
        title_name.clear()
        image_path.clear()
        image_path2.clear()
        image_path3.clear()
        image_path4.clear()
        elon_data_l.clear()
        tel_raqam.clear()
        karta_raqam.clear()
        notifyDataSetChanged()
    }
}