package com.example.kinetichomefit;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText emailInput, passwordInput;
    Button loginBtn, registerRedirectBtn;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        emailInput = findViewById(R.id.editTextEmail);
        passwordInput = findViewById(R.id.editTextPassword);
        loginBtn = findViewById(R.id.buttonLogin);
        registerRedirectBtn = findViewById(R.id.buttonRegisterRedirect);

        dbHelper = new DBHelper(this);

        loginBtn.setOnClickListener(v -> {
            String email = emailInput.getText().toString();
            String password = passwordInput.getText().toString();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                // Get the user's details from the database
                Cursor cursor = dbHelper.getUserByEmailAndPassword(email, password);
                if (cursor != null && cursor.moveToFirst()) {
                    // Assuming the user's name is stored in the "name" column
                    String username = cursor.getString(cursor.getColumnIndex("name"));

                    // Show a Toast message for successful login
                    Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();

                    // Pass the username to the DashboardActivity
                    Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
                    intent.putExtra("username", username);  // Pass the username here
                    startActivity(intent);
                    finish(); // Close the login activity
                } else {
                    Toast.makeText(this, "Invalid Email or Password", Toast.LENGTH_SHORT).show();
                }
            }
        });

        registerRedirectBtn.setOnClickListener(v -> {
            // Redirect to the RegisterActivity for registration
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }
}
