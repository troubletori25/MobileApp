package com.example.myapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.SwitchCompat;

public class SettingsActivity extends AppCompatActivity {

    EditText etUsername;
    SwitchCompat switchNotifications, switchDarkMode;
    Button btnSaveName;

    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences("settings", MODE_PRIVATE);

        boolean darkMode = prefs.getBoolean("dark_mode", false);
        if (darkMode) {
            AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_NO);
        }

        setContentView(R.layout.activity_settings);

        View main = findViewById(R.id.main);

        ViewCompat.setOnApplyWindowInsetsListener(main, new androidx.core.view.OnApplyWindowInsetsListener() {
            @Override
            public WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {

                int bottomInset = insets.getSystemWindowInsetBottom();

                v.setPadding(
                        v.getPaddingLeft(),
                        v.getPaddingTop(),
                        v.getPaddingRight(),
                        bottomInset
                );

                return insets;
            }
        });

        etUsername = findViewById(R.id.etUsername);
        switchNotifications = findViewById(R.id.switchNotifications);
        switchDarkMode = findViewById(R.id.switchDarkMode);
        btnSaveName = findViewById(R.id.btnSaveName);

        // LOAD SAVED DATA
        etUsername.setText(prefs.getString("username", ""));
        switchNotifications.setChecked(
                prefs.getBoolean("notifications", false));
        switchDarkMode.setChecked(darkMode);

        // SAVE NAME
        btnSaveName.setOnClickListener(v -> {
            prefs.edit()
                    .putString("username",
                            etUsername.getText().toString())
                    .apply();
        });

        // NOTIFICATIONS
        switchNotifications.setOnCheckedChangeListener(
                (buttonView, isChecked) ->
                        prefs.edit()
                                .putBoolean("notifications", isChecked)
                                .apply()
        );

        // DARK MODE
        switchDarkMode.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {
                    prefs.edit()
                            .putBoolean("dark_mode", isChecked)
                            .apply();
                    recreate();
                }
        );

        // bottom menu

        ImageButton homeMenu = findViewById(R.id.homeMenu);
        homeMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent =
                        new Intent(SettingsActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });

        ImageButton addMenu = findViewById(R.id.addMenu);
        addMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent =
                        new Intent(SettingsActivity.this, AddEventActivity.class);
                startActivity(intent);
            }
        });

        ImageButton calendarMenu = findViewById(R.id.calendarMenu);
        calendarMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent =
                        new Intent(SettingsActivity.this, CalendarActivity.class);
                startActivity(intent);
            }
        });
    }
}
