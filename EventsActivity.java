package com.example.camnorths;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class EventsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_events);

        ListView listView = findViewById(R.id.listEvent); // Make sure your ListView ID is listPeople

        // 🟤 Add notable people (most important/recent first)
        List<PersonItem> notablePeople = new ArrayList<>();
        notablePeople.add(new PersonItem("Capalonga", R.drawable.c));
        notablePeople.add(new PersonItem("Daet", R.drawable.d));
        notablePeople.add(new PersonItem("Jose Panganiban", R.drawable.jp));
        notablePeople.add(new PersonItem("Labo", R.drawable.l));
        notablePeople.add(new PersonItem("Mercedes", R.drawable.m));
        notablePeople.add(new PersonItem("San Lorenzo Ruiz", R.drawable.sr));
        notablePeople.add(new PersonItem("San Vicente", R.drawable.sv));
        notablePeople.add(new PersonItem("Sta Elena", R.drawable.ele));
        notablePeople.add(new PersonItem("Vinzons", R.drawable.v));
        notablePeople.add(new PersonItem("Basud", R.drawable.b));
        notablePeople.add(new PersonItem("Paracale", R.drawable.pa));
        notablePeople.add(new PersonItem("Talisay", R.drawable.t));


        // 🟤 Set adapter
        PersonAdapter adapter = new PersonAdapter(this, notablePeople);
        listView.setAdapter(adapter);

        // 🟤 Handle click
        listView.setOnItemClickListener((parent, view, position, id) -> {
            PersonItem selected = notablePeople.get(position);

            Intent intent = new Intent(this, DetailActivity.class);
            intent.putExtra("title", selected.getName());
            intent.putExtra("description", "Information about " + selected.getName());
            intent.putExtra("imageRes", selected.getImageRes());
            startActivity(intent);
        });
    }
}
