package com.example.lab_1_sas_houda;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;
public class MainActivity extends AppCompatActivity {

    int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView textScore = findViewById(R.id.text_score);
        Button buttonNotify = findViewById(R.id.button_notify);
        Button buttonIncrement = findViewById(R.id.button_increment);

        buttonNotify.setOnClickListener(v -> {
            Toast.makeText(this, "Bonjour Houda !", Toast.LENGTH_SHORT).show();
        });

        buttonIncrement.setOnClickListener(v -> {
            score++;
            textScore.setText(String.valueOf(score));
        });
    }
}