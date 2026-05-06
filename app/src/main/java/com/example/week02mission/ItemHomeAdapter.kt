package com.example.week02mission
import androidx.recyclerview.widget.RecyclerView
import android.view.LayoutInflater
import android.view.ViewGroup
import com.example.week02mission.databinding.ItemHomeBinding


class ItemHomeAdapter(private val itemList: List<Item>) :
    RecyclerView.Adapter<ItemHomeAdapter.ViewHolder>()//test {

    inner class ViewHolder(val binding: ItemHomeBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemHomeBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = itemList[position]

        holder.binding.ivItemImage.setImageResource(item.image)
        holder.binding.tvHomeItemName.text = item.name
        holder.binding.tvHomeItemPrice.text = item.price
    }

    override fun getItemCount(): Int = itemList.size
}