package com.cascade.dancestudio.ui.parents.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.cascade.dancestudio.databinding.ItemNotificationBinding;
import com.cascade.dancestudio.ui.viewmodel.ParentsDashboardViewModel;
import java.util.List;

public class NotificationsAdapter extends RecyclerView.Adapter<NotificationsAdapter.NotificationViewHolder> {
    private List<ParentsDashboardViewModel.Notification> notifications;
    private OnNotificationClickListener listener;

    public interface OnNotificationClickListener {
        void onNotificationClick(ParentsDashboardViewModel.Notification notification);
    }

    public NotificationsAdapter(OnNotificationClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public NotificationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemNotificationBinding binding = ItemNotificationBinding.inflate(
            LayoutInflater.from(parent.getContext()), parent, false);
        return new NotificationViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull NotificationViewHolder holder, int position) {
        ParentsDashboardViewModel.Notification notification = notifications.get(position);
        holder.bind(notification);
    }

    @Override
    public int getItemCount() {
        return notifications != null ? notifications.size() : 0;
    }

    public void updateNotifications(List<ParentsDashboardViewModel.Notification> notifications) {
        this.notifications = notifications;
        notifyDataSetChanged();
    }

    static class NotificationViewHolder extends RecyclerView.ViewHolder {
        private final ItemNotificationBinding binding;

        public NotificationViewHolder(ItemNotificationBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(ParentsDashboardViewModel.Notification notification) {
            binding.tvNotificationTitle.setText(notification.getTitle());
            // tvNotificationMessage removed as it doesn't exist in item_notification.xml
            // Using timestamp instead of getTime() as per layout
            binding.tvNotificationTime.setText(String.valueOf(notification.getTimestamp()));

        }
    }
}


