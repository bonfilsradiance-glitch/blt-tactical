package com.blt.tactical.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import androidx.fragment.app.Fragment;
import com.blt.tactical.R;
import com.blt.tactical.firebase.FirebaseManager;
import com.blt.tactical.adapters.GridChildAdapter;

public class LiveMonitorFragment extends Fragment {

    private GridView gridViewChildren;
    private FirebaseManager firebaseManager;
    private GridChildAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_live_monitor, container, false);

        gridViewChildren = view.findViewById(R.id.grid_view_children);
        firebaseManager = new FirebaseManager();

        loadChildrenGrid();
        return view;
    }

    private void loadChildrenGrid() {
        firebaseManager.loadChildren(children -> {
            if (adapter == null) {
                adapter = new GridChildAdapter(getContext(), children);
                gridViewChildren.setAdapter(adapter);
            } else {
                adapter.updateData(children);
            }
        });

        gridViewChildren.setOnItemClickListener((parent, view, position, id) -> {
            // Launch live monitor stream
        });
    }
}
