package com.example.dentalclinicapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class ServicesActivity extends AppCompatActivity {

    LinearLayout cleaningBtn, fillingBtn, rootBtn, extractBtn, whiteningBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_services);

        cleaningBtn = findViewById(R.id.cleaningBtn);
        fillingBtn = findViewById(R.id.fillingBtn);
        rootBtn = findViewById(R.id.rootBtn);
        extractBtn = findViewById(R.id.extractBtn);
        whiteningBtn = findViewById(R.id.whiteningBtn);

        // كل خدمة ترسل اسمها
        cleaningBtn.setOnClickListener(v -> openAppointment("تنظيف الأسنان"));
        fillingBtn.setOnClickListener(v -> openAppointment("حشوة الأسنان"));
        rootBtn.setOnClickListener(v -> openAppointment("حشوة عصب"));
        extractBtn.setOnClickListener(v -> openAppointment("خلع سن"));
        whiteningBtn.setOnClickListener(v -> openAppointment("تبييض الأسنان"));
    }

    private void openAppointment(String serviceName) {
        Intent intent = new Intent(ServicesActivity.this, AppointmentActivity.class);
        intent.putExtra("service", serviceName);
        startActivity(intent);
    }
}