package com.example.camnorths;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    private ImageButton btnSettings, btnMap, btnProfile;
    private TextView txtGovernors, txtNotablePeople, txtEvents;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.people);

        // Initialize UI elements
        btnSettings = findViewById(R.id.btnSettings);
        btnMap = findViewById(R.id.btnMap);
        btnProfile = findViewById(R.id.btnProfile);


        txtGovernors = findViewById(R.id.txtGovernors);
        txtNotablePeople = findViewById(R.id.txtNotablePeople);
        txtEvents = findViewById(R.id.txtEvents);

        // 🔹 Click Listeners
        btnSettings.setOnClickListener(v ->
                startActivity(new Intent(this, SettingsActivity.class))
        );

        btnMap.setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity.class)) // goes back to map
        );

        btnProfile.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class))
        );


        txtGovernors.setOnClickListener(v ->
                startActivity(new Intent(this, GovernorsActivity.class))
        );

        txtNotablePeople.setOnClickListener(v ->
                startActivity(new Intent(this, NotablePeopleActivity.class))
        );

        txtEvents.setOnClickListener(v ->
                startActivity(new Intent(this, EventsActivity.class))
        );
    }
}
