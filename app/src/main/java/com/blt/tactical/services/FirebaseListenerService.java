package com.blt.tactical.services;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class FirebaseListenerService extends Service {

    private DatabaseReference database;

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        database = FirebaseDatabase.getInstance().getReference();
        setupListeners();
        return START_STICKY;
    }

    private void setupListeners() {
        // Listen for commands from parent
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
