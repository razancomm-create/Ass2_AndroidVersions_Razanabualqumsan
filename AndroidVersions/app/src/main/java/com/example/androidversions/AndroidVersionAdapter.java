package com.example.androidversions;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AndroidVersionAdapter extends RecyclerView.Adapter<AndroidVersionAdapter.VersionViewHolder> {

    private List<AndroidVersion> versionList;

    public AndroidVersionAdapter(List<AndroidVersion> versionList) {
        this.versionList = versionList;
    }

    @NonNull
    @Override
    public VersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_android_version, parent, false);
        return new VersionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VersionViewHolder holder, int position) {
        AndroidVersion version = versionList.get(position);

        holder.imageView.setImageResource(version.imageResId);
        holder.codeNameText.setText(version.codeName);
        holder.versionText.setText(version.version);

        holder.itemView.setOnClickListener(v ->
                Toast.makeText(v.getContext(),
                        "You selected: " + version.codeName + " (" + version.version + ")",
                        Toast.LENGTH_SHORT).show()
        );

        if (position % 2 == 0) {
            holder.itemView.setBackgroundColor(0xFFF5F5F5);
        } else {
            holder.itemView.setBackgroundColor(0xFFFFFFFF);
        }
    }

    @Override
    public int getItemCount() {
        return versionList.size();
    }

    public static class VersionViewHolder extends RecyclerView.ViewHolder {

        ImageView imageView;
        TextView codeNameText, versionText;

        public VersionViewHolder(@NonNull View itemView) {
            super(itemView);

            imageView = itemView.findViewById(R.id.versionImage);
            codeNameText = itemView.findViewById(R.id.codeName);
            versionText = itemView.findViewById(R.id.versionNumber);
        }
    }
}