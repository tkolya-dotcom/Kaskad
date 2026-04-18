package com.cascade.dancestudio.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.cascade.dancestudio.data.remote.dto.Message
import com.cascade.dancestudio.databinding.ItemMessageBinding
import java.text.SimpleDateFormat
import java.util.*

/**
 * Adapter for displaying messages in a chat room
 */
class MessagesAdapter(
    private val currentUserId: String,
    private val onMessageClick: (Message) -> Unit
) : ListAdapter<Message, MessagesAdapter.MessageViewHolder>(MessageDiffCallback()) {

    private val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val binding = ItemMessageBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MessageViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class MessageViewHolder(
        private val binding: ItemMessageBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(message: Message) {
            binding.tvMessage.text = message.text
            binding.tvTime.text = sdf.format(message.timestamp)
            
            // Determine if message is from current user
            val isCurrentUser = message.senderId == currentUserId
            binding.tvSenderName.visibility = if (isCurrentUser) android.view.View.GONE else android.view.View.VISIBLE
            binding.tvSenderName.text = message.senderName
            
            // Set alignment and background based on sender
            if (isCurrentUser) {
                binding.messageContainer.setBackgroundResource(R.drawable.message_bubble_sent)
                binding.messageLayout.gravity = android.view.Gravity.END
            } else {
                binding.messageContainer.setBackgroundResource(R.drawable.message_bubble_received)
                binding.messageLayout.gravity = android.view.Gravity.START
            }
            
            binding.root.setOnClickListener {
                onMessageClick(message)
            }
        }
    }

    class MessageDiffCallback : DiffUtil.ItemCallback<Message>() {
        override fun areItemsTheSame(oldItem: Message, newItem: Message): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Message, newItem: Message): Boolean {
            return oldItem == newItem
        }
    }
}