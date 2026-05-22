package com.example.mangaapp;

public class Manga {

    int image;
    String title;
    String genre;
    String rating;
    String description;

    public Manga(
            int image,
            String title,
            String genre,
            String rating,
            String description
    ) {

        this.image = image;
        this.title = title;
        this.genre = genre;
        this.rating = rating;
        this.description = description;
    }

    public int getImage() {
        return image;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public String getRating() {
        return rating;
    }

    public String getDescription() {
        return description;
    }
}