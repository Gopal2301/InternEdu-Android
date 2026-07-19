package com.example.internedu.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.internedu.R;

public class ProfileActivity extends AppCompatActivity {


    Button btnEditProfile;


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_profile);



        btnEditProfile = findViewById(R.id.btnEditProfile);



        btnEditProfile.setOnClickListener(v -> {


            Intent intent = new Intent(
                    ProfileActivity.this,
                    EditProfileActivity.class
            );


            startActivity(intent);


        });


    }

}