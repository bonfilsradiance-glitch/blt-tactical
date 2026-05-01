package com.blt.tactical.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.blt.tactical.R;
import com.blt.tactical.firebase.CodeGenerator;
import com.blt.tactical.firebase.FirebaseManager;
import com.blt.tactical.adapters.ChildListAdapter;

public class ChildManagerFragment extends Fragment {

    private Button btnGenerateCode;
    private ListView listViewChildren;
    private FirebaseManager firebaseManager;
    private CodeGenerator codeGenerator;
    private ChildListAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_child_manager, container, false);

        btnGenerateCode = view.findViewById(R.id.btn_generate_code);
        listViewChildren = view.findViewById(R.id.list_view_children);
        firebaseManager = new FirebaseManager();
        codeGenerator = new CodeGenerator();

        btnGenerateCode.setOnClickListener(v -> generateNewCode());

        loadChildren();
        return view;
    }

    private void generateNewCode() {
        String code = codeGenerator.generateCode();
        firebaseManager.saveUnassignedCode(code, success -> {
            if (success) {
                Toast.makeText(getContext(), "Code Generated: " + code, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), "Failed to generate code", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadChildren() {
        firebaseManager.loadChildren(children -> {
            if (adapter == null) {
                adapter = new ChildListAdapter(getContext(), children);
                listViewChildren.setAdapter(adapter);
            } else {
                adapter.updateData(children);
            }
        });
    }
}
