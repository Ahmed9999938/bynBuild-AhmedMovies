package com.ahmed.movies;

/**
 * A playable stream must be supplied by a provider that has the right to distribute it
 * and permits playback inside third-party apps. Do not put scraped/pirated links here.
 */
public class StreamSource {
    public final String name;
    public final String url;
    public final String mimeType;

    public StreamSource(String name, String url, String mimeType) {
        this.name = name;
        this.url = url;
        this.mimeType = mimeType;
    }
}
