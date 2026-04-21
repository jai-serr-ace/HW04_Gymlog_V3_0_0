package com.example.hw04_gymlog_v300;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.hw04_gymlog_v300.Database.GymLogRepository;
import com.example.hw04_gymlog_v300.Database.entities.GymLog;
import com.example.hw04_gymlog_v300.databinding.ActivityMainBinding;

import java.util.Locale;
import java.util.Objects;

public class MainActivity extends AppCompatActivity {
    ActivityMainBinding binding;
    private GymLogRepository repository;
    public static final String TAG = "GYM_LOG";
    String mExercise = "";
    double mWeight = 0.0;
    int mReps = 0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        repository =  GymLogRepository.getRepository(getApplication());

        binding.logButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getInformationFromDisplay();
                updateDisplay();
            }
        });


    }
    private void insertGymLog() {
        GymLog gymLog = new GymLog(mExercise, mWeight, mReps);


    }

    private void updateDisplay(){
        String currentInfo = binding.logDisplayTextView.getText().toString();
        Log.d(TAG, "currentInfo: " + currentInfo);
        String newDisplay = String.format(Locale.US, "Exercise:%s%nWeight:%.2f%nReps:%d%n=-=-=-=%n%s", mExercise, mWeight, mReps, currentInfo);
        binding.logDisplayTextView.setText(newDisplay);
        }

    private void getInformationFromDisplay(){
        mExercise = binding.exerciseEditText.getText().toString();
        try {
            mWeight = Double.parseDouble(binding.weightEditText.getText().toString());
        } catch (NumberFormatException e){
            Log.d(TAG, "Error reading value from Reps edit text.");
        }
        try {
            mReps = Integer.parseInt(binding.repEditText.getText().toString());
        } catch (NumberFormatException e){
            Log.d(TAG, "Error reading value from Reps edit text.");
        }

    }
}