package com.cascade.dancestudio.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.cascade.dancestudio.data.remote.dto.Class
import com.cascade.dancestudio.databinding.ItemClassBinding

/**
 * Adapter for displaying classes in the calendar view
 */
class ClassesAdapter(
    private val onItemClick: (Class) -> Unit
) : ListAdapter<Class, ClassesAdapter.ClassViewHolder>(ClassDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ClassViewHolder {
        val binding = ItemClassBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ClassViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ClassViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ClassViewHolder(
        private val binding: ItemClassBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(classItem: Class) {
            binding.className.text = classItem.name
            binding.classTime.text = "${classItem.startTime} - ${classItem.endTime}"
            binding.classLocation.text = classItem.location
            
            binding.root.setOnClickListener {
                onItemClick(classItem)
            }
        }
    }

    class ClassDiffCallback : DiffUtil.ItemCallback<Class>() {
        override fun areItemsTheSame(oldItem: Class, newItem: Class): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Class, newItem: Class): Boolean {
            return oldItem == newItem
        }
    }
}