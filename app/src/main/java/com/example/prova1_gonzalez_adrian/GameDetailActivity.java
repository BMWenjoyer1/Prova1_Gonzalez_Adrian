package com.example.prova1_gonzalez_adrian;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.toolbox.ImageRequest;
import com.android.volley.toolbox.Volley;

public class GameDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game_detail);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String name = extras.getString("name");
            String slug = extras.getString("slug");
            String released = extras.getString("released");
            String rating = extras.getString("rating");
            String platform = extras.getString("platform");
            String genre = extras.getString("genre");

            TextView textName = findViewById(R.id.text_detail_name);
            TextView textSlug = findViewById(R.id.text_detail_slug);
            TextView textReleased = findViewById(R.id.text_detail_released);
            TextView textRating = findViewById(R.id.text_detail_rating);
            TextView textPlatform = findViewById(R.id.text_detail_platform);
            TextView textGenre = findViewById(R.id.text_detail_genre);
            ImageView imageView = findViewById(R.id.image_detail);

            textName.setText(name != null ? name : "");
            
            if (slug != null && !slug.isEmpty()) {
                textSlug.setText("Slug: " + slug);
            } else {
                textSlug.setText("");
            }
            
            if (released != null && !released.isEmpty()) {
                textReleased.setText("Fecha de salida: " + released);
            } else {
                textReleased.setText("");
            }
            
            if (rating != null && !rating.isEmpty()) {
                textRating.setText("Rating: " + rating);
            } else {
                textRating.setText("");
            }
            
            if (platform != null && !platform.isEmpty()) {
                textPlatform.setText("Plataforma: " + platform);
            } else {
                textPlatform.setText("");
            }
            
            if (genre != null && !genre.isEmpty()) {
                textGenre.setText("Género: " + genre);
            } else {
                textGenre.setText("");
            }

            if (slug != null && !slug.isEmpty()) {
                loadImage(slug, imageView);
            }
        }
    }

    private void loadImage(String slug, ImageView imageView) {
        String imageUrl = "https://www.vidalibarraquer.net/android/EXAMEN/GAMES/" + slug + ".jpg";

        ImageRequest request = new ImageRequest(imageUrl,
            response -> imageView.setImageBitmap(response),
            0, 0, ImageView.ScaleType.CENTER_INSIDE, Bitmap.Config.RGB_565,
            error -> {});

        Volley.newRequestQueue(this).add(request);
    }
}
