package com.cascade.dancestudio.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.cascade.dancestudio.R;
import com.cascade.dancestudio.data.remote.dto.ChatMessage;

import com.cascade.dancestudio.databinding.ItemMessageBinding;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;


public class MessagesAdapter extends ListAdapter<ChatMessage, MessagesAdapter.MessageViewHolder> {

    private final String currentUserId;
    private final OnMessageClickListener onMessageClick;
    private OnMessageLongClickListener onMessageLongClick;

    public interface OnMessageClickListener {
        void onMessageClick(ChatMessage message);
    }

    public interface OnMessageLongClickListener {
        void onMessageLongClick(ChatMessage message);
    }

    private final SimpleDateFormat sdf = new SimpleDateFormat("HH:mm", Locale.getDefault());

    public MessagesAdapter(String currentUserId, OnMessageClickListener onMessageClick) {
        super(new MessageDiffCallback());
        this.currentUserId = currentUserId;
        this.onMessageClick = onMessageClick;
    }

    public void setOnMessageLongClickListener(OnMessageLongClickListener listener) {
        this.onMessageLongClick = listener;
    }

    @Override
    public MessageViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        ItemMessageBinding binding = ItemMessageBinding.inflate(
            LayoutInflater.from(parent.getContext()),
            parent,
            false
        );
        return new MessageViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(MessageViewHolder holder, int position) {
        holder.bind(getItem(position));
    }

    public class MessageViewHolder extends RecyclerView.ViewHolder {

        private final ItemMessageBinding binding;

        public MessageViewHolder(ItemMessageBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(ChatMessage message) {
            binding.setChatMessage(message);
            binding.setCurrentUserId(currentUserId);
            binding.executePendingBindings();

            binding.getRoot().setOnClickListener(v -> {
                onMessageClick.onMessageClick(message);
            });

            binding.getRoot().setOnLongClickListener(v -> {
                if (onMessageLongClick != null) {
                    onMessageLongClick.onMessageLongClick(message);
                }
                return true;
            });
        }
    }

    public static class MessageDiffCallback extends DiffUtil.ItemCallback<ChatMessage> {
        @Override
        public boolean areItemsTheSame(ChatMessage oldItem, ChatMessage newItem) {
            return oldItem.getId().equals(newItem.getId());
        }

        @Override
        public boolean areContentsTheSame(ChatMessage oldItem, ChatMessage newItem) {
            return oldItem.equals(newItem);
        }
    }
}

