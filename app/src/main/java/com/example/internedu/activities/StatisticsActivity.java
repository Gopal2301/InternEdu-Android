package com.example.internedu.activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.internedu.R;
import com.example.internedu.database.DatabaseHelper;

public class StatisticsActivity extends AppCompatActivity {

    TextView tvTotalUsers;
    TextView tvTotalApplications;
    TextView tvAccepted;
    TextView tvRejected;

    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_statistics);

        tvTotalUsers = findViewById(R.id.tvTotalUsers);
        tvTotalApplications = findViewById(R.id.tvTotalApplications);
        tvAccepted = findViewById(R.id.tvAccepted);
        tvRejected = findViewById(R.id.tvRejected);

        databaseHelper = new DatabaseHelper(this);

        int totalUsers = databaseHelper.getTotalUsers();
        int totalApplications = databaseHelper.getTotalApplications();
        int accepted = databaseHelper.getAcceptedApplications();
        int rejected = databaseHelper.getRejectedApplications();

        tvTotalUsers.setText("Total Users : " + totalUsers);
        tvTotalApplications.setText("Total Applications : " + totalApplications);
        tvAccepted.setText("Accepted Applications : " + accepted);
        tvRejected.setText("Rejected Applications : " + rejected);
    }
}