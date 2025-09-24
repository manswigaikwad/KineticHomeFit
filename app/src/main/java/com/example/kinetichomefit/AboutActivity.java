package com.example.kinetichomefit;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class AboutActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        TextView aboutInfo = findViewById(R.id.tvAboutDetails);
        String info = "👨‍💻 Name: Parth Deshmukh\n" +
                "📱 Mobile: 9405076859\n" +
                "📧 Email: parth@example.com\n\n" +
                "📋 Project: Kinetic HomeFit\n" +
                "📌 Summary: This project helps users stay fit by offering personalized workout plans and tracking.\n" +
                "Stay healthy, stay active! 💪";

        aboutInfo.setText(info);
    }
}
