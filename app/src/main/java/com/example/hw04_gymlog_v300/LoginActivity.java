package com.example.hw04_gymlog_v300;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.hw04_gymlog_v300.Database.GymLogRepository;
import com.example.hw04_gymlog_v300.Database.entities.User;
import com.example.hw04_gymlog_v300.databinding.ActivityLoginBinding;


public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;

    private GymLogRepository repository;
    private User user = null;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        repository = GymLogRepository.getRepository(getApplication());

        binding.loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(!verifyUser()){
                    toastMaker("Invalid username or password");
                    return;
                }
                else {
                    Intent intent = MainActivity.mainIntentFactory(getApplicationContext(), user.getId());
                    startActivity(intent);
                }

            }
        });

    }

    private boolean verifyUser() {
        String username = binding.userNameLoginEditText.getText().toString();
        if(username.isEmpty()){
            toastMaker("Please enter a username");
            return false;
        }
        user = repository.getUserByUsername(username);
        if(user != null){
            String password = binding.passwordLoginEditText.getText().toString();
            if(password.isEmpty()){
                toastMaker("Please enter a password");
                return false;
            }
            if(password.equals(user.getPassword())) {
                return true;
            } else {
                toastMaker("Invalid password");
                return false;
            }

        }
        toastMaker(String.format("No %s found",username));
        return false;
        }

    private void toastMaker(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    static Intent loginIntentFactory (Context context) {
        return new Intent(context, LoginActivity.class);
    }
}
