package com.example.prova1_gonzalez_adrian;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Button;
import android.widget.Toast;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatActivity;
import androidx.preference.PreferenceManager;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class SettingsActivity extends AppCompatActivity {

    private Spinner spinnerGames;
    private List<String> gameNames;
    private List<String> gameSlugs;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        spinnerGames = findViewById(R.id.spinner_games);
        Button btnSave = findViewById(R.id.btn_save);
        
        prefs = PreferenceManager.getDefaultSharedPreferences(this);
        
        gameNames = new ArrayList<>();
        gameSlugs = new ArrayList<>();

        loadGames();

        btnSave.setOnClickListener(v -> {
            int position = spinnerGames.getSelectedItemPosition();
            if (position >= 0 && position < gameSlugs.size()) {
                String selectedSlug = gameSlugs.get(position);
                prefs.edit().putString("favorite_game", selectedSlug).apply();
                Toast.makeText(this, "Joc favorit guardado", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }

    private void loadGames() {
        String url = "https://www.vidalibarraquer.net/android/EXAMEN/GAMES/games.json";

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
            response -> {
                try {
                    JSONArray gamesArray = response.getJSONArray("games");
                    for (int i = 0; i < gamesArray.length(); i++) {
                        JSONObject gameObj = gamesArray.getJSONObject(i);
                        String name = gameObj.getString("name");
                        String slug = gameObj.getString("slug");
                        gameNames.add(name);
                        gameSlugs.add(slug);
                    }
                    
                    ArrayAdapter<String> adapter = new ArrayAdapter<>(
                        SettingsActivity.this,
                        android.R.layout.simple_spinner_item,
                        gameNames
                    );
                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    spinnerGames.setAdapter(adapter);
                    
                    // Seleccionar el juego favorito actual si existe
                    String currentFavorite = prefs.getString("favorite_game", "");
                    if (!currentFavorite.isEmpty()) {
                        int index = gameSlugs.indexOf(currentFavorite);
                        if (index >= 0) {
                            spinnerGames.setSelection(index);
                        }
                    }
                } catch (JSONException e) {
                    Toast.makeText(this, "Error loading games: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            },
            error -> Toast.makeText(this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show()
        );

        Volley.newRequestQueue(this).add(request);
    }
}
