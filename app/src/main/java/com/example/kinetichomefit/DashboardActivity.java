package com.example.kinetichomefit;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    private Button btnLogout, btnAbout;
    private ImageView ivWorkoutPlans, ivWorkoutSessions, ivProgressTracker, ivDailyTips, ivProfile;
    private TextView tvUsername;
    private LinearLayout userInfoLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Initialize views
        btnLogout = findViewById(R.id.btnLogout);
        btnAbout = findViewById(R.id.btnAbout);
        ivWorkoutPlans = findViewById(R.id.ivWorkoutPlans);
        ivWorkoutSessions = findViewById(R.id.ivWorkoutSessions);
        ivProgressTracker = findViewById(R.id.ivProgressTracker);
        ivDailyTips = findViewById(R.id.ivDailyTips);
        ivProfile = findViewById(R.id.ivProfile);
        tvUsername = findViewById(R.id.tvUsername);
        userInfoLayout = findViewById(R.id.userInfoLayout);

        // Retrieve the logged-in username from the Intent extras
        String username = getIntent().getStringExtra("username");

        if (username != null && !username.isEmpty()) {
            tvUsername.setText("Welcome, " + username);
        } else {
            tvUsername.setText("Welcome, User");
        }

        // Handle Logout Button click
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle logout functionality, for now just show a toast or log the user out
                logout();
            }
        });

        // Handle About Button click
        btnAbout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Open About page or show a dialog
                openAboutPage();
            }
        });

        // Handle Profile image click (example: go to profile activity)
        ivProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openProfile();
            }
        });

        // Example image click handlers (you can add additional ones if needed)
        ivWorkoutPlans.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Example: Open Workout Plans Activity or Fragment
                openWorkoutPlans();
            }
        });

        ivWorkoutSessions.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Example: Open Workout Sessions Activity or Fragment
                openWorkoutSessions();
            }
        });

        ivProgressTracker.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Example: Open Progress Tracker Activity or Fragment
                openProgressTracker();
            }
        });

        ivDailyTips.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Example: Open Daily Tips Activity or Fragment
                openDailyTips();
            }
        });
    }

    // Method to handle logout functionality
    private void logout() {
        // Show a toast as feedback
        Toast.makeText(DashboardActivity.this, "Logging out...", Toast.LENGTH_SHORT).show();

        // Redirect to login activity
        Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
        startActivity(intent);
        finish(); // Close the current activity
    }

    // Method to open About page (AboutActivity)
    private void openAboutPage() {
        // Open About Activity
        Intent intent = new Intent(DashboardActivity.this, AboutActivity.class);
        startActivity(intent);
    }

    // Method to open Profile page (ProfileActivity)
    private void openProfile() {
        // Open Profile Activity
        Intent intent = new Intent(DashboardActivity.this, ProfileActivity.class);
        startActivity(intent);
    }

    // Method to open Workout Plans Activity
    private void openWorkoutPlans() {
        // Open Workout Plans Activity (replace with actual class)
        Intent intent = new Intent(DashboardActivity.this, WorkoutPlansActivity.class);
        startActivity(intent);
    }

    // Method to open Workout Sessions Activity
    private void openWorkoutSessions() {
        // Open Workout Sessions Activity (replace with actual class)
        Intent intent = new Intent(DashboardActivity.this, WorkoutSessionActivity.class);
        startActivity(intent);
    }

    // Method to open Progress Tracker Activity
    private void openProgressTracker() {
        // Open Progress Tracker Activity (replace with actual class)
        Intent intent = new Intent(DashboardActivity.this, ProgressActivity.class);
        startActivity(intent);
    }

    // Method to open Daily Tips Activity
    private void openDailyTips() {
        // Open Daily Tips Activity (replace with actual class)
        Intent intent = new Intent(DashboardActivity.this, TipsActivity.class);
        startActivity(intent);
    }
}
