package com.example.votesureplus;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class FeedbackActivity extends AppCompatActivity {

    Spinner issueSpinner;
    Button submitBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feedback);

        issueSpinner = findViewById(R.id.issueSpinner);
        submitBtn = findViewById(R.id.submitFeedbackBtn);

        String[] issues = {
                "Select Issue",
                "Road Damage",
                "Drainage Issue",
                "Water Scarcity",
                "Street Light Problem",
                "Garbage Disposal",
                "Public Safety",
                "Healthcare Issues",
                "Education Issues"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                issues
        );

        issueSpinner.setAdapter(adapter);

        submitBtn.setOnClickListener(v ->
                Toast.makeText(this, "Feedback Submitted ✅", Toast.LENGTH_LONG).show()
        );
    }
}