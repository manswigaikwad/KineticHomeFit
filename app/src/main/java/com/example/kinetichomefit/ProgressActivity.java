package com.example.kinetichomefit;

import android.app.Activity;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;
import java.util.ArrayList;

public class ProgressActivity extends Activity {

    ListView progressListView;
    ProgressAdapter progressAdapter;
    ArrayList<Progress> progressList;
    DBHelper dbHelper;
    String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress);

        progressListView = findViewById(R.id.progressListView);
        dbHelper = new DBHelper(this);
        userEmail = getIntent().getStringExtra("userEmail");

        progressList = new ArrayList<>();

        // Load progress data from database
        loadProgressData();

        // Initialize adapter and set to listView
        progressAdapter = new ProgressAdapter(this, progressList);
        progressListView.setAdapter(progressAdapter);
    }

    private void loadProgressData() {
        Cursor cursor = dbHelper.getUserProgress(userEmail);
        if (cursor != null && cursor.moveToFirst()) {
            do {
                String date = cursor.getString(0);
                String workoutType = cursor.getString(1);
                String duration = cursor.getString(2);
                String caloriesBurned = cursor.getString(3);

                Progress progress = new Progress(date, workoutType, duration, caloriesBurned);
                progressList.add(progress);

            } while (cursor.moveToNext());
        } else {
            Toast.makeText(this, "No progress data found.", Toast.LENGTH_SHORT).show();
        }
    }
}
