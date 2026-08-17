package com.example.votesureplus;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class VoterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_voter);

        EditText voterId = findViewById(R.id.voterId);
        EditText voterName = findViewById(R.id.voterName);
        Button registerBtn = findViewById(R.id.registerBtn);

        registerBtn.setOnClickListener(v -> {

            String id = voterId.getText().toString();
            String name = voterName.getText().toString();

            if (id.isEmpty() || name.isEmpty()) {
                Toast.makeText(this, "Please enter all details", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Registered Successfully ✅", Toast.LENGTH_LONG).show();
            }
        });
    }
}