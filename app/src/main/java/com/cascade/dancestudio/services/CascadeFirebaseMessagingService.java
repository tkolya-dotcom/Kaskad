package com.cascade.dancestudio.services;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;

import com.cascade.dancestudio.R;
import com.cascade.dancestudio.ui.MainActivity;
import com.google.firebase.messaging.RemoteMessage;

import javax.inject.Inject;


public class CascadeFirebaseMessagingService extends com.google.firebase.messaging.FirebaseMessagingService {

    @Inject
    com.cascade.dancestudio.data.local.PreferencesManager notificationManager;

    private static final String CHANNEL_ID = "cascade_notifications";
    private static final int NOTIFICATION_ID = 1001;

    @Override
    public void onMessageReceived(RemoteMessage remoteMessage) {
        super.onMessageReceived(remoteMessage);


        if (remoteMessage.getNotification() != null) {
            sendNotification(
                remoteMessage.getNotification().getTitle() != null ? remoteMessage.getNotification().getTitle() : "Cascade",
                remoteMessage.getNotification().getBody() != null ? remoteMessage.getNotification().getBody() : "You have a new notification",
                remoteMessage.getData()
            );
        }
    }

    @Override
    public void onNewToken(String token) {
        super.onNewToken(token);

    }

    private void sendNotification(String title, String body, java.util.Map<String, String> data) {
        
        createNotificationChannel();

        
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        for (java.util.Map.Entry<String, String> entry : data.entrySet()) {
            intent.putExtra(entry.getKey(), entry.getValue());
        }

        PendingIntent pendingIntent = PendingIntent.getActivity(
            this, 0, intent,
            PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        
        NotificationCompat.Builder notificationBuilder = new NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(title)
            .setContentText(body)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .setStyle(new NotificationCompat.BigTextStyle().bigText(body));


        String type = data.get("type");
        if (type != null) {
            if (type.equals("attendance")) {
                notificationBuilder.addAction(
                    R.drawable.ic_check,
                    "View Attendance",
                    createPendingIntent("attendance")
                );
            } else if (type.equals("chat")) {
                notificationBuilder.addAction(
                    R.drawable.ic_chat,
                    "Open Chat",
                    createPendingIntent("chat")
                );
            } else if (type.equals("payment")) {
                notificationBuilder.addAction(
                    R.drawable.ic_payment,
                    "View Payment",
                    createPendingIntent("payment")
                );
            }
        }


        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                return;
            }
        }

        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(this);
        notificationManager.notify(NOTIFICATION_ID, notificationBuilder.build());
    }

    private PendingIntent createPendingIntent(String action) {
        Intent intent = new Intent(this, MainActivity.class);
        intent.putExtra("action", action);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

        return PendingIntent.getActivity(
            this, action.hashCode(), intent,
            PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = "Cascade Notifications";
            String description = "Notifications from Cascade Dance Studio";
            int importance = NotificationManager.IMPORTANCE_HIGH;
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, name, importance);
            channel.setDescription(description);
            channel.enableLights(true);
            channel.enableVibration(true);
            channel.setShowBadge(true);

            NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
            notificationManager.createNotificationChannel(channel);
        }
    }
}

