package com.fitnesstracker;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

/**
 * Main Activity for Fitness Tracker App
 * Features: Workout Logging, Calorie Counter, Reminders
 */
public class MainActivity extends AppCompatActivity {

    private EditText etWorkoutName, etDuration, etCalories;
    private TextView tvTotalCalories, tvWorkoutHistory;
    private Button btnLogWorkout, btnSetReminder;
    private SharedPreferences sharedPreferences;
    private int totalCalories = 0;
    private StringBuilder workoutHistory = new StringBuilder();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();
        loadSavedData();
        setupClickListeners();
    }

    private void initializeViews() {
        etWorkoutName = findViewById(R.id.etWorkoutName);
        etDuration = findViewById(R.id.etDuration);
        etCalories = findViewById(R.id.etCalories);
        tvTotalCalories = findViewById(R.id.tvTotalCalories);
        tvWorkoutHistory = findViewById(R.id.tvWorkoutHistory);
        btnLogWorkout = findViewById(R.id.btnLogWorkout);
        btnSetReminder = findViewById(R.id.btnSetReminder);
        
        sharedPreferences = getSharedPreferences("FitnessTrackerPrefs", MODE_PRIVATE);
    }

    private void loadSavedData() {
        totalCalories = sharedPreferences.getInt("totalCalories", 0);
        String savedHistory = sharedPreferences.getString("workoutHistory", "");
        workoutHistory = new StringBuilder(savedHistory);
        
        updateUI();
    }

    private void setupClickListeners() {
        btnLogWorkout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logWorkout();
            }
        });

        btnSetReminder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setWorkoutReminder();
            }
        });
    }

    private void logWorkout() {
        String workoutName = etWorkoutName.getText().toString().trim();
        String durationStr = etDuration.getText().toString().trim();
        String caloriesStr = etCalories.getText().toString().trim();

        if (workoutName.isEmpty() || durationStr.isEmpty() || caloriesStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int duration = Integer.parseInt(durationStr);
        int calories = Integer.parseInt(caloriesStr);

        // Add to history
        String entry = workoutName + " - " + duration + " mins - " + calories + " cal\n";
        workoutHistory.append(entry);
        
        // Update total calories
        totalCalories += calories;

        // Save data
        saveData();
        updateUI();
        clearInputFields();

        Toast.makeText(this, "Workout logged successfully!", Toast.LENGTH_SHORT).show();
    }

    private void setWorkoutReminder() {
        AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
        Intent intent = new Intent(this, ReminderReceiver.class);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(this, 0, intent, 
            PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        // Set reminder for next day at 8 AM
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR, 1);
        calendar.set(Calendar.HOUR_OF_DAY, 8);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);

        alarmManager.setExact(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(), pendingIntent);
        
        Toast.makeText(this, "Reminder set for tomorrow at 8:00 AM!", Toast.LENGTH_SHORT).show();
    }

    private void saveData() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putInt("totalCalories", totalCalories);
        editor.putString("workoutHistory", workoutHistory.toString());
        editor.apply();
    }

    private void updateUI() {
        tvTotalCalories.setText("Total Calories Burned: " + totalCalories);
        tvWorkoutHistory.setText(workoutHistory.length() > 0 ? 
            workoutHistory.toString() : "No workouts logged yet");
    }

    private void clearInputFields() {
        etWorkoutName.setText("");
        etDuration.setText("");
        etCalories.setText("");
    }
}
