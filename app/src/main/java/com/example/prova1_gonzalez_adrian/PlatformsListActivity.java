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

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONArray;

import java.util.ArrayList;
import java.util.List;

public class PlatformsListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private PlatformsAdapter adapter;
    private List<String> platformsList;
    private RequestQueue requestQueue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_platforms_list);

        recyclerView = findViewById(R.id.recycler_platforms);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        platformsList = new ArrayList<>();
        adapter = new PlatformsAdapter(this, platformsList);
        recyclerView.setAdapter(adapter);

        requestQueue = Volley.newRequestQueue(this);
        loadPlatforms();
    }

    private void loadPlatforms() {
        String url = "https://www.vidalibarraquer.net/android/EXAMEN/GAMES/platforms.json";

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                response -> parsePlatforms(response),
                error -> {
                    Log.e("PlatformsListActivity", "Error: " + error.toString());
                    Toast.makeText(this, "Error loading platforms: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                }
        );

        requestQueue.add(request);
    }

    private void parsePlatforms(JSONObject response) {
        try {
            JSONArray platformsArray = response.getJSONArray("games");
            
            for (int i = 0; i < platformsArray.length(); i++) {
                JSONObject platformObj = platformsArray.getJSONObject(i);
                String platformName = platformObj.optString("name", "");
                
                if (!platformName.isEmpty()) {
                    platformsList.add(platformName);
                    Log.d("PlatformsListActivity", "Added platform: " + platformName);
                }
            }
            adapter.notifyDataSetChanged();
            Log.d("PlatformsListActivity", "Total platforms loaded: " + platformsList.size());
        } catch (JSONException e) {
            Log.e("PlatformsListActivity", "Error parsing: " + e.getMessage());
            Toast.makeText(this, "Error parsing platforms: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
