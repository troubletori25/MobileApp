package com.example.myapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.CalendarView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class CalendarActivity extends AppCompatActivity {

    private CalendarView calendarView;
    private ListView listEvents;
    private TextView tvIndicator;

    private ArrayList<String> eventsList;
    private ArrayAdapter<String> adapter;

    private String selectedDate = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calendar);

        // SAFE AREA (Samsung / gestures)
        View main = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(main,
                new androidx.core.view.OnApplyWindowInsetsListener() {
                    @Override
                    public WindowInsetsCompat onApplyWindowInsets(View v,
                                                                  WindowInsetsCompat insets) {

                        v.setPadding(
                                v.getPaddingLeft(),
                                v.getPaddingTop(),
                                v.getPaddingRight(),
                                insets.getSystemWindowInsetBottom()
                        );
                        return insets;
                    }
                });

        // Views
        calendarView = findViewById(R.id.calendarView);
        listEvents = findViewById(R.id.listEvents);
        tvIndicator = findViewById(R.id.tvIndicator);

        // List
        eventsList = new ArrayList<>();
        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                eventsList
        );
        listEvents.setAdapter(adapter);

        // Calendar listener
        calendarView.setOnDateChangeListener(
                new CalendarView.OnDateChangeListener() {
                    @Override
                    public void onSelectedDayChange(CalendarView view,
                                                    int year, int month, int dayOfMonth) {
                        selectedDate =
                                dayOfMonth + "." + (month + 1) + "." + year;
                        loadEvents();
                    }
                });

        // Bottom menu
        findViewById(R.id.homeMenu).setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity.class)));

        findViewById(R.id.addMenu).setOnClickListener(v ->
                startActivity(new Intent(this, AddEventActivity.class)));

        findViewById(R.id.setMenu).setOnClickListener(v ->
                startActivity(new Intent(this, SettingsActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (!selectedDate.isEmpty()) {
            loadEvents();
        }
    }

    private void loadEvents() {
        SharedPreferences prefs =
                getSharedPreferences("events", MODE_PRIVATE);

        String data = prefs.getString(selectedDate, "");
        eventsList.clear();

        if (!data.isEmpty()) {
            String[] events = data.split(";;");
            for (String e : events) {
                if (!e.isEmpty()) eventsList.add(e);
            }
            tvIndicator.setText("• This date has activities");
        } else {
            tvIndicator.setText("No activities for this date");
        }

        adapter.notifyDataSetChanged();
    }
}
