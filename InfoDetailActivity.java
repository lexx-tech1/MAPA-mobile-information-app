package com.example.camnorths;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class InfoDetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info_detail);

        ImageView image = findViewById(R.id.detailImage);
        TextView title = findViewById(R.id.detailTitle);
        TextView desc = findViewById(R.id.detailDescription);

        int imageRes = getIntent().getIntExtra("imageRes", R.drawable.placeholder_image);
        String titleText = getIntent().getStringExtra("title");
        String descText = getIntent().getStringExtra("desc");

        image.setImageResource(imageRes);
        title.setText(titleText);
        desc.setText(descText);
    }
}
