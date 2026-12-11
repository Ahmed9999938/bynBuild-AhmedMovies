package com.ahmed.movies;

public class Movie {
    public final int id;
    public final String title;
    public final String overview;
    public final String posterPath;
    public final String releaseDate;

    public Movie(int id, String title, String overview, String posterPath, String releaseDate) {
        this.id = id;
        this.title = title;
        this.overview = overview;
        this.posterPath = posterPath;
        this.releaseDate = releaseDate;
    }

    public String posterUrl() {
        return posterPath == null || posterPath.isEmpty()
                ? null : "https://image.tmdb.org/t/p/w500" + posterPath;
    }
}
