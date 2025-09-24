package com.example.kinetichomefit;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class TipsActivity extends AppCompatActivity {

    ListView tipsListView;
    Button btnBack, btnNext;

    String[] tips = {
            "🏋️‍♂️ Warm up before every workout.",
            "💧 Stay hydrated throughout the day.",
            "🍎 Eat a balanced diet rich in protein and fiber.",
            "🛏️ Get at least 7-8 hours of sleep daily.",
            "💪 Consistency is key to building muscle.",
            "🧘‍♀️ Don’t forget to stretch post-workout.",
            "📅 Track your progress regularly.",
            "🚶‍♂️ Add short walks into your routine.",
            "📵 Avoid using phones while working out.",
            "🎧 Use motivating music during exercise."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tips);

        // Find Views
        tipsListView = findViewById(R.id.tipsListView);
        btnBack = findViewById(R.id.btnBack);
        btnNext = findViewById(R.id.btnNext);

        // Set up the tips list
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                tips
        );
        tipsListView.setAdapter(adapter);

        // Handle Back button
        btnBack.setOnClickListener(v -> finish());

        // Handle Next button (open a new activity, replace with your actual target activity)
        btnNext.setOnClickListener(v -> {
            Intent intent = new Intent(TipsActivity.this, NextTipsActivity.class); // Create this class
            startActivity(intent);
        });
    }
}
