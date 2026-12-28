
package com.myapp.unlock;

import android.app.Activity;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {
    // Change these two
    static final String APP = "MyApp";
    static final List<String> KEYS =
        Arrays.asList("MYAPP-11111-AAAAA", "MYAPP-22222-BBBBB");

    static final int GREY = 0xFF9AA5B1;
    SharedPreferences prefs;
    LinearLayout page;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        prefs = getSharedPreferences("license", MODE_PRIVATE);
        if (prefs.contains("key")) showHome(); else showActivation();
    }

    void showActivation() {
        newPage();
        page.addView(text(APP + " Activation", 26, Color.WHITE, true));
        page.addView(text("Enter your license key and details to unlock.", 14, GREY, false));

        LinearLayout card = column(16);
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(0xFF1C2230);
        bg.setCornerRadius(dp(12));
        card.setBackground(bg);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.topMargin = dp(20);
        page.addView(card, lp);

        EditText key = field(card, "License key", "MYAPP-XXXXX-XXXXX");
        EditText name = field(card, "Username", "Username");
        EditText uid = field(card, "User ID", "User ID");
        TextView error = text("", 14, 0xFFFF7B72, false);
        card.addView(error);

        Button go = new Button(this);
        go.setText("Activate license");
        go.setTextColor(Color.WHITE);
        go.setBackgroundTintList(ColorStateList.valueOf(0xFF0F8B6D));
        card.addView(go);

        go.setOnClickListener(v -> {
            String k = key.getText().toString().trim().toUpperCase(Locale.ROOT);
            String n = name.getText().toString().trim();
            String u = uid.getText().toString().trim();
            if (k.isEmpty() || n.isEmpty() || u.isEmpty()) {
                error.setText("Fill in all three fields");
            } else if (!KEYS.contains(k)) {
                error.setText("License key is not valid");
            } else {
                prefs.edit().putString("key", k).putString("name", n)
                    .putString("uid", u).apply();
                showHome();
            }
        });
    }

    void showHome() {
        newPage();
        page.addView(text("Welcome, " + prefs.getString("name", ""), 24, Color.WHITE, true));
        page.addView(text("Your app's features go here.", 15, GREY, false));
    }

    void newPage() {
        page = column(20);
        ScrollView s = new ScrollView(this);
        s.setBackgroundColor(0xFF11151D);
        s.addView(page);
        setContentView(s);
    }

    LinearLayout column(int pad) {
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(LinearLayout.VERTICAL);
        c.setPadding(dp(pad), dp(pad), dp(pad), dp(pad));
        return c;
    }

    TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    EditText field(LinearLayout box, String label, String hint) {
        box.addView(text(label, 13, GREY, false));
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setSingleLine();
        box.addView(e);
        return e;
    }

    int dp(int v) {
        return Math.round(v * getResources().getDisplayMetrics().density);
    }
}
