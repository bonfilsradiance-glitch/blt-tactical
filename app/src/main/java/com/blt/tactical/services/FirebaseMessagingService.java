package com.blt.tactical.services;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

public class FirebaseMessagingService extends FirebaseMessagingService {

    @Override
    public void onMessageReceived(RemoteMessage remoteMessage) {
        super.onMessageReceived(remoteMessage);
        // Handle incoming messages from parent
    }

    @Override
    public void onNewToken(String token) {
        super.onNewToken(token);
        // Update token in Firebase
    }
}
