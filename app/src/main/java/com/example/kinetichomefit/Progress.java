package com.example.kinetichomefit;

public class Progress {

    private String date;
    private String workoutType;
    private String duration;
    private String caloriesBurned;

    public Progress(String date, String workoutType, String duration, String caloriesBurned) {
        this.date = date;
        this.workoutType = workoutType;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
    }

    public String getDate() {
        return date;
    }

    public String getWorkoutType() {
        return workoutType;
    }

    public String getDuration() {
        return duration;
    }

    public String getCaloriesBurned() {
        return caloriesBurned;
    }
}
