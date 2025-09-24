package com.example.kinetichomefit;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class WorkoutSessionActivity extends Activity {

    private TextView tvWorkoutName, tvWorkoutDescription, tvWorkoutStatus;
    private Button btnStartSession, btnCompleteSession, btnBack, btnWatchVideo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workout_session);

        // Initialize views
        tvWorkoutName = findViewById(R.id.tvWorkoutName);
        tvWorkoutDescription = findViewById(R.id.tvWorkoutDescription);
        tvWorkoutStatus = findViewById(R.id.tvWorkoutStatus);
        btnStartSession = findViewById(R.id.btnStartSession);
        btnCompleteSession = findViewById(R.id.btnCompleteSession);
        btnBack = findViewById(R.id.btnBack);
        btnWatchVideo = findViewById(R.id.btnWatchVideo);  // New button to watch video

        // Get the selected workout plan from the previous activity
        Intent intent = getIntent();
        String workoutName = intent.getStringExtra("WORKOUT_PLAN_NAME");

        // Set the workout name to the text view
        tvWorkoutName.setText(workoutName);

        // Sample descriptions for each workout (you can customize this)
        if (workoutName != null) {
            switch (workoutName) {
                case "Full Body Workout":
                    tvWorkoutDescription.setText("A complete workout plan for full body strength.");
                    break;
                case "Core Strength":
                    tvWorkoutDescription.setText("Focuses on strengthening your core muscles.");
                    break;
                case "Cardio Blast":
                    tvWorkoutDescription.setText("A high-intensity workout for fat burning.");
                    break;
                default:
                    tvWorkoutDescription.setText("Description not available.");
                    break;
            }
        }

        // Start session button click listener
        btnStartSession.setOnClickListener(v -> {
            tvWorkoutStatus.setText("Session started. Good luck!");
            Toast.makeText(WorkoutSessionActivity.this, "Workout Started", Toast.LENGTH_SHORT).show();
            btnStartSession.setEnabled(false);
            btnCompleteSession.setEnabled(true); // Enable the Complete button after starting
        });

        // Complete session button click listener
        btnCompleteSession.setOnClickListener(v -> {
            tvWorkoutStatus.setText("Session completed! Well done!");
            Toast.makeText(WorkoutSessionActivity.this, "Workout Completed", Toast.LENGTH_SHORT).show();
            btnCompleteSession.setEnabled(false); // Disable after completion
        });

        // Watch video button click listener (opens FullBodyWorkoutActivity)
        btnWatchVideo.setOnClickListener(v -> {
            // Start FullBodyWorkoutActivity to watch video
            Intent videoIntent = new Intent(WorkoutSessionActivity.this, WorkoutSessionActivity.class);
            startActivity(videoIntent);
        });

        // Back button click listener
        btnBack.setOnClickListener(v -> {
            Intent backIntent = new Intent(WorkoutSessionActivity.this, WorkoutPlansActivity.class);
            startActivity(backIntent);
            finish();
        });
    }
}
