package com.example.internedu.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.internedu.R;
import com.example.internedu.activities.InternshipDetailActivity;
import com.example.internedu.models.Internship;

import java.util.List;

public class InternshipAdapter extends RecyclerView.Adapter<InternshipAdapter.ViewHolder> {

    private List<Internship> internshipList;

    public InternshipAdapter(List<Internship> internshipList) {
        this.internshipList = internshipList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_internship, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Internship internship = internshipList.get(position);

        holder.tvTitle.setText(internship.getTitle());
        holder.tvCompany.setText(internship.getCompany());
        holder.tvLocation.setText(internship.getLocation());

        // Open Internship Detail Screen on Card Click
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(v.getContext(), InternshipDetailActivity.class);

                intent.putExtra("title", internship.getTitle());
                intent.putExtra("company", internship.getCompany());
                intent.putExtra("location", internship.getLocation());

                v.getContext().startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return internshipList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvTitle;
        TextView tvCompany;
        TextView tvLocation;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvCompany = itemView.findViewById(R.id.tvCompany);
            tvLocation = itemView.findViewById(R.id.tvLocation);
        }
    }
}