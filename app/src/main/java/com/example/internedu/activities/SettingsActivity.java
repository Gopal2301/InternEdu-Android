package com.example.internedu.activities;


import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;


import androidx.appcompat.app.AppCompatActivity;


import com.example.internedu.R;



public class SettingsActivity extends AppCompatActivity {



    Button btnChangePassword;
    Button btnAboutApp;
    Button btnLogout;



    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_settings);



        btnChangePassword =
                findViewById(R.id.btnChangePassword);


        btnAboutApp =
                findViewById(R.id.btnAboutApp);


        btnLogout =
                findViewById(R.id.btnLogout);




        // Change Password Button

        btnChangePassword.setOnClickListener(v -> {


            Intent intent =
                    new Intent(
                            SettingsActivity.this,
                            ChangePasswordActivity.class
                    );


            startActivity(intent);


        });




        // About App Button

        btnAboutApp.setOnClickListener(v -> {


            Intent intent =
                    new Intent(
                            SettingsActivity.this,
                            AboutActivity.class
                    );


            startActivity(intent);


        });





        // Logout Button

        btnLogout.setOnClickListener(v -> {


            SharedPreferences preferences =
                    getSharedPreferences(
                            "UserSession",
                            MODE_PRIVATE
                    );


            preferences.edit()
                    .clear()
                    .apply();




            Intent intent =
                    new Intent(
                            SettingsActivity.this,
                            LoginActivity.class
                    );


            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );


            startActivity(intent);


            finish();


        });



    }


}