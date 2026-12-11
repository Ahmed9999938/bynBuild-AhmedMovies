package com.ahmed.movies;

import android.net.Uri;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class TmdbClient {
    public interface SearchCallback {
        void onSuccess(List<Movie> movies);
        void onError(String message);
    }

    private final OkHttpClient client = new OkHttpClient();

    public void searchMovies(String query, SearchCallback callback) {
        if (BuildConfig.TMDB_API_KEY.equals("YOUR_TMDB_API_KEY_HERE")) {
            callback.onError("أضف مفتاح TMDB داخل app/build.gradle أولاً.");
            return;
        }

        String url = Uri.parse("https://api.themoviedb.org/3/search/movie")
                .buildUpon()
                .appendQueryParameter("api_key", BuildConfig.TMDB_API_KEY)
                .appendQueryParameter("query", query)
                .appendQueryParameter("include_adult", "false")
                .appendQueryParameter("language", "ar")
                .build().toString();

        Request request = new Request.Builder().url(url).get().build();
        client.newCall(request).enqueue(new Callback() {
            @Override public void onFailure(Call call, IOException e) {
                callback.onError("تعذر الاتصال: " + e.getMessage());
            }

            @Override public void onResponse(Call call, Response response) throws IOException {
                if (!response.isSuccessful() || response.body() == null) {
                    callback.onError("خطأ من خدمة الأفلام: HTTP " + response.code());
                    return;
                }
                try {
                    JsonObject root = JsonParser.parseString(response.body().string()).getAsJsonObject();
                    JsonArray results = root.getAsJsonArray("results");
                    List<Movie> movies = new ArrayList<>();
                    for (JsonElement element : results) {
                        JsonObject obj = element.getAsJsonObject();
                        movies.add(new Movie(
                                obj.has("id") ? obj.get("id").getAsInt() : 0,
                                getString(obj, "title"),
                                getString(obj, "overview"),
                                getString(obj, "poster_path"),
                                getString(obj, "release_date")
                        ));
                    }
                    callback.onSuccess(movies);
                } catch (Exception e) {
                    callback.onError("تعذر قراءة نتائج البحث.");
                }
            }
        });
    }

    private static String getString(JsonObject obj, String key) {
        return obj.has(key) && !obj.get(key).isJsonNull() ? obj.get(key).getAsString() : "";
    }
}
