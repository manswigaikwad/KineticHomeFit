package com.example.kinetichomefit;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.ArrayList;

public class ProgressAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Progress> progressList;

    public ProgressAdapter(Context context, ArrayList<Progress> progressList) {
        this.context = context;
        this.progressList = progressList;
    }

    @Override
    public int getCount() {
        return progressList.size();
    }

    @Override
    public Object getItem(int position) {
        return progressList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.progress_item, parent, false);
        }

        Progress progress = progressList.get(position);

        TextView dateTextView = convertView.findViewById(R.id.dateTextView);
        TextView workoutTypeTextView = convertView.findViewById(R.id.workoutTypeTextView);
        TextView durationTextView = convertView.findViewById(R.id.durationTextView);
        TextView caloriesTextView = convertView.findViewById(R.id.caloriesTextView);

        dateTextView.setText(progress.getDate());
        workoutTypeTextView.setText(progress.getWorkoutType());
        durationTextView.setText(progress.getDuration());
        caloriesTextView.setText(progress.getCaloriesBurned());

        return convertView;
    }
}
