package com.example.dentalclinicapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    Button servicesBtn;
    Button bookBtn;
    Button profileBtn;
    Button contactBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        servicesBtn = findViewById(R.id.servicesBtn);
        bookBtn = findViewById(R.id.bookBtn);
        profileBtn = findViewById(R.id.profileBtn);
        contactBtn = findViewById(R.id.contactBtn);

        servicesBtn.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, ServicesActivity.class);
            startActivity(intent);
        });

        bookBtn.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, AppointmentActivity.class);
            startActivity(intent);
        });

        profileBtn.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, ProfileActivity.class);
            startActivity(intent);
        });

        contactBtn.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, ContactActivity.class);
            startActivity(intent);
        });
    }
}