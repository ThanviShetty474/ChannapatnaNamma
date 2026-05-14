package com.example.channapatnanamma.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.channapatnanamma.R
import com.example.channapatnanamma.models.ToyModel

class CatalogAdapter(
    private val toyList: List<ToyModel>
) : RecyclerView.Adapter<CatalogAdapter.ToyViewHolder>() {

    class ToyViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val imageToy: ImageView =
            itemView.findViewById(R.id.imageToy)

        val textToyName: TextView =
            itemView.findViewById(R.id.textToyName)

        val textToyPrice: TextView =
            itemView.findViewById(R.id.textToyPrice)

        val textToyArtisan: TextView =
            itemView.findViewById(R.id.textToyArtisan)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ToyViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_toy, parent, false)

        return ToyViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ToyViewHolder,
        position: Int
    ) {

        val toy = toyList[position]

        holder.textToyName.text = toy.toyName
        holder.textToyPrice.text = toy.price
        holder.textToyArtisan.text =
            "Made by: ${toy.artisanName}"

        holder.imageToy.setImageResource(toy.imageResId)
    }

    override fun getItemCount(): Int {
        return toyList.size
    }
}
