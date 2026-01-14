package com.example.prova1_gonzalez_adrian;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.preference.PreferenceManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class GamesAdapter extends RecyclerView.Adapter<GamesAdapter.GameViewHolder> {

    private Context context;
    private List<Game> games;

    public GamesAdapter(Context context, List<Game> games) {
        this.context = context;
        this.games = games;
    }

    @Override
    public GameViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_game, parent, false);
        return new GameViewHolder(view);
    }

    @Override
    public void onBindViewHolder(GameViewHolder holder, int position) {
        Game game = games.get(position);
        
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(context);
        String favoriteGameId = prefs.getString("favorite_game", "");
        
        String gameDisplay = game.name;
        if (!favoriteGameId.isEmpty() && favoriteGameId.equals(game.slug)) {
            gameDisplay = "⭐ " + game.name;
        }
        
        holder.textView.setText(gameDisplay);
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, GameDetailActivity.class);
            intent.putExtra("name", game.name);
            intent.putExtra("slug", game.slug);
            intent.putExtra("released", game.released);
            intent.putExtra("rating", game.rating);
            intent.putExtra("platform", game.platform);
            intent.putExtra("genre", game.genre);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return games.size();
    }

    static class GameViewHolder extends RecyclerView.ViewHolder {
        TextView textView;

        GameViewHolder(View itemView) {
            super(itemView);
            textView = itemView.findViewById(R.id.text_game_name);
        }
    }
}
