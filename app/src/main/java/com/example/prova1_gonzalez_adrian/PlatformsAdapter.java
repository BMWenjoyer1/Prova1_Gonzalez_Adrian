package com.example.prova1_gonzalez_adrian;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PlatformsAdapter extends RecyclerView.Adapter<PlatformsAdapter.PlatformViewHolder> {

    private Context context;
    private List<String> platforms;

    public PlatformsAdapter(Context context, List<String> platforms) {
        this.context = context;
        this.platforms = platforms;
    }

    @Override
    public PlatformViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_platform, parent, false);
        return new PlatformViewHolder(view);
    }

    @Override
    public void onBindViewHolder(PlatformViewHolder holder, int position) {
        String platform = platforms.get(position);
        holder.textView.setText(platform);
    }

    @Override
    public int getItemCount() {
        return platforms.size();
    }

    static class PlatformViewHolder extends RecyclerView.ViewHolder {
        TextView textView;

        PlatformViewHolder(View itemView) {
            super(itemView);
            textView = itemView.findViewById(R.id.text_platform_name);
        }
    }
}
