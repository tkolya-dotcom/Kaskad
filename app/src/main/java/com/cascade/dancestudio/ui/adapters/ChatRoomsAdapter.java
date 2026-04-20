package com.cascade.dancestudio.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.cascade.dancestudio.data.remote.dto.ChatRoom;
import com.cascade.dancestudio.databinding.ItemChatRoomBinding;


public class ChatRoomsAdapter extends ListAdapter<ChatRoom, ChatRoomsAdapter.ChatRoomViewHolder> {

    private final OnItemClickListener onItemClick;

    public interface OnItemClickListener {
        void onItemClick(ChatRoom chatRoom);
    }

    public ChatRoomsAdapter(OnItemClickListener onItemClick) {
        super(new ChatRoomDiffCallback());
        this.onItemClick = onItemClick;
    }

    @NonNull
    @Override
    public ChatRoomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemChatRoomBinding binding = ItemChatRoomBinding.inflate(
            LayoutInflater.from(parent.getContext()),
            parent,
            false
        );
        return new ChatRoomViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ChatRoomViewHolder holder, int position) {
        holder.bind(getItem(position));
    }

    public class ChatRoomViewHolder extends RecyclerView.ViewHolder {

        private final ItemChatRoomBinding binding;

        public ChatRoomViewHolder(ItemChatRoomBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(ChatRoom chatRoom) {
            binding.tvRoomName.setText(chatRoom.getName());
            binding.tvLastMessage.setText(chatRoom.getLastMessage() != null ? chatRoom.getLastMessage() : "");

            Integer unreadCount = chatRoom.getUnreadCount();
            if (unreadCount != null && unreadCount > 0) {
                binding.tvUnreadCount.setVisibility(View.VISIBLE);
                binding.tvUnreadCount.setText(String.valueOf(unreadCount));
            } else {
                binding.tvUnreadCount.setVisibility(View.GONE);
            }

            binding.getRoot().setOnClickListener(v -> onItemClick.onItemClick(chatRoom));
        }
    }

    private static class ChatRoomDiffCallback extends DiffUtil.ItemCallback<ChatRoom> {
        @Override
        public boolean areItemsTheSame(@NonNull ChatRoom oldItem, @NonNull ChatRoom newItem) {
            return oldItem.getId().equals(newItem.getId());
        }

        @Override
        public boolean areContentsTheSame(@NonNull ChatRoom oldItem, @NonNull ChatRoom newItem) {
            return oldItem.equals(newItem);
        }
    }
}

