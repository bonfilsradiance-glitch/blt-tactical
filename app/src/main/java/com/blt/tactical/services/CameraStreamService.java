package com.blt.tactical.services;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import com.blt.tactical.R;

public class CameraStreamService extends Service {

    private static final int NOTIFICATION_ID = 2;

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        // Create notification
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "camera_channel")
            .setContentTitle("Camera Stream")
            .setContentText("Live camera streaming active...")
            .setSmallIcon(R.drawable.ic_blt_logo)
            .setPriority(NotificationCompat.PRIORITY_HIGH);

        startForeground(NOTIFICATION_ID, builder.build());

        // Start camera streaming
        startCameraStream();

        return START_STICKY;
    }

    private void startCameraStream() {
        // Implementation for camera streaming
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        stopForeground(true);
    }
}
