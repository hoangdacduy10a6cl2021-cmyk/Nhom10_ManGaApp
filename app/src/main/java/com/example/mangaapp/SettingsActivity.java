package com.example.mangaapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class SettingsActivity extends AppCompatActivity {

    TextView btnBack;
    Switch switchDarkMode, switchNotification, switchAutoPlay;
    TextView txtLanguageValue;
    CardView cardLanguage;
    CardView btnBackBottom; // ← THÊM MỚI
    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        preferences = getSharedPreferences("SETTINGS_FILE", MODE_PRIVATE);

        btnBack            = findViewById(R.id.btnBack);
        switchDarkMode     = findViewById(R.id.switchDarkMode);
        switchNotification = findViewById(R.id.switchNotification);
        switchAutoPlay     = findViewById(R.id.switchAutoPlay);
        txtLanguageValue   = findViewById(R.id.txtLanguageValue);
        cardLanguage       = findViewById(R.id.cardLanguage);
        btnBackBottom      = findViewById(R.id.btnBackBottom); // ← THÊM MỚI

        // Load trạng thái đã lưu
        if (switchDarkMode != null)
            switchDarkMode.setChecked(preferences.getBoolean("darkMode", true));
        if (switchNotification != null)
            switchNotification.setChecked(preferences.getBoolean("notification", true));
        if (switchAutoPlay != null)
            switchAutoPlay.setChecked(preferences.getBoolean("autoPlay", false));
        if (txtLanguageValue != null)
            txtLanguageValue.setText(preferences.getString("language", "Tiếng Việt"));

        // Nút back (trên)
        if (btnBack != null) {
            btnBack.setClickable(true);
            btnBack.setFocusable(true);
            btnBack.setOnClickListener(v -> onBackPressed());
        }

        // Nút back (dưới) ← THÊM MỚI
        if (btnBackBottom != null) {
            btnBackBottom.setOnClickListener(v -> onBackPressed());
        }

        if (switchDarkMode != null) {
            switchDarkMode.setOnCheckedChangeListener((btn, isChecked) -> {
                preferences.edit().putBoolean("darkMode", isChecked).apply();
                Toast.makeText(this, isChecked ? "Đã bật Dark mode" : "Đã tắt Dark mode", Toast.LENGTH_SHORT).show();
            });
        }

        if (switchNotification != null) {
            switchNotification.setOnCheckedChangeListener((btn, isChecked) -> {
                preferences.edit().putBoolean("notification", isChecked).apply();
                Toast.makeText(this, isChecked ? "Đã bật thông báo" : "Đã tắt thông báo", Toast.LENGTH_SHORT).show();
            });
        }

        if (switchAutoPlay != null) {
            switchAutoPlay.setOnCheckedChangeListener((btn, isChecked) -> {
                preferences.edit().putBoolean("autoPlay", isChecked).apply();
            });
        }

        if (cardLanguage != null) {
            cardLanguage.setOnClickListener(v -> {
                String current = preferences.getString("language", "Tiếng Việt");
                String next = current.equals("Tiếng Việt") ? "English" : "Tiếng Việt";
                preferences.edit().putString("language", next).apply();
                if (txtLanguageValue != null)
                    txtLanguageValue.setText(next);
                Toast.makeText(this, "Ngôn ngữ: " + next, Toast.LENGTH_SHORT).show();
            });
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
}