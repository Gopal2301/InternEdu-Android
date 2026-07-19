package com.example.internedu.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.internedu.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class AdminLoginActivity extends AppCompatActivity {

    TextInputEditText etAdminEmail, etAdminPassword;
    MaterialButton btnAdminLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_login);

        etAdminEmail = findViewById(R.id.etAdminEmail);
        etAdminPassword = findViewById(R.id.etAdminPassword);
        btnAdminLogin = findViewById(R.id.btnAdminLogin);

        btnAdminLogin.setOnClickListener(v -> {

            String email = etAdminEmail.getText().toString().trim();
            String password = etAdminPassword.getText().toString().trim();

            if (email.isEmpty()) {
                etAdminEmail.setError("Enter Email");
                return;
            }

            if (password.isEmpty()) {
                etAdminPassword.setError("Enter Password");
                return;
            }

            if (email.equals("admin@internedu.com")
                    && password.equals("admin123")) {

                Toast.makeText(
                        AdminLoginActivity.this,
                        "Admin Login Successful",
                        Toast.LENGTH_SHORT
                ).show();

                Intent intent = new Intent(
                        AdminLoginActivity.this,
                        AdminDashboardActivity.class
                );

                startActivity(intent);
                finish();

            } else {

                Toast.makeText(
                        AdminLoginActivity.this,
                        "Invalid Admin Credentials",
                        Toast.LENGTH_SHORT
                ).show();
            }

        });
    }
}