package com.example.internedu.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.internedu.R;
import com.example.internedu.database.DatabaseHelper;

public class ApplyActivity extends AppCompatActivity {

    EditText etApplicantName, etApplicantEmail, etApplicantMobile;
    Button btnApply;

    DatabaseHelper databaseHelper;

    String title, company, location;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_apply);

        etApplicantName = findViewById(R.id.etApplicantName);
        etApplicantEmail = findViewById(R.id.etApplicantEmail);
        etApplicantMobile = findViewById(R.id.etApplicantMobile);
        btnApply = findViewById(R.id.btnApply);

        databaseHelper = new DatabaseHelper(this);

        // Receive Internship Details
        title = getIntent().getStringExtra("title");
        company = getIntent().getStringExtra("company");
        location = getIntent().getStringExtra("location");

        btnApply.setOnClickListener(v -> {

            String name = etApplicantName.getText().toString().trim();
            String email = etApplicantEmail.getText().toString().trim();
            String mobile = etApplicantMobile.getText().toString().trim();

            if (TextUtils.isEmpty(name)) {
                etApplicantName.setError("Enter Full Name");
                return;
            }

            if (TextUtils.isEmpty(email)) {
                etApplicantEmail.setError("Enter Email");
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etApplicantEmail.setError("Invalid Email");
                return;
            }

            if (TextUtils.isEmpty(mobile)) {
                etApplicantMobile.setError("Enter Mobile Number");
                return;
            }

            if (mobile.length() != 10) {
                etApplicantMobile.setError("Enter Valid Mobile Number");
                return;
            }

            boolean success = databaseHelper.insertApplication(
                    title,
                    company,
                    location,
                    name,
                    email,
                    mobile
            );

            if (success) {

                Toast.makeText(
                        ApplyActivity.this,
                        "Application Submitted Successfully!",
                        Toast.LENGTH_SHORT
                ).show();

                Intent intent = new Intent(
                        ApplyActivity.this,
                        MyApplicationsActivity.class
                );

                startActivity(intent);
                finish();

            } else {

                Toast.makeText(
                        ApplyActivity.this,
                        "Application Failed!",
                        Toast.LENGTH_SHORT
                ).show();
            }

        });
    }
}