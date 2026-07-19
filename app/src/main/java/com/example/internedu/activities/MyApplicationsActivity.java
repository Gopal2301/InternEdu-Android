package com.example.internedu.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.internedu.R;
import com.example.internedu.adapter.ApplicationAdapter;
import com.example.internedu.database.DatabaseHelper;
import com.example.internedu.models.Application;

import java.util.ArrayList;

public class MyApplicationsActivity extends AppCompatActivity {

    RecyclerView recyclerApplications;
    TextView tvNoData;

    ArrayList<Application> applicationList;
    ApplicationAdapter adapter;

    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_applications);

        recyclerApplications = findViewById(R.id.recyclerApplications);
        tvNoData = findViewById(R.id.tvNoData);

        databaseHelper = new DatabaseHelper(this);

        applicationList = databaseHelper.getAllApplications();

        if (applicationList.isEmpty()) {

            tvNoData.setVisibility(View.VISIBLE);
            recyclerApplications.setVisibility(View.GONE);

        } else {

            tvNoData.setVisibility(View.GONE);
            recyclerApplications.setVisibility(View.VISIBLE);

            adapter = new ApplicationAdapter(
                    MyApplicationsActivity.this,
                    applicationList
            );

            recyclerApplications.setLayoutManager(
                    new LinearLayoutManager(this)
            );

            recyclerApplications.setAdapter(adapter);
        }
    }
}