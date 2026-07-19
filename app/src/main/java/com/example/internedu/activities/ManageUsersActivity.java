package com.example.internedu.activities;

import android.os.Bundle;
import android.widget.SearchView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.internedu.R;
import com.example.internedu.adapter.UserAdapter;
import com.example.internedu.database.DatabaseHelper;
import com.example.internedu.models.User;

import java.util.ArrayList;

public class ManageUsersActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    SearchView searchUsers;

    UserAdapter adapter;

    ArrayList<User> userList;

    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_users);

        recyclerView = findViewById(R.id.recyclerUsers);
        searchUsers = findViewById(R.id.searchUsers);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        databaseHelper = new DatabaseHelper(this);

        userList = databaseHelper.getAllUsers();

        adapter = new UserAdapter(this, userList);

        recyclerView.setAdapter(adapter);

        // Search User
        searchUsers.setOnQueryTextListener(new SearchView.OnQueryTextListener() {

            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {

                filter(newText);

                return true;
            }
        });
    }

    private void filter(String text) {

        ArrayList<User> filteredList = new ArrayList<>();

        for (User user : userList) {

            if (user.getName().toLowerCase().contains(text.toLowerCase())
                    || user.getEmail().toLowerCase().contains(text.toLowerCase())) {

                filteredList.add(user);
            }
        }

        adapter.filterList(filteredList);
    }
}