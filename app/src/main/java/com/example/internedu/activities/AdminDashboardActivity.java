package com.example.internedu.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.internedu.R;
import com.example.internedu.database.DatabaseHelper;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class AdminDashboardActivity extends AppCompatActivity {

    // Cards
    MaterialCardView cardUsers;
    MaterialCardView cardApplications;
    MaterialCardView cardStatistics;

    // Logout Button
    MaterialButton btnLogout;

    // Dashboard Statistics
    TextView tvDashboardUsers;
    TextView tvDashboardApplications;
    TextView tvDashboardAccepted;
    TextView tvDashboardRejected;

    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        // Initialize Views
        cardUsers = findViewById(R.id.cardUsers);
        cardApplications = findViewById(R.id.cardApplications);
        cardStatistics = findViewById(R.id.cardStatistics);
        btnLogout = findViewById(R.id.btnLogout);

        // Statistics TextViews
        tvDashboardUsers = findViewById(R.id.tvDashboardUsers);
        tvDashboardApplications = findViewById(R.id.tvDashboardApplications);
        tvDashboardAccepted = findViewById(R.id.tvDashboardAccepted);
        tvDashboardRejected = findViewById(R.id.tvDashboardRejected);

        databaseHelper = new DatabaseHelper(this);

        // Load Statistics
        loadDashboardStatistics();

        // Manage Users
        cardUsers.setOnClickListener(v -> {
            Intent intent = new Intent(
                    AdminDashboardActivity.this,
                    ManageUsersActivity.class
            );
            startActivity(intent);
        });

        // Manage Applications
        cardApplications.setOnClickListener(v -> {
            Intent intent = new Intent(
                    AdminDashboardActivity.this,
                    ManageApplicationsActivity.class
            );
            startActivity(intent);
        });

        // Statistics
        cardStatistics.setOnClickListener(v -> {
            Intent intent = new Intent(
                    AdminDashboardActivity.this,
                    StatisticsActivity.class
            );
            startActivity(intent);
        });

        // Logout
        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(
                    AdminDashboardActivity.this,
                    AdminLoginActivity.class
            );
            startActivity(intent);
            finish();
        });
    }

    // Load Dashboard Statistics
    private void loadDashboardStatistics() {

        int totalUsers = databaseHelper.getTotalUsers();

        int totalApplications = databaseHelper.getTotalApplications();

        int accepted = databaseHelper.getAcceptedApplications();

        int rejected = databaseHelper.getRejectedApplications();

        tvDashboardUsers.setText("👤 Total Users : " + totalUsers);

        tvDashboardApplications.setText("📄 Total Applications : " + totalApplications);

        tvDashboardAccepted.setText("✅ Accepted : " + accepted);

        tvDashboardRejected.setText("❌ Rejected : " + rejected);
    }
}