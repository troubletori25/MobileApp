package com.example.myapp;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class AddEventActivity extends AppCompatActivity {

    private EditText etActivity;
    private TextView tvDate;
    private String selectedDate = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_event);

        etActivity = findViewById(R.id.etActivity);
        tvDate = findViewById(R.id.tvDate);
        Button btnPickDate = findViewById(R.id.btnPickDate);
        Button btnSave = findViewById(R.id.btnSave);
        Button btnDelete = findViewById(R.id.btnDelete);

        btnPickDate.setOnClickListener(v -> openDatePicker());
        btnSave.setOnClickListener(v -> saveActivity());
        btnDelete.setOnClickListener(v -> deleteActivity());

        ImageButton calendarMenu = findViewById(R.id.calendarMenu);
        calendarMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AddEventActivity.this, CalendarActivity.class);
                startActivity(intent);
            }
        });

        ImageButton homeMenu = findViewById(R.id.homeMenu);
        homeMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AddEventActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });

        ImageButton setMenu = findViewById(R.id.setMenu);
        setMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AddEventActivity.this, SettingsActivity.class);
                startActivity(intent);
            }
        });
    }

    private void openDatePicker() {
        Calendar c = Calendar.getInstance();
        new DatePickerDialog(this,
                (view, year, month, day) -> {
                    selectedDate = day + "." + (month + 1) + "." + year;
                    tvDate.setText("Date: " + selectedDate);
                },
                c.get(Calendar.YEAR),
                c.get(Calendar.MONTH),
                c.get(Calendar.DAY_OF_MONTH)
        ).show();
    }

    private void saveActivity() {
        String activity = etActivity.getText().toString().trim();
        if (activity.isEmpty() || selectedDate.isEmpty()) {
            Toast.makeText(this, "Please enter activity and date", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences prefs = getSharedPreferences("events", MODE_PRIVATE);
        String existing = prefs.getString(selectedDate, "");
        prefs.edit().putString(selectedDate, existing + activity + ";;").apply();

        Toast.makeText(this, "Activity was successfully added", Toast.LENGTH_SHORT).show();
        finish();
    }

    private void deleteActivity() {
        if (selectedDate.isEmpty()) {
            Toast.makeText(this, "Select date first", Toast.LENGTH_SHORT).show();
            return;
        }
        SharedPreferences prefs = getSharedPreferences("events", MODE_PRIVATE);
        prefs.edit().remove(selectedDate).apply();

        etActivity.setText("");
        tvDate.setText("Select date");
        Toast.makeText(this, "Activity deleted", Toast.LENGTH_SHORT).show();
    }
}