package com.ahmed.movies;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.List;

public class MainActivity extends Activity {
    private final TmdbClient tmdb = new TmdbClient();
    private LinearLayout results;
    private EditText searchBox;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(24), dp(20), dp(16));
        root.setBackgroundColor(Color.rgb(9, 9, 9));

        TextView brand = new TextView(this);
        brand.setText("AHMED MOVIES");
        brand.setTextColor(Color.WHITE);
        brand.setTextSize(26);
        brand.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        brand.setGravity(Gravity.CENTER);
        root.addView(brand, new LinearLayout.LayoutParams(-1, dp(54)));

        TextView subtitle = new TextView(this);
        subtitle.setText("اكتشف الأفلام ومصادر المشاهدة المجانية الرسمية");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(14);
        subtitle.setGravity(Gravity.CENTER);
        root.addView(subtitle, new LinearLayout.LayoutParams(-1, dp(34)));

        searchBox = new EditText(this);
        searchBox.setSingleLine(true);
        searchBox.setHint("اكتب اسم الفيلم...");
        searchBox.setHintTextColor(Color.GRAY);
        searchBox.setTextColor(Color.WHITE);
        searchBox.setPadding(dp(14), 0, dp(14), 0);
        searchBox.setBackgroundColor(Color.rgb(34, 34, 34));
        LinearLayout.LayoutParams searchParams = new LinearLayout.LayoutParams(-1, dp(52));
        searchParams.topMargin = dp(18);
        root.addView(searchBox, searchParams);

        Button searchButton = new Button(this);
        searchButton.setText("بحث عن فيلم");
        searchButton.setTextColor(Color.WHITE);
        searchButton.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(210, 20, 35)));
        LinearLayout.LayoutParams buttonParams = new LinearLayout.LayoutParams(-1, dp(48));
        buttonParams.topMargin = dp(10);
        root.addView(searchButton, buttonParams);

        ScrollView scroll = new ScrollView(this);
        results = new LinearLayout(this);
        results.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams resultParams = new LinearLayout.LayoutParams(-1, -2);
        resultParams.topMargin = dp(16);
        scroll.addView(results);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));

        TextView footer = new TextView(this);
        footer.setText("المشاهدة متاحة فقط من مصادر مجانية ومرخّصة");
        footer.setTextColor(Color.GRAY);
        footer.setTextSize(11);
        footer.setGravity(Gravity.CENTER);
        root.addView(footer, new LinearLayout.LayoutParams(-1, dp(30)));

        setContentView(root);
        searchButton.setOnClickListener(v -> search());
        searchBox.setOnEditorActionListener((v, actionId, event) -> {
            search();
            return true;
        });
    }

    private void search() {
        String query = searchBox.getText().toString().trim();
        if (query.isEmpty()) {
            Toast.makeText(this, "اكتب اسم الفيلم أولاً", Toast.LENGTH_SHORT).show();
            return;
        }
        results.removeAllViews();
        addMessage("جاري البحث...");
        tmdb.searchMovies(query, new TmdbClient.SearchCallback() {
            @Override public void onSuccess(List<Movie> movies) {
                runOnUiThread(() -> {
                    results.removeAllViews();
                    if (movies.isEmpty()) {
                        addMessage("ما حصلنا نتائج. جرّب اسماً آخر.");
                        return;
                    }
                    for (Movie movie : movies) addMovieCard(movie);
                });
            }
            @Override public void onError(String message) {
                runOnUiThread(() -> {
                    results.removeAllViews();
                    addMessage(message);
                });
            }
        });
    }

    private void addMovieCard(Movie movie) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(14), dp(12), dp(14), dp(12));
        card.setBackgroundColor(Color.rgb(29, 29, 29));
        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(-1, -2);
        cp.bottomMargin = dp(10);
        results.addView(card, cp);

        TextView title = new TextView(this);
        title.setText(movie.title + (movie.releaseDate.isEmpty() ? "" : "  •  " + movie.releaseDate));
        title.setTextColor(Color.WHITE);
        title.setTextSize(17);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        card.addView(title);

        TextView overview = new TextView(this);
        overview.setText(movie.overview.isEmpty() ? "لا يوجد وصف متاح." : movie.overview);
        overview.setTextColor(Color.LTGRAY);
        overview.setTextSize(13);
        overview.setMaxLines(4);
        LinearLayout.LayoutParams op = new LinearLayout.LayoutParams(-1, -2);
        op.topMargin = dp(7);
        card.addView(overview, op);

        Button play = new Button(this);
        play.setText("مصادر المشاهدة");
        play.setOnClickListener(v -> {
            Intent intent = new Intent(this, SourcesActivity.class);
            intent.putExtra("movie_title", movie.title);
            intent.putExtra("movie_id", movie.id);
            startActivity(intent);
        });
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(-1, dp(44));
        bp.topMargin = dp(8);
        card.addView(play, bp);
    }

    private void addMessage(String message) {
        TextView text = new TextView(this);
        text.setText(message);
        text.setTextColor(Color.LTGRAY);
        text.setTextSize(14);
        text.setPadding(dp(8), dp(18), dp(8), dp(18));
        results.addView(text);
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }
}
