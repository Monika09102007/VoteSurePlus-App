package com.example.votesureplus;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class AdminActivity extends AppCompatActivity {

    Button feedbackBtn, resultBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        feedbackBtn = findViewById(R.id.feedbackBtn);
        resultBtn = findViewById(R.id.resultBtn);

        feedbackBtn.setOnClickListener(v ->
                startActivity(new Intent(this, FeedbackActivity.class)));

        resultBtn.setOnClickListener(v ->
                startActivity(new Intent(this, ResultActivity.class)));
    }
}