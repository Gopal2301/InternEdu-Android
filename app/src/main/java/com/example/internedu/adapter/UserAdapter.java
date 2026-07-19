package com.example.internedu.adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.internedu.R;
import com.example.internedu.database.DatabaseHelper;
import com.example.internedu.models.User;

import java.util.List;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

    private Context context;
    private List<User> userList;
    private DatabaseHelper databaseHelper;

    public UserAdapter(Context context, List<User> userList) {

        this.context = context;
        this.userList = userList;
        this.databaseHelper = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_user, parent, false);

        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {

        User user = userList.get(position);

        holder.tvName.setText(user.getName());
        holder.tvEmail.setText(user.getEmail());

        // Long Press -> Delete User
        holder.itemView.setOnLongClickListener(v -> {

            AlertDialog.Builder builder = new AlertDialog.Builder(context);

            builder.setTitle("Delete User");
            builder.setMessage("Do you want to delete this user?");

            builder.setPositiveButton("Delete", (dialog, which) -> {

                boolean success = databaseHelper.deleteUser(user.getId());

                if (success) {

                    int currentPosition = holder.getAdapterPosition();

                    if (currentPosition != RecyclerView.NO_POSITION) {

                        userList.remove(currentPosition);

                        notifyItemRemoved(currentPosition);
                        notifyItemRangeChanged(currentPosition, userList.size());
                    }
                }

            });

            builder.setNegativeButton("Cancel", null);

            builder.show();

            return true;
        });
    }

    @Override
    public int getItemCount() {
        return userList.size();
    }

    public static class UserViewHolder extends RecyclerView.ViewHolder {

        TextView tvName;
        TextView tvEmail;

        public UserViewHolder(@NonNull View itemView) {
            super(itemView);

            tvName = itemView.findViewById(R.id.tvName);
            tvEmail = itemView.findViewById(R.id.tvEmail);
        }
    }
    public void filterList(List<User> filteredList) {

        userList = filteredList;

        notifyDataSetChanged();

    }

}