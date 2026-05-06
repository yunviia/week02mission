package com.example.week02mission
import androidx.recyclerview.widget.RecyclerView
import android.view.LayoutInflater
import android.view.ViewGroup
import com.example.week02mission.databinding.ItemHomeBinding


class ItemHomeAdapter(
    private val onClick: (Item) -> Unit
) : RecyclerView.Adapter<ItemHomeAdapter.ViewHolder>(){

    private var itemList: List<Item> = listOf()
    fun submitList(newList: List<Item>) {
        itemList = newList
        notifyDataSetChanged()
    }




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

        holder.itemView.setOnClickListener {
            onClick(item)
        }

    }

    override fun getItemCount(): Int = itemList.size
}