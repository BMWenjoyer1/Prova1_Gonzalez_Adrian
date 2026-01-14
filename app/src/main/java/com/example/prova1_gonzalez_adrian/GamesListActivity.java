package com.example.prova1_gonzalez_adrian;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class GamesListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private GamesAdapter adapter;
    private List<Game> gamesList;
    private RequestQueue requestQueue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_games_list);

        recyclerView = findViewById(R.id.recycler_games);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        gamesList = new ArrayList<>();
        adapter = new GamesAdapter(this, gamesList);
        recyclerView.setAdapter(adapter);

        requestQueue = Volley.newRequestQueue(this);
        loadGames();
    }

    private void loadGames() {
        String url = "https://www.vidalibarraquer.net/android/EXAMEN/GAMES/games.json";

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                response -> parseGames(response),
                error -> {
                    Log.e("GamesListActivity", "Error: " + error.toString());
                    Toast.makeText(this, "Error loading games: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                }
        );

        requestQueue.add(request);
    }

    private void parseGames(JSONObject response) {
        try {
            JSONArray gamesArray = response.getJSONArray("games");
            
            for (int i = 0; i < gamesArray.length(); i++) {
                JSONObject gameObj = gamesArray.getJSONObject(i);
                
                String name = gameObj.optString("name", "");
                String slug = gameObj.optString("slug", "");
                String released = gameObj.optString("released", "");
                String platform = gameObj.optString("platform", "");
                String genre = gameObj.optString("genre", "");
                double rating = gameObj.optDouble("rating", 0.0);

                if (!name.isEmpty() && !slug.isEmpty()) {
                    Game game = new Game(name, slug, released, platform, genre, String.valueOf(rating));
                    gamesList.add(game);
                    Log.d("GamesListActivity", "Added game: " + name);
                }
            }
            adapter.notifyDataSetChanged();
            Log.d("GamesListActivity", "Total games loaded: " + gamesList.size());
        } catch (JSONException e) {
            Log.e("GamesListActivity", "Error parsing: " + e.getMessage());
            Toast.makeText(this, "Error parsing games: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
