package com.example.internedu.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.internedu.R;
import com.google.android.material.button.MaterialButton;

public class InternshipDetailActivity extends AppCompatActivity {

    TextView tvTitle, tvCompany, tvLocation;
    MaterialButton btnApplyNow;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_internship_detail);

        tvTitle = findViewById(R.id.tvTitle);
        tvCompany = findViewById(R.id.tvCompany);
        tvLocation = findViewById(R.id.tvLocation);
        btnApplyNow = findViewById(R.id.btnApplyNow);

        String title = getIntent().getStringExtra("title");
        String company = getIntent().getStringExtra("company");
        String location = getIntent().getStringExtra("location");

        tvTitle.setText(title);
        tvCompany.setText(company);
        tvLocation.setText(location);

        btnApplyNow.setOnClickListener(v -> {

            Intent intent = new Intent(
                    InternshipDetailActivity.this,
                    ApplyActivity.class
            );

            intent.putExtra("title", title);
            intent.putExtra("company", company);
            intent.putExtra("location", location);

            startActivity(intent);

        });
    }
}