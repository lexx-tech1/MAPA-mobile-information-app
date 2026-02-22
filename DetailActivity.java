package com.example.camnorths;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        ImageView image = findViewById(R.id.detailImage);
        TextView title = findViewById(R.id.detailTitle);
        TextView desc = findViewById(R.id.detailDescription);

        // Receive data from intent
        String name = getIntent().getStringExtra("title");
        String description = getIntent().getStringExtra("description");
        int imageRes = getIntent().getIntExtra("imageRes", 0);

        title.setText(name);
        desc.setText(description);

        if (imageRes != 0) {
            image.setImageResource(imageRes);
        } else {
            image.setImageResource(R.drawable.placeholder_image);
        }
    }
}
