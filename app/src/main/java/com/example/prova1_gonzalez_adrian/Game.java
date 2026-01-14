package com.example.prova1_gonzalez_adrian;

public class Game {
    public String name;
    public String slug;
    public String released;
    public String platform;
    public String genre;
    public String rating;

    public Game(String name, String slug, String released, String platform, String genre, String rating) {
        this.name = name;
        this.slug = slug;
        this.released = released;
        this.platform = platform;
        this.genre = genre;
        this.rating = rating;
    }

    public String getName() {
        return name;
    }

    public String getSlug() {
        return slug;
    }

    public String getReleased() {
        return released;
    }

    public String getPlatform() {
        return platform;
    }

    public String getGenre() {
        return genre;
    }

    public String getRating() {
        return rating;
    }
}
