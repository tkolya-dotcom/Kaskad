package com.cascade.dancestudio.ui.chat;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cascade.dancestudio.R;
import com.cascade.dancestudio.ui.adapters.MessagesAdapter;
import com.cascade.dancestudio.ui.viewmodel.ChatViewModel;
import com.cascade.dancestudio.data.remote.dto.ChatMessage;
import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class ChatFragment extends Fragment implements MessagesAdapter.OnMessageClickListener {

    private ChatViewModel chatViewModel;
    private MessagesAdapter messagesAdapter;
    private RecyclerView messagesRecyclerView;
    private EditText messageInput;
    private Button sendButton;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_chat, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        chatViewModel = new ViewModelProvider(this).get(ChatViewModel.class);

        messagesRecyclerView = view.findViewById(R.id.recyclerViewMessages);
        messageInput = view.findViewById(R.id.etMessage);
        sendButton = view.findViewById(R.id.btnSendMessage);

        setupRecyclerView();
        setupSendButton();
        observeMessages();
        observeMessageSent();
    }

    private void setupRecyclerView() {
        String currentUserId = chatViewModel.getCurrentUserId().getValue();
        messagesAdapter = new MessagesAdapter(currentUserId != null ? currentUserId : "user", this);
        messagesRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        messagesRecyclerView.setAdapter(messagesAdapter);
    }

    private void setupSendButton() {
        sendButton.setOnClickListener(v -> {
            String message = messageInput.getText().toString().trim();
            if (!message.isEmpty()) {
                chatViewModel.sendMessage(message);
                messageInput.setText("");
            }
        });
    }

    private void observeMessages() {
        chatViewModel.getMessages().observe(getViewLifecycleOwner(), messages -> {
            messagesAdapter.submitList(messages);
            if (!messages.isEmpty()) {
                messagesRecyclerView.scrollToPosition(messages.size() - 1);
            }
        });
    }

    private void observeMessageSent() {
        chatViewModel.getMessageSent().observe(getViewLifecycleOwner(), sent -> {
            if (sent != null && sent) {
                // Message sent successfully, could show a toast or log
                android.widget.Toast.makeText(requireContext(), "Message sent", android.widget.Toast.LENGTH_SHORT).show();
            } else if (sent != null && !sent) {
                // Message failed to send
                android.widget.Toast.makeText(requireContext(), "Failed to send message", android.widget.Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onMessageClick(ChatMessage message) {
        // Handle message click
    }
}
