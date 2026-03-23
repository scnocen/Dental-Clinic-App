package com.example.dentalclinicapp;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class AppointmentActivity extends AppCompatActivity {

    TextView serviceText;
    EditText dateInput, timeInput;
    Button confirmBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_appointment);

        serviceText = findViewById(R.id.serviceText);
        dateInput = findViewById(R.id.dateInput);
        timeInput = findViewById(R.id.timeInput);
        confirmBtn = findViewById(R.id.confirmBtn);

        String serviceName = getIntent().getStringExtra("service");

        if (serviceName != null) {
            serviceText.setText("أنت اخترت: " + serviceName);
        }

        // اختيار التاريخ
        dateInput.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new DatePickerDialog(this, (view, y, m, d) ->
                    dateInput.setText(d + "/" + (m + 1) + "/" + y),
                    c.get(Calendar.YEAR),
                    c.get(Calendar.MONTH),
                    c.get(Calendar.DAY_OF_MONTH)
            ).show();
        });

        // اختيار الوقت
        timeInput.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new TimePickerDialog(this, (view, h, min) ->
                    timeInput.setText(h + ":" + min),
                    c.get(Calendar.HOUR_OF_DAY),
                    c.get(Calendar.MINUTE),
                    true
            ).show();
        });

        // تأكيد الحجز
        confirmBtn.setOnClickListener(v -> {

            String date = dateInput.getText().toString();
            String time = timeInput.getText().toString();

            if (date.isEmpty() || time.isEmpty()) {
                Toast.makeText(this, "يرجى اختيار التاريخ والوقت", Toast.LENGTH_SHORT).show();
            } else {

                // 🔥 حفظ البيانات
                getSharedPreferences("appointments", MODE_PRIVATE)
                        .edit()
                        .putString("service", serviceName)
                        .putString("date", date)
                        .putString("time", time)
                        .apply();

                Toast.makeText(this, "تم الحجز بنجاح ✅", Toast.LENGTH_LONG).show();

                // 🔥 الانتقال لصفحة مواعيدي
                startActivity(new Intent(this, MyAppointmentsActivity.class));
                finish();
            }
        });
    }
}