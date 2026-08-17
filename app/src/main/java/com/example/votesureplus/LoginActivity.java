package com.example.votesureplus;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    Button voterBtn, adminBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        voterBtn = findViewById(R.id.voterBtn);
        adminBtn = findViewById(R.id.adminBtn);

        voterBtn.setOnClickListener(v ->
                startActivity(new Intent(this, VoterActivity.class)));

        adminBtn.setOnClickListener(v ->
                startActivity(new Intent(this, AdminActivity.class)));
    }
}