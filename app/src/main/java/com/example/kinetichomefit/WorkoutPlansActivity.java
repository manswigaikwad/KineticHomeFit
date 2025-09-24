package com.example.kinetichomefit;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class WorkoutPlansActivity extends Activity {

    private ListView workoutListView;
    private WorkoutPlanAdapter workoutPlanAdapter;
    private ArrayList<WorkoutPlan> workoutPlans;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workout_plans);

        // Initialize Views
        workoutListView = findViewById(R.id.workoutListView);
        btnBack = findViewById(R.id.btnBack);

        // Sample workout plans
        workoutPlans = new ArrayList<>();
        workoutPlans.add(new WorkoutPlan("Full Body Workout", "A complete workout plan for full body strength.", R.drawable.full_body));
        workoutPlans.add(new WorkoutPlan("Core Strength", "Focuses on strengthening your core muscles.", R.drawable.core_strength));
        workoutPlans.add(new WorkoutPlan("Cardio Blast", "A high-intensity workout for fat burning.", R.drawable.cardio_blast));

        // Setup the adapter to display the workout plans
        workoutPlanAdapter = new WorkoutPlanAdapter(this, workoutPlans);
        workoutListView.setAdapter(workoutPlanAdapter);

        // Back button click listener
        btnBack.setOnClickListener(v -> {
            Intent intent = new Intent(WorkoutPlansActivity.this, DashboardActivity.class);
            startActivity(intent);
            finish();
        });

        // Item click listener to view workout details
        workoutListView.setOnItemClickListener((AdapterView<?> parent, View view, int position, long id) -> {
            WorkoutPlan selectedPlan = workoutPlans.get(position);
            Toast.makeText(WorkoutPlansActivity.this, "Selected: " + selectedPlan.getName(), Toast.LENGTH_SHORT).show();

            if (selectedPlan.getName().equalsIgnoreCase("Cardio Blast")) {
                Intent intent = new Intent(WorkoutPlansActivity.this, WorkoutCalculatorActivity.class);
                startActivity(intent);
            } else {
                Intent intent = new Intent(WorkoutPlansActivity.this, WorkoutSessionActivity.class);
                intent.putExtra("WORKOUT_PLAN_NAME", selectedPlan.getName());
                startActivity(intent);
            }
        });
    }
}
