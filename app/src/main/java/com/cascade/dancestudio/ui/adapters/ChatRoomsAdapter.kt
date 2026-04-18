package com.cascade.dancestudio.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.cascade.dancestudio.data.remote.dto.ChatRoom
import com.cascade.dancestudio.databinding.ItemChatRoomBinding

/**
 * Adapter for displaying chat rooms in a horizontal list
 */
class ChatRoomsAdapter(
    private val onItemClick: (ChatRoom) -> Unit
) : ListAdapter<ChatRoom, ChatRoomsAdapter.ChatRoomViewHolder>(ChatRoomDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatRoomViewHolder {
        val binding = ItemChatRoomBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ChatRoomViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ChatRoomViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ChatRoomViewHolder(
        private val binding: ItemChatRoomBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(chatRoom: ChatRoom) {
            binding.tvRoomName.text = chatRoom.name
            binding.tvLastMessage.text = chatRoom.lastMessage?.text ?: "No messages yet"
            binding.tvUnreadCount.text = if (chatRoom.unreadCount > 0) "${chatRoom.unreadCount}" else ""
            binding.tvUnreadCount.visibility = if (chatRoom.unreadCount > 0) android.view.View.VISIBLE else android.view.View.GONE
            
            binding.root.setOnClickListener {
                onItemClick(chatRoom)
            }
        }
    }

    class ChatRoomDiffCallback : DiffUtil.ItemCallback<ChatRoom>() {
        override fun areItemsTheSame(oldItem: ChatRoom, newItem: ChatRoom): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: ChatRoom, newItem: ChatRoom): Boolean {
            return oldItem == newItem
        }
    }
}