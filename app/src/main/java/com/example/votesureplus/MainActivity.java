package com.example.votesureplus;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button voterBtn;
    Button adminBtn;
    Button resultBtn;
    Button rulesBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        voterBtn = findViewById(R.id.btnVoter);
        adminBtn = findViewById(R.id.btnAdmin);
        resultBtn = findViewById(R.id.btnResult);
        rulesBtn = findViewById(R.id.rulesBtn);  // ✅ MATCHED WITH XML

        // Election Day Message
        Toast.makeText(this,
                "🔔 Today is Election Day! Please cast your vote responsibly.",
                Toast.LENGTH_LONG).show();

        // Voter Button
        voterBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, VoterActivity.class);
            startActivity(intent);
        });

        // Admin Button
        adminBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AdminActivity.class);
            startActivity(intent);
        });

        // Result Button
        resultBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ResultActivity.class);
            startActivity(intent);
        });

        // Rules Button
        rulesBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RulesActivity.class);
            startActivity(intent);
        });
    }
}