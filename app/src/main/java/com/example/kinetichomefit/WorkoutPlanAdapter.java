package com.example.kinetichomefit;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class WorkoutPlanAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<WorkoutPlan> workoutPlans;
    private LayoutInflater inflater;

    public WorkoutPlanAdapter(Context context, ArrayList<WorkoutPlan> workoutPlans) {
        this.context = context;
        this.workoutPlans = workoutPlans;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return workoutPlans.size();
    }

    @Override
    public Object getItem(int position) {
        return workoutPlans.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_workout_plan, parent, false);
        }

        // Set up the view for each workout plan
        WorkoutPlan workoutPlan = workoutPlans.get(position);

        ImageView imageView = convertView.findViewById(R.id.ivWorkoutImage);
        TextView nameTextView = convertView.findViewById(R.id.tvWorkoutName);
        TextView descriptionTextView = convertView.findViewById(R.id.tvWorkoutDescription);

        // Set the image, name, and description for the current workout plan
        imageView.setImageResource(workoutPlan.getImageResourceId());
        nameTextView.setText(workoutPlan.getName());
        descriptionTextView.setText(workoutPlan.getDescription());

        return convertView;
    }
}
