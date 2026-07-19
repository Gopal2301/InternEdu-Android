package com.example.internedu.activities;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.internedu.R;
import com.example.internedu.database.DatabaseHelper;


public class ChangePasswordActivity extends AppCompatActivity {


    EditText etOldPassword;
    EditText etNewPassword;
    EditText etConfirmPassword;

    Button btnChangePassword;

    DatabaseHelper databaseHelper;

    String userEmail;



    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_change_password);



        etOldPassword = findViewById(R.id.etOldPassword);

        etNewPassword = findViewById(R.id.etNewPassword);

        etConfirmPassword = findViewById(R.id.etConfirmPassword);


        btnChangePassword =
                findViewById(R.id.btnChangePassword);



        databaseHelper =
                new DatabaseHelper(this);



        // Get Logged User Email

        SharedPreferences preferences =
                getSharedPreferences(
                        "UserSession",
                        MODE_PRIVATE
                );


        userEmail =
                preferences.getString(
                        "email",
                        ""
                );



        btnChangePassword.setOnClickListener(v -> {

            changePassword();

        });


    }




    private void changePassword(){


        String oldPassword =
                etOldPassword.getText()
                        .toString()
                        .trim();


        String newPassword =
                etNewPassword.getText()
                        .toString()
                        .trim();


        String confirmPassword =
                etConfirmPassword.getText()
                        .toString()
                        .trim();




        if(oldPassword.isEmpty()
                || newPassword.isEmpty()
                || confirmPassword.isEmpty()){


            Toast.makeText(
                    this,
                    "Please fill all fields",
                    Toast.LENGTH_SHORT
            ).show();


            return;

        }




        if(!newPassword.equals(confirmPassword)){


            Toast.makeText(
                    this,
                    "New password not matched",
                    Toast.LENGTH_SHORT
            ).show();


            return;

        }




        if(newPassword.length() < 6){


            Toast.makeText(
                    this,
                    "Password must be at least 6 characters",
                    Toast.LENGTH_SHORT
            ).show();


            return;

        }




        // Check Old Password

        boolean oldPasswordCorrect =
                databaseHelper.checkOldPassword(
                        userEmail,
                        oldPassword
                );



        if(!oldPasswordCorrect){


            Toast.makeText(
                    this,
                    "Old Password Incorrect",
                    Toast.LENGTH_SHORT
            ).show();


            return;

        }





        // Update Password

        boolean update =
                databaseHelper.updatePassword(
                        userEmail,
                        newPassword
                );



        if(update){


            Toast.makeText(
                    this,
                    "Password Updated Successfully",
                    Toast.LENGTH_SHORT
            ).show();


            finish();



        }else{


            Toast.makeText(
                    this,
                    "Password Update Failed",
                    Toast.LENGTH_SHORT
            ).show();


        }


    }


}