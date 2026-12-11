package com.ahmed.movies;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

/**
 * Provider integration point.
 *
 * This starter intentionally does not scrape streaming websites or invent stream URLs.
 * Add a provider here only when it has an official API/feed and explicitly permits
 * playback in third-party apps. Then pass its authorized HLS/DASH/MP4 URL to PlayerActivity.
 */
public class SourcesActivity extends Activity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String title = getIntent().getStringExtra("movie_title");

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24, 30, 24, 24);
        root.setGravity(Gravity.CENTER);
        root.setBackgroundColor(Color.rgb(9, 9, 9));

        TextView heading = new TextView(this);
        heading.setText(title == null ? "مصادر المشاهدة" : title);
        heading.setTextColor(Color.WHITE);
        heading.setTextSize(22);
        heading.setGravity(Gravity.CENTER);
        root.addView(heading);

        TextView info = new TextView(this);
        info.setText("لم يتم ربط مزوّد بث مجاني رسمي بعد. نتائج TMDB تعرض معلومات الفيلم فقط، ولا توفر رابط مشاهدة.\\n\\nأضف مزوّداً مرخّصاً يدعم التشغيل داخل التطبيقات، وبعدها سيظهر زر التشغيل هنا.");
        info.setTextColor(Color.LTGRAY);
        info.setTextSize(15);
        info.setGravity(Gravity.CENTER);
        info.setPadding(0, 24, 0, 24);
        root.addView(info);

        TextView note = new TextView(this);
        note.setText("مكان ربط مزوّد البث: SourcesActivity.java");
        note.setTextColor(Color.rgb(230, 60, 70));
        note.setGravity(Gravity.CENTER);
        root.addView(note);

        setContentView(root);
    }
}
