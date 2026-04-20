package com.cascade.dancestudio.ui.teachers.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.cascade.dancestudio.databinding.ItemMessageBinding;
import com.cascade.dancestudio.data.remote.dto.ChatMessage;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class MessagesAdapter extends RecyclerView.Adapter<MessagesAdapter.MessageViewHolder> {
    private List<ChatMessage> messages;
    private String currentUserId;

    public MessagesAdapter(List<ChatMessage> messages, String currentUserId) {
        this.messages = messages;
        this.currentUserId = currentUserId;
    }

    @NonNull
    @Override
    public MessageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemMessageBinding binding = ItemMessageBinding.inflate(
            LayoutInflater.from(parent.getContext()), parent, false);
        return new MessageViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull MessageViewHolder holder, int position) {
        ChatMessage message = messages.get(position);
        holder.bind(message, currentUserId);
    }

    @Override
    public int getItemCount() {
        return messages != null ? messages.size() : 0;
    }

    public void updateMessages(List<ChatMessage> messages) {
        this.messages = messages;
        notifyDataSetChanged();
    }

    static class MessageViewHolder extends RecyclerView.ViewHolder {
        private final ItemMessageBinding binding;

        public MessageViewHolder(ItemMessageBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(ChatMessage message, String currentUserId) {
            binding.tvMessage.setText(message.getMessage());
            SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
            binding.tvTime.setText(sdf.format(new Date(message.getTimestamp())));

            
            if (!message.getSenderId().equals(currentUserId)) {
                binding.tvSenderName.setVisibility(View.VISIBLE);
                binding.tvSenderName.setText(message.getSenderName());
                binding.messageLayout.setGravity(android.view.Gravity.START);
            } else {
                binding.tvSenderName.setVisibility(View.GONE);
                binding.messageLayout.setGravity(android.view.Gravity.END);
            }
        }
    }
}


