package com.example.kinetichomefit;
import android.app.AlertDialog;

import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class WorkoutCalculatorActivity extends AppCompatActivity {

    private TextView tvStopwatch, tvWorkoutStatus, tvResult;
    private EditText etWeight, etReps, etSets;
    private Button btnStartSession, btnCompleteSession, btnBack, btnCalculate;

    private int seconds = 0;
    private boolean running = false;
    private Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workout_calculator);

        // Stopwatch + Status
        tvStopwatch = findViewById(R.id.tvStopwatch);
        tvWorkoutStatus = findViewById(R.id.tvWorkoutStatus);
        btnStartSession = findViewById(R.id.btnStartSession);
        btnCompleteSession = findViewById(R.id.btnCompleteSession);
        btnBack = findViewById(R.id.btnBack);

        // Calculator Views
        etWeight = findViewById(R.id.etWeight);
        etReps = findViewById(R.id.etReps);
        etSets = findViewById(R.id.etSets);
        btnCalculate = findViewById(R.id.btnCalculate);
        tvResult = findViewById(R.id.tvResult);

        // Start Stopwatch
        runStopwatch();

        // Start Session Button
        btnStartSession.setOnClickListener(v -> {
            running = true;
            tvWorkoutStatus.setText("Status: Session In Progress");
            btnStartSession.setEnabled(false);
            btnCompleteSession.setEnabled(true);
        });

        // Complete Session Button
        btnCompleteSession.setOnClickListener(v -> {
            running = false;
            tvWorkoutStatus.setText("Status: Session Completed");
            btnCompleteSession.setEnabled(false);

            // Show workout summary when session is completed
            showWorkoutSummary();
        });

        // Back Button
        btnBack.setOnClickListener(v -> finish());

        // Calculate Button
        btnCalculate.setOnClickListener(v -> {
            String weightInput = etWeight.getText().toString();
            String repsInput = etReps.getText().toString();
            String setsInput = etSets.getText().toString();

            if (weightInput.isEmpty() || repsInput.isEmpty() || setsInput.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            double weight = Double.parseDouble(weightInput);
            int reps = Integer.parseInt(repsInput);
            int sets = Integer.parseInt(setsInput);

            double totalWeightLifted = weight * reps * sets;
            tvResult.setText("Total Weight Lifted: " + totalWeightLifted + " kg");
        });
    }

    // Stopwatch Functionality
    private void runStopwatch() {
        handler.post(new Runnable() {
            @Override
            public void run() {
                int mins = seconds / 60;
                int secs = seconds % 60;
                String time = String.format("%02d:%02d", mins, secs);
                tvStopwatch.setText(time);

                if (running) {
                    seconds++;
                }

                handler.postDelayed(this, 1000);
            }
        });
    }

    // Method to show workout summary in a dialog
    private void showWorkoutSummary() {
        String workoutSummary = "Workout Summary:\n\n" +
                "Total Weight Lifted: " + calculateTotalWeightLifted() + " kg\n" +
                "Session Time: " + tvStopwatch.getText().toString() + "\n" +
                "Status: Completed";

        // Create an AlertDialog
        new AlertDialog.Builder(this)
                .setTitle("Workout Summary")
                .setMessage(workoutSummary)
                .setPositiveButton("OK", null)
                .show();
    }

    // Method to calculate total weight lifted
    private double calculateTotalWeightLifted() {
        String weightInput = etWeight.getText().toString();
        String repsInput = etReps.getText().toString();
        String setsInput = etSets.getText().toString();

        if (weightInput.isEmpty() || repsInput.isEmpty() || setsInput.isEmpty()) {
            return 0;
        }

        double weight = Double.parseDouble(weightInput);
        int reps = Integer.parseInt(repsInput);
        int sets = Integer.parseInt(setsInput);

        return weight * reps * sets;  // Total weight lifted = weight * reps * sets
    }
}
