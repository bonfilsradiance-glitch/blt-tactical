package com.blt.tactical.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.blt.tactical.R;
import com.blt.tactical.firebase.FirebaseManager;
import java.util.List;

public class GridChildAdapter extends BaseAdapter {

    private List<FirebaseManager.ChildData> children;
    private Context context;

    public GridChildAdapter(Context context, List<FirebaseManager.ChildData> children) {
        this.context = context;
        this.children = children;
    }

    @Override
    public int getCount() {
        return children.size();
    }

    @Override
    public Object getItem(int position) {
        return children.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_child_grid, parent, false);
        }

        FirebaseManager.ChildData child = children.get(position);
        ImageView ivCamera = convertView.findViewById(R.id.iv_camera);
        TextView tvChildName = convertView.findViewById(R.id.tv_child_name);

        tvChildName.setText("Child " + (position + 1));

        return convertView;
    }

    public void updateData(List<FirebaseManager.ChildData> newChildren) {
        this.children = newChildren;
        notifyDataSetChanged();
    }
}
