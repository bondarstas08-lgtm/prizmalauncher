package com.prizma.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.widget.TextView;
import android.widget.LinearLayout;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(17);
        layout.setPadding(24, 24, 24, 24);
        layout.setBackgroundColor(Color.rgb(24, 12, 42));

        TextView title = new TextView(this);
        title.setText("PRIZMA LAUNCHER");
        title.setTextSize(28);
        title.setTextColor(Color.WHITE);
        layout.addView(title);

        TextView info = new TextView(this);
        info.setText("Minecraft Java Launcher\nВерсія 1.0");
        info.setTextSize(18);
        info.setTextColor(Color.LTGRAY);
        layout.addView(info);

        setContentView(layout);
    }
}
