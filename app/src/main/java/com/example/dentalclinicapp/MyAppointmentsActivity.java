package com.example.dentalclinicapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MyAppointmentsActivity extends AppCompatActivity {

    TextView serviceText, dateText, timeText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_appointments);

        serviceText = findViewById(R.id.serviceText);
        dateText = findViewById(R.id.dateText);
        timeText = findViewById(R.id.timeText);

        // قراءة البيانات
        String service = getSharedPreferences("appointments", MODE_PRIVATE)
                .getString("service", "لا يوجد");

        String date = getSharedPreferences("appointments", MODE_PRIVATE)
                .getString("date", "");

        String time = getSharedPreferences("appointments", MODE_PRIVATE)
                .getString("time", "");

        serviceText.setText("🦷 " + service);
        dateText.setText("📅 " + date);
        timeText.setText("⏰ " + time);
    }
}