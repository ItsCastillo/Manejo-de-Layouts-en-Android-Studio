package com.example.layoutsapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnLogin = findViewById(R.id.btnLogin);
        TextView btnRegister = findViewById(R.id.btnRegister);

        btnLogin.setOnClickListener(view -> {

            Intent intent =
                    new Intent(MainActivity.this,
                            DashboardActivity.class);

            startActivity(intent);
        });

        btnRegister.setOnClickListener(view -> {

            Intent intent =
                    new Intent(MainActivity.this,
                            RegisterActivity.class);

            startActivity(intent);
        });
    }
}