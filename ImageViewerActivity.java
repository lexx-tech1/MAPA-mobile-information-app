package com.example.camnorths;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class ImageViewerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_viewer);

        ImageView imageView = findViewById(R.id.fullImage);
        ImageButton btnClose = findViewById(R.id.btnClose);

        int imageRes = getIntent().getIntExtra("imageRes", -1);
        if (imageRes != -1) {
            imageView.setImageResource(imageRes);
        }

        btnClose.setOnClickListener(v -> finish());
    }
}
