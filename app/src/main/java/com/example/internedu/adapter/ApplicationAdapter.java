package com.example.internedu.adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.internedu.R;
import com.example.internedu.activities.ApplicationDetailsActivity;
import com.example.internedu.database.DatabaseHelper;
import com.example.internedu.models.Application;

import java.util.List;

public class ApplicationAdapter extends RecyclerView.Adapter<ApplicationAdapter.ViewHolder> {

    private Context context;
    private List<Application> applicationList;
    private DatabaseHelper databaseHelper;

    public ApplicationAdapter(Context context, List<Application> applicationList) {
        this.context = context;
        this.applicationList = applicationList;
        this.databaseHelper = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_application, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Application application = applicationList.get(position);

        holder.tvJobTitle.setText(application.getJobTitle());
        holder.tvCompany.setText(application.getCompany());
        holder.tvLocation.setText(application.getLocation());
        holder.tvApplicant.setText(application.getApplicantName());
        holder.tvEmail.setText(application.getApplicantEmail());
        holder.tvMobile.setText(application.getApplicantMobile());
        holder.tvStatus.setText("Status : " + application.getStatus());

        // Open Details Screen
        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(context, ApplicationDetailsActivity.class);

            intent.putExtra("title", application.getJobTitle());
            intent.putExtra("company", application.getCompany());
            intent.putExtra("location", application.getLocation());
            intent.putExtra("applicant", application.getApplicantName());
            intent.putExtra("email", application.getApplicantEmail());
            intent.putExtra("mobile", application.getApplicantMobile());
            intent.putExtra("status", application.getStatus());

            context.startActivity(intent);

        });

        // Long Press Action
        holder.itemView.setOnLongClickListener(v -> {

            String[] options = {
                    "Accept",
                    "Reject",
                    "Delete"
            };

            AlertDialog.Builder builder = new AlertDialog.Builder(context);

            builder.setTitle("Select Action");

            builder.setItems(options, (dialog, which) -> {

                if (which == 0) {

                    boolean success = databaseHelper.updateApplicationStatus(
                            application.getId(),
                            "Accepted"
                    );

                    if (success) {
                        application.setStatus("Accepted");
                        notifyItemChanged(holder.getAdapterPosition());
                    }

                } else if (which == 1) {

                    boolean success = databaseHelper.updateApplicationStatus(
                            application.getId(),
                            "Rejected"
                    );

                    if (success) {
                        application.setStatus("Rejected");
                        notifyItemChanged(holder.getAdapterPosition());
                    }

                } else {

                    boolean success = databaseHelper.deleteApplication(
                            application.getId()
                    );

                    if (success) {

                        int currentPosition = holder.getAdapterPosition();

                        applicationList.remove(currentPosition);

                        notifyItemRemoved(currentPosition);
                        notifyItemRangeChanged(currentPosition, applicationList.size());
                    }
                }

            });

            builder.show();

            return true;
        });
    }

    @Override
    public int getItemCount() {
        return applicationList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvJobTitle;
        TextView tvCompany;
        TextView tvLocation;
        TextView tvApplicant;
        TextView tvEmail;
        TextView tvMobile;
        TextView tvStatus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvJobTitle = itemView.findViewById(R.id.tvJobTitle);
            tvCompany = itemView.findViewById(R.id.tvCompany);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            tvApplicant = itemView.findViewById(R.id.tvApplicant);
            tvEmail = itemView.findViewById(R.id.tvEmail);
            tvMobile = itemView.findViewById(R.id.tvMobile);
            tvStatus = itemView.findViewById(R.id.tvStatus);
        }
    }
    public void filterList(List<Application> filteredList) {

        this.applicationList = filteredList;

        notifyDataSetChanged();
    }
}