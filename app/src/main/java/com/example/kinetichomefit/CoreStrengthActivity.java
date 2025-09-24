package com.example.kinetichomefit;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CoreStrengthActivity extends AppCompatActivity {

    private Button startSessionButton;
    private TextView timerTextView;
    private CountDownTimer countDownTimer;
    private long timeLeftInMillis = 60000;  // 1 minute for example
    private boolean timerRunning = false;
    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_core_strength);

        startSessionButton = findViewById(R.id.buttonStartSession);
        timerTextView = findViewById(R.id.tvTimer);

        // Set up the button click listener
        startSessionButton.setOnClickListener(v -> startSession());
    }

    private void startSession() {
        if (!timerRunning) {
            // Start the timer
            startTimer();
            // Play the MP3 from raw folder
            playAudio();
        } else {
            Toast.makeText(this, "Session is already running", Toast.LENGTH_SHORT).show();
        }
    }

    private void startTimer() {
        countDownTimer = new CountDownTimer(timeLeftInMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeftInMillis = millisUntilFinished;
                updateTimer();
            }

            @Override
            public void onFinish() {
                Toast.makeText(CoreStrengthActivity.this, "Session Finished", Toast.LENGTH_SHORT).show();
                stopAudio();
            }
        }.start();

        timerRunning = true;
        startSessionButton.setText("Pause Session");
    }

    private void updateTimer() {
        int minutes = (int) (timeLeftInMillis / 1000) / 60;
        int seconds = (int) (timeLeftInMillis / 1000) % 60;
        String timeLeft = String.format("%02d:%02d", minutes, seconds);
        timerTextView.setText(timeLeft);
    }

    private void playAudio() {
        // Create the MediaPlayer and play the audio from raw folder
        mediaPlayer = MediaPlayer.create(this, R.raw.alarm_sound); // Replace with your MP3 file name
        mediaPlayer.start();
    }

    private void stopAudio() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
    }
}
