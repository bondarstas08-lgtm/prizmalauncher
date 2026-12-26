package com.prizma.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

public class MainActivity extends Activity {

    LinearLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showHome();
    }

    void showHome() {
        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(25, 30, 25, 30);
        layout.setBackgroundColor(Color.rgb(20, 8, 38));

        TextView title = new TextView(this);
        title.setText("PRIZMA");
        title.setTextSize(38);
        title.setTextColor(Color.WHITE);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("MINECRAFT JAVA LAUNCHER");
        subtitle.setTextColor(Color.rgb(190, 140, 255));
        subtitle.setTextSize(14);
        subtitle.setGravity(Gravity.CENTER);
        layout.addView(subtitle);

        addButton("ГРАТИ");
        addButton("ВЕРСІЇ");
        addButton("НАЛАШТУВАННЯ");
        addButton("ОПТИМІЗАЦІЯ");

        setContentView(layout);
    }

    void addButton(String text) {
        Button button = new Button(this);
        button.setText(text);
        button.setTextColor(Color.WHITE);
        button.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(
                Color.rgb(105, 45, 180)
            )
        );

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                -1, 60
            );
        params.setMargins(0, 12, 0, 0);
        layout.addView(button, params);
    }
}
