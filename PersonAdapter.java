package com.example.camnorths;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class PersonAdapter extends BaseAdapter {

    private Context context;
    private List<PersonItem> items;

    public PersonAdapter(Context context, List<PersonItem> items) {
        this.context = context;
        this.items = items;
    }

    @Override
    public int getCount() {
        return items.size();
    }

    @Override
    public Object getItem(int position) {
        return items.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_list, parent, false);
        }

        PersonItem current = items.get(position);

        ImageView image = convertView.findViewById(R.id.itemImage);
        TextView name = convertView.findViewById(R.id.itemName);

        image.setImageResource(current.getImageRes());
        name.setText(current.getName());

        return convertView;
    }
}
