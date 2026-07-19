package com.example.internedu.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.internedu.R;
import com.example.internedu.database.DatabaseHelper;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class RegisterActivity extends AppCompatActivity {

    TextInputEditText etName;
    TextInputEditText etEmail;
    TextInputEditText etMobile;
    TextInputEditText etPassword;
    TextInputEditText etConfirmPassword;

    MaterialButton btnRegister;

    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etMobile = findViewById(R.id.etMobile);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);

        btnRegister = findViewById(R.id.btnRegister);

        databaseHelper = new DatabaseHelper(this);

        btnRegister.setOnClickListener(view -> {

            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String mobile = etMobile.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String confirmPassword = etConfirmPassword.getText().toString().trim();

            // Name Validation
            if (name.isEmpty()) {
                etName.setError("Enter Full Name");
                etName.requestFocus();
                return;
            }

            // Email Validation
            if (email.isEmpty()) {
                etEmail.setError("Enter Email");
                etEmail.requestFocus();
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.setError("Invalid Email");
                etEmail.requestFocus();
                return;
            }

            // Mobile Validation
            if (mobile.isEmpty()) {
                etMobile.setError("Enter Mobile Number");
                etMobile.requestFocus();
                return;
            }

            if (mobile.length() != 10) {
                etMobile.setError("Enter Valid Mobile Number");
                etMobile.requestFocus();
                return;
            }

            // Password Validation
            if (password.isEmpty()) {
                etPassword.setError("Enter Password");
                etPassword.requestFocus();
                return;
            }

            if (password.length() < 6) {
                etPassword.setError("Password must be at least 6 characters");
                etPassword.requestFocus();
                return;
            }

            // Confirm Password Validation
            if (!password.equals(confirmPassword)) {
                etConfirmPassword.setError("Passwords do not match");
                etConfirmPassword.requestFocus();
                return;
            }

            // Email Already Exists
            if (databaseHelper.checkEmail(email)) {
                etEmail.setError("Email already registered");
                etEmail.requestFocus();
                return;
            }

            // Insert User
            boolean inserted = databaseHelper.insertUser(
                    name,
                    email,
                    password,
                    mobile
            );

            if (inserted) {

                Toast.makeText(
                        RegisterActivity.this,
                        "Registration Successful",
                        Toast.LENGTH_SHORT
                ).show();

                startActivity(
                        new Intent(
                                RegisterActivity.this,
                                LoginActivity.class
                        )
                );

                finish();

            } else {

                Toast.makeText(
                        RegisterActivity.this,
                        "Registration Failed",
                        Toast.LENGTH_SHORT
                ).show();

            }

        });

    }

}