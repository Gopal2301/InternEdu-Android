package com.example.internedu.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.internedu.R;
import com.example.internedu.adapter.InternshipAdapter;
import com.example.internedu.database.DatabaseHelper;
import com.example.internedu.models.Internship;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    EditText etSearch;
    Spinner spLocation;
    BottomNavigationView bottomNavigation;
    TextView tvWelcome;
    MaterialButton btnMyApplications;

    DatabaseHelper databaseHelper;

    ArrayList<Internship> internshipList;
    ArrayList<Internship> filteredList;

    InternshipAdapter adapter;

    String[] locations = {
            "All",
            "Bangalore",
            "Ahmedabad",
            "Pune",
            "Remote",
            "Mumbai"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Initialize Views
        recyclerView = findViewById(R.id.recyclerView);
        etSearch = findViewById(R.id.etSearch);
        spLocation = findViewById(R.id.spLocation);
        bottomNavigation = findViewById(R.id.bottomNavigation);
        tvWelcome = findViewById(R.id.tvWelcome);
        btnMyApplications = findViewById(R.id.btnMyApplications);

        // Database
        databaseHelper = new DatabaseHelper(this);

        // Session
        SharedPreferences preferences =
                getSharedPreferences("UserSession", MODE_PRIVATE);

        String email = preferences.getString("email", "");

        // Welcome User
        String userName = databaseHelper.getUserName(email);

        if (userName == null || userName.isEmpty()) {
            tvWelcome.setText("Welcome");
        } else {
            tvWelcome.setText("Welcome, " + userName);
        }

        // Internship List
        internshipList = new ArrayList<>();

        internshipList.add(new Internship("Android Developer", "Google", "Bangalore"));
        internshipList.add(new Internship("Web Developer", "Infosys", "Ahmedabad"));
        internshipList.add(new Internship("Java Intern", "TCS", "Pune"));
        internshipList.add(new Internship("UI/UX Designer", "Adobe", "Remote"));
        internshipList.add(new Internship("Data Analyst", "Accenture", "Mumbai"));

        filteredList = new ArrayList<>(internshipList);

        adapter = new InternshipAdapter(filteredList);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Spinner
        ArrayAdapter<String> spinnerAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_dropdown_item,
                        locations
                );

        spLocation.setAdapter(spinnerAdapter);

        // Search
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s,
                                          int start,
                                          int count,
                                          int after) {
            }

            @Override
            public void onTextChanged(CharSequence s,
                                      int start,
                                      int before,
                                      int count) {

                filterInternships(
                        s.toString(),
                        spLocation.getSelectedItem().toString()
                );
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        // Spinner Filter
        spLocation.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(AdapterView<?> parent,
                                               View view,
                                               int position,
                                               long id) {

                        filterInternships(
                                etSearch.getText().toString(),
                                locations[position]
                        );
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                });

        // My Applications Button
        btnMyApplications.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DashboardActivity.this,
                    MyApplicationsActivity.class
            );

            startActivity(intent);

        });

        // Bottom Navigation
        bottomNavigation.setOnItemSelectedListener(item -> {

            if (item.getItemId() == R.id.menu_home) {

                return true;

            } else if (item.getItemId() == R.id.menu_profile) {

                startActivity(new Intent(
                        DashboardActivity.this,
                        ProfileActivity.class));

                return true;

            } else if (item.getItemId() == R.id.menu_logout) {

                SharedPreferences.Editor editor =
                        preferences.edit();

                editor.clear();
                editor.apply();

                Intent intent = new Intent(
                        DashboardActivity.this,
                        LoginActivity.class);

                intent.setFlags(
                        Intent.FLAG_ACTIVITY_NEW_TASK
                                | Intent.FLAG_ACTIVITY_CLEAR_TASK);

                startActivity(intent);
                finish();

                return true;
            }

            return false;
        });
    }

    // Search + Location Filter
    private void filterInternships(String keyword,
                                   String location) {

        ArrayList<Internship> tempList = new ArrayList<>();

        for (Internship internship : internshipList) {

            boolean matchesTitle =
                    internship.getTitle()
                            .toLowerCase()
                            .contains(keyword.toLowerCase());

            boolean matchesLocation =
                    location.equals("All")
                            || internship.getLocation()
                            .equalsIgnoreCase(location);

            if (matchesTitle && matchesLocation) {
                tempList.add(internship);
            }
        }

        adapter = new InternshipAdapter(tempList);
        recyclerView.setAdapter(adapter);
    }
}