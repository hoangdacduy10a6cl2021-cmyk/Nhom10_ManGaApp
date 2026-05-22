package com.example.mangaapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class ProfileActivity extends AppCompatActivity {

    BottomNavigationView bottomNav;
    TextView txtName, txtEmail;
    CardView cardLogout, cardAccount, cardHistory, cardFavorite, cardSettings;
    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        bottomNav    = findViewById(R.id.bottomNavProfile);
        txtName      = findViewById(R.id.txtName);
        txtEmail     = findViewById(R.id.txtEmail);
        cardLogout   = findViewById(R.id.cardLogout);
        cardAccount  = findViewById(R.id.cardAccount);
        cardHistory  = findViewById(R.id.cardHistory);
        cardFavorite = findViewById(R.id.cardFavorite);
        cardSettings = findViewById(R.id.cardSettings);

        preferences = getSharedPreferences("USER_FILE", MODE_PRIVATE);

        txtName.setText(preferences.getString("name", "Người dùng"));
        txtEmail.setText(preferences.getString("email", "email@gmail.com"));

        // --- Tài khoản ---
        cardAccount.setOnClickListener(v -> {
            startActivity(new Intent(this, AccountActivity.class));
        });

        // --- Lịch sử đọc → mở LibraryActivity tab Lịch sử (index 2) ---
        cardHistory.setOnClickListener(v -> {
            Intent intent = new Intent(this, LibraryActivity.class);
            intent.putExtra("openTab", 2);
            startActivity(intent);
        });

        // --- Yêu thích → mở LibraryActivity tab Đã lưu (index 1) ---
        cardFavorite.setOnClickListener(v -> {
            Intent intent = new Intent(this, LibraryActivity.class);
            intent.putExtra("openTab", 1);
            startActivity(intent);
        });

        // --- Cài đặt ---
        cardSettings.setOnClickListener(v -> {
            startActivity(new Intent(this, SettingsActivity.class));
        });

        // --- Đăng xuất ---
        cardLogout.setOnClickListener(v -> {
            preferences.edit().putBoolean("isLogin", false).apply();
            Toast.makeText(this, "Đăng xuất thành công", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });

        setupBottomNav();
    }

    private void setupBottomNav() {
        bottomNav.setSelectedItemId(R.id.nav_profile);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                startActivity(new Intent(this, MainActivity.class)); finish(); return true;
            } else if (id == R.id.nav_explore) {
                startActivity(new Intent(this, ExploreActivity.class)); finish(); return true;
            } else if (id == R.id.nav_library) {
                startActivity(new Intent(this, LibraryActivity.class)); finish(); return true;
            } else if (id == R.id.nav_follow) {
                startActivity(new Intent(this, FollowActivity.class)); finish(); return true;
            } else if (id == R.id.nav_profile) {
                return true;
            }
            return false;
        });
    }
}