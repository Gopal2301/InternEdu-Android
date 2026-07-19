
package com.example.internedu.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.internedu.R;
import com.example.internedu.database.DatabaseHelper;
import com.google.android.material.button.MaterialButton;

public class LoginActivity extends AppCompatActivity {

    EditText etEmail;
    EditText etPassword;

    MaterialButton btnLogin;

    TextView tvRegister, tvForgot;

    DatabaseHelper databaseHelper;


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_login);



        // Session Check

        SharedPreferences preferences =
                getSharedPreferences(
                        "UserSession",
                        MODE_PRIVATE
                );


        boolean isLoggedIn =
                preferences.getBoolean(
                        "isLoggedIn",
                        false
                );


        if (isLoggedIn) {

            startActivity(
                    new Intent(
                            LoginActivity.this,
                            DashboardActivity.class
                    )
            );

            finish();

            return;

        }



        etEmail = findViewById(R.id.etEmail);

        etPassword = findViewById(R.id.etPassword);

        btnLogin = findViewById(R.id.btnLogin);

        tvRegister = findViewById(R.id.tvRegister);

        tvForgot = findViewById(R.id.tvForgot);



        // Database Helper

        databaseHelper = new DatabaseHelper(this);




        btnLogin.setOnClickListener(new View.OnClickListener() {


            @Override
            public void onClick(View v) {


                String email =
                        etEmail.getText() != null
                                ? etEmail.getText()
                                .toString()
                                .trim()
                                : "";



                String password =
                        etPassword.getText() != null
                                ? etPassword.getText()
                                .toString()
                                .trim()
                                : "";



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



                if (password.isEmpty()) {


                    etPassword.setError("Enter Password");

                    etPassword.requestFocus();

                    return;

                }



                if (password.length() < 6) {


                    etPassword.setError(
                            "Password must be at least 6 characters"
                    );


                    etPassword.requestFocus();

                    return;

                }




                // SQLite Login Check

                boolean success =
                        databaseHelper.checkLogin(
                                email,
                                password
                        );



                if (success) {


                    // Save Login Session + Email

                    SharedPreferences preferences =
                            getSharedPreferences(
                                    "UserSession",
                                    MODE_PRIVATE
                            );



                    SharedPreferences.Editor editor =
                            preferences.edit();



                    editor.putBoolean(
                            "isLoggedIn",
                            true
                    );



                    editor.putString(
                            "email",
                            email
                    );



                    editor.apply();





                    startActivity(
                            new Intent(
                                    LoginActivity.this,
                                    DashboardActivity.class
                            )
                    );



                    finish();



                } else {


                    etPassword.setError(
                            "Invalid Email or Password"
                    );


                    etPassword.requestFocus();


                }


            }

        });




        tvRegister.setOnClickListener(new View.OnClickListener() {


            @Override
            public void onClick(View view) {


                Intent intent =
                        new Intent(
                                LoginActivity.this,
                                RegisterActivity.class
                        );


                startActivity(intent);


            }

        });





        tvForgot.setOnClickListener(v ->

                startActivity(
                        new Intent(
                                LoginActivity.this,
                                ForgotPasswordActivity.class
                        )
                )

        );


    }

}