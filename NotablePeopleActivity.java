package com.example.camnorths;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class NotablePeopleActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notable_people);

        ListView listView = findViewById(R.id.listPeople); // Make sure your ListView ID is listPeople

        // 🟤 Add notable people (most important/recent first)
        List<PersonItem> notablePeople = new ArrayList<>();
        notablePeople.add(new PersonItem("Wenceslao Q. Vinzons", R.drawable.wv));
        notablePeople.add(new PersonItem("Jose Maria Panganiban", R.drawable.mp));
        notablePeople.add(new PersonItem("Vicente Lukban", R.drawable.vl));
        notablePeople.add(new PersonItem("Ildefonso Moreno", R.drawable.mo));
        notablePeople.add(new PersonItem("The Daet Massacre of 1981", R.drawable.my));
        notablePeople.add(new PersonItem("Liwayway Vinzons-Chato", R.drawable.li));
        notablePeople.add(new PersonItem("Fernando Amorsolo", R.drawable.fa));
        notablePeople.add(new PersonItem("Pablo Amorsolo", R.drawable.pa));
        notablePeople.add(new PersonItem("Francisco Boayes", R.drawable.fb));
        notablePeople.add(new PersonItem("Antonio Sanz", R.drawable.as));
        notablePeople.add(new PersonItem("Simeon Deauna", R.drawable.sd));
        notablePeople.add(new PersonItem("Manuel Conde", R.drawable.mc));
        notablePeople.add(new PersonItem("Justo Lukban", R.drawable.jl));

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
