package com.blt.tactical.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.blt.tactical.R;
import com.blt.tactical.firebase.FirebaseManager;
import java.util.List;

public class ChildListAdapter extends ArrayAdapter<FirebaseManager.ChildData> {

    private List<FirebaseManager.ChildData> children;
    private Context context;

    public ChildListAdapter(Context context, List<FirebaseManager.ChildData> children) {
        super(context, 0, children);
        this.context = context;
        this.children = children;
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_child, parent, false);
        }

        FirebaseManager.ChildData child = children.get(position);
        TextView tvChildName = convertView.findViewById(R.id.tv_child_name);
        TextView tvDeviceModel = convertView.findViewById(R.id.tv_device_model);
        TextView tvStatus = convertView.findViewById(R.id.tv_status);

        tvChildName.setText("Child " + (position + 1));
        tvDeviceModel.setText(child.deviceModel != null ? child.deviceModel : "Unknown Device");
        tvStatus.setText(child.online ? "Online" : "Offline");

        return convertView;
    }

    public void updateData(List<FirebaseManager.ChildData> newChildren) {
        this.children = newChildren;
        notifyDataSetChanged();
    }
}
