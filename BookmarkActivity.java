package com.example.camnorths;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class BookmarkActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private ListView listBookmarks;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bookmark);

        btnBack = findViewById(R.id.btnBack);
        listBookmarks = findViewById(R.id.listBookmarks);

        // Temporary sample data
        ArrayList<String> bookmarks = new ArrayList<>();
        bookmarks.add("Governor: Roy Padilla Sr.");
        bookmarks.add("Notable Person: Wenceslao Vinzons");
        bookmarks.add("Event: Founding of Camarines Norte, 1919");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                bookmarks
        );

        listBookmarks.setAdapter(adapter);

        // 🔹 Back button
        btnBack.setOnClickListener(v -> finish());

        // 🔹 Item click
        listBookmarks.setOnItemClickListener((parent, view, position, id) -> {
            String item = bookmarks.get(position);
            Toast.makeText(this, "Opening " + item, Toast.LENGTH_SHORT).show();
            // TODO: open detailed info in the future
        });
    }
}
