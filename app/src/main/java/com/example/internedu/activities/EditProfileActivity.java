package com.example.internedu.activities;


import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.internedu.R;


public class EditProfileActivity extends AppCompatActivity {


    EditText etName, etEmail, etMobile;
    Button btnUpdateProfile;



    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_edit_profile);



        etName = findViewById(R.id.etName);

        etEmail = findViewById(R.id.etEmail);

        etMobile = findViewById(R.id.etMobile);


        btnUpdateProfile =
                findViewById(R.id.btnUpdateProfile);



        btnUpdateProfile.setOnClickListener(v -> {


            updateProfile();


        });


    }



    private void updateProfile(){


        String name =
                etName.getText().toString();


        String email =
                etEmail.getText().toString();


        String mobile =
                etMobile.getText().toString();



        if(name.isEmpty()
                || email.isEmpty()
                || mobile.isEmpty()){


            Toast.makeText(
                    this,
                    "Fill all fields",
                    Toast.LENGTH_SHORT
            ).show();


            return;

        }



        Toast.makeText(
                this,
                "Profile Updated Successfully",
                Toast.LENGTH_SHORT
        ).show();


    }


}