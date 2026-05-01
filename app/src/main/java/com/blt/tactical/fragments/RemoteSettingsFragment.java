package com.blt.tactical.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import androidx.fragment.app.Fragment;
import com.blt.tactical.R;
import com.blt.tactical.firebase.FirebaseManager;

public class RemoteSettingsFragment extends Fragment {

    private Switch switchStealthMode, switchDeviceAdmin;
    private FirebaseManager firebaseManager;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_remote_settings, container, false);

        switchStealthMode = view.findViewById(R.id.switch_stealth_mode);
        switchDeviceAdmin = view.findViewById(R.id.switch_device_admin);
        firebaseManager = new FirebaseManager();

        switchStealthMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            firebaseManager.toggleStealthMode(isChecked);
        });

        switchDeviceAdmin.setOnCheckedChangeListener((buttonView, isChecked) -> {
            firebaseManager.toggleDeviceAdmin(isChecked);
        });

        return view;
    }
}
