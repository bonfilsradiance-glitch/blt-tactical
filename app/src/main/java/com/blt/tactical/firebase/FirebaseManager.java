package com.blt.tactical.firebase;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;
import java.util.List;

public class FirebaseManager {

    private DatabaseReference database;

    public FirebaseManager() {
        this.database = FirebaseDatabase.getInstance().getReference();
    }

    public void saveUnassignedCode(String code, CodeSaveCallback callback) {
        database.child("unassigned_codes").child(code).setValue(
            new CodeData(System.currentTimeMillis(), "pending"),
            (error, ref) -> callback.onComplete(error == null)
        );
    }

    public void verifyPairingCode(String code, CodeVerificationCallback callback) {
        database.child("unassigned_codes").child(code).addListenerForSingleValueEvent(
            new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot snapshot) {
                    if (snapshot.exists()) {
                        // Code verified, get parent ID
                        callback.onSuccess("parent_id_123");
                    } else {
                        callback.onFailure("Code not found");
                    }
                }

                @Override
                public void onCancelled(DatabaseError error) {
                    callback.onFailure(error.getMessage());
                }
            }
        );
    }

    public void loadChildren(ChildrenLoadCallback callback) {
        database.child("children").addValueEventListener(
            new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot snapshot) {
                    List<ChildData> children = new ArrayList<>();
                    for (DataSnapshot childSnapshot : snapshot.getChildren()) {
                        ChildData child = childSnapshot.getValue(ChildData.class);
                        if (child != null) {
                            children.add(child);
                        }
                    }
                    callback.onChildrenLoaded(children);
                }

                @Override
                public void onCancelled(DatabaseError error) {
                    callback.onChildrenLoaded(new ArrayList<>());
                }
            }
        );
    }

    public void toggleStealthMode(boolean enabled) {
        String parentId = getCurrentParentId();
        database.child("parents").child(parentId).child("settings").child("stealth_enabled")
            .setValue(enabled);
    }

    public void toggleDeviceAdmin(boolean enabled) {
        String parentId = getCurrentParentId();
        database.child("parents").child(parentId).child("settings").child("admin_locked")
            .setValue(enabled);
    }

    private String getCurrentParentId() {
        // Implementation to get current parent ID
        return "parent_id_123";
    }

    // Callbacks
    public interface CodeSaveCallback {
        void onComplete(boolean success);
    }

    public interface CodeVerificationCallback {
        void onSuccess(String parentId);
        void onFailure(String error);
    }

    public interface ChildrenLoadCallback {
        void onChildrenLoaded(List<ChildData> children);
    }

    // Data classes
    public static class CodeData {
        public long created;
        public String status;

        public CodeData() {}
        public CodeData(long created, String status) {
            this.created = created;
            this.status = status;
        }
    }

    public static class ChildData {
        public String childId;
        public String parentId;
        public String deviceModel;
        public boolean online;

        public ChildData() {}
    }
}
