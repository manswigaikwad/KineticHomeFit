package com.example.kinetichomefit;

import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Declare UI components for Login and YouTube Link
    private Button loginBtn, registerRedirectBtn, workoutBtn;
    private EditText emailInput, passwordInput;
    private DBHelper dbHelper;

    // Declare UI components for workout day details
    Button btnDay4, btnDay5, btnDay6, btnDay7;
    TextView tvDay4Description, tvDay4Benefit, tvDay5Description, tvDay5Benefit, tvDay6Description, tvDay6Benefit, tvDay7Description, tvDay7Benefit;
    ImageView ivDay4Image, ivDay5Image, ivDay6Image, ivDay7Image;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI components for Login and YouTube
        emailInput = findViewById(R.id.editTextEmail);
        passwordInput = findViewById(R.id.editTextPassword);
        loginBtn = findViewById(R.id.buttonLogin);
        registerRedirectBtn = findViewById(R.id.buttonRegisterRedirect);
        workoutBtn = findViewById(R.id.buttonWorkout);  // Link to YouTube button

        dbHelper = new DBHelper(this);

        // Initialize UI components for workout day details
        btnDay4 = findViewById(R.id.btnDay4);
        btnDay5 = findViewById(R.id.btnDay5);
        btnDay6 = findViewById(R.id.btnDay6);
        btnDay7 = findViewById(R.id.btnDay7);

        tvDay4Description = findViewById(R.id.tvDay4Description);
        tvDay4Benefit = findViewById(R.id.tvDay4Benefit);
        tvDay5Description = findViewById(R.id.tvDay5Description);
        tvDay5Benefit = findViewById(R.id.tvDay5Benefit);
        tvDay6Description = findViewById(R.id.tvDay6Description);
        tvDay6Benefit = findViewById(R.id.tvDay6Benefit);
        tvDay7Description = findViewById(R.id.tvDay7Description);
        tvDay7Benefit = findViewById(R.id.tvDay7Benefit);

        ivDay4Image = findViewById(R.id.ivDay4Image);
        ivDay5Image = findViewById(R.id.ivDay5Image);
        ivDay6Image = findViewById(R.id.ivDay6Image);
        ivDay7Image = findViewById(R.id.ivDay7Image);

        // Set OnClickListener for login button
        loginBtn.setOnClickListener(v -> {
            String email = emailInput.getText().toString();
            String password = passwordInput.getText().toString();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                Cursor cursor = dbHelper.getUserByEmailAndPassword(email, password);
                if (cursor != null && cursor.moveToFirst()) {
                    String username = cursor.getString(cursor.getColumnIndex("name"));
                    // Removed session management here
                    redirectToHome();
                } else {
                    Toast.makeText(this, "Invalid Email or Password", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Set OnClickListener for the register button
        registerRedirectBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
            startActivity(intent);
        });

        // Set OnClickListener for workout button to open YouTube link
        workoutBtn.setOnClickListener(v -> {
            String youtubeLink = "https://www.youtube.com/watch?v=dQw4w9WgXcQ";  // Example link
            openYouTubeLink(youtubeLink);
        });

        // Set OnClickListener for workout day buttons
        btnDay4.setOnClickListener(v -> showDayDetails(4));
        btnDay5.setOnClickListener(v -> showDayDetails(5));
        btnDay6.setOnClickListener(v -> showDayDetails(6));
        btnDay7.setOnClickListener(v -> showDayDetails(7));
    }

    private void redirectToHome() {
        Intent intent = new Intent(MainActivity.this, HomeActivity.class);
        startActivity(intent);
        finish();
    }

    // Open the YouTube video link in a browser
    private void openYouTubeLink(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(intent);
    }

    // Method to show the details of each workout day
    private void showDayDetails(int day) {
        hideAllContent();  // Hide all content before showing the selected day's details

        switch (day) {
            case 4:
                tvDay4Description.setVisibility(View.VISIBLE);
                tvDay4Benefit.setVisibility(View.VISIBLE);
                ivDay4Image.setVisibility(View.VISIBLE);
                break;
            case 5:
                tvDay5Description.setVisibility(View.VISIBLE);
                tvDay5Benefit.setVisibility(View.VISIBLE);
                ivDay5Image.setVisibility(View.VISIBLE);
                break;
            case 6:
                tvDay6Description.setVisibility(View.VISIBLE);
                tvDay6Benefit.setVisibility(View.VISIBLE);
                ivDay6Image.setVisibility(View.VISIBLE);
                break;
            case 7:
                tvDay7Description.setVisibility(View.VISIBLE);
                tvDay7Benefit.setVisibility(View.VISIBLE);
                ivDay7Image.setVisibility(View.VISIBLE);
                break;
        }
    }

    // Method to hide all workout day content
    private void hideAllContent() {
        tvDay4Description.setVisibility(View.GONE);
        tvDay4Benefit.setVisibility(View.GONE);
        ivDay4Image.setVisibility(View.GONE);

        tvDay5Description.setVisibility(View.GONE);
        tvDay5Benefit.setVisibility(View.GONE);
        ivDay5Image.setVisibility(View.GONE);

        tvDay6Description.setVisibility(View.GONE);
        tvDay6Benefit.setVisibility(View.GONE);
        ivDay6Image.setVisibility(View.GONE);

        tvDay7Description.setVisibility(View.GONE);
        tvDay7Benefit.setVisibility(View.GONE);
        ivDay7Image.setVisibility(View.GONE);
    }
}
