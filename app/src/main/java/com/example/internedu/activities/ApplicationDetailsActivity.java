package com.example.internedu.activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.internedu.R;

public class ApplicationDetailsActivity extends AppCompatActivity {

    TextView tvTitle, tvCompany, tvLocation;
    TextView tvApplicant, tvEmail, tvMobile, tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_application_details);

        tvTitle = findViewById(R.id.tvTitle);
        tvCompany = findViewById(R.id.tvCompany);
        tvLocation = findViewById(R.id.tvLocation);
        tvApplicant = findViewById(R.id.tvApplicant);
        tvEmail = findViewById(R.id.tvEmail);
        tvMobile = findViewById(R.id.tvMobile);
        tvStatus = findViewById(R.id.tvStatus);

        tvTitle.setText(getIntent().getStringExtra("title"));
        tvCompany.setText(getIntent().getStringExtra("company"));
        tvLocation.setText(getIntent().getStringExtra("location"));
        tvApplicant.setText(getIntent().getStringExtra("applicant"));
        tvEmail.setText(getIntent().getStringExtra("email"));
        tvMobile.setText(getIntent().getStringExtra("mobile"));
        tvStatus.setText(getIntent().getStringExtra("status"));
    }
}