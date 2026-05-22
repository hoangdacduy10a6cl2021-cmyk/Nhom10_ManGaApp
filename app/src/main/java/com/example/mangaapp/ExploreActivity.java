package com.example.mangaapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mangaapp.api.ApiService;
import com.example.mangaapp.api.MangaResponse;
import com.example.mangaapp.api.RetrofitClient;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ExploreActivity extends AppCompatActivity {

    EditText etSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explore);

        etSearch = findViewById(R.id.etSearch);

        // Bấm nút Search trên bàn phím
        etSearch.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH ||
                    (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER)) {
                String query = etSearch.getText().toString().trim();
                if (!query.isEmpty()) {
                    searchManga(query);
                }
                return true;
            }
            return false;
        });

        // Bottom nav
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavExplore);
        bottomNav.setSelectedItemId(R.id.nav_explore);
        bottomNav.setOnItemSelectedListener(item -> {

            if (item.getItemId() == R.id.nav_home) {
                startActivity(new Intent(this, MainActivity.class));
                finish();
                return true;
            }
            if (item.getItemId() == R.id.nav_explore) {
                return true;
            }
            if (item.getItemId() == R.id.nav_library) {
                startActivity(new Intent(this, LibraryActivity.class));
                return true;
            }
            if (item.getItemId() == R.id.nav_follow) {
                startActivity(new Intent(this, FollowActivity.class));
                return true;
            }
            if (item.getItemId() == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                return true;
            }
            return false;
        });
    }

    private void searchManga(String query) {
        ApiService api = RetrofitClient.getClient().create(ApiService.class);

        api.searchManga(query).enqueue(new Callback<MangaResponse>() {
            @Override
            public void onResponse(Call<MangaResponse> call, Response<MangaResponse> response) {
                if (response.body() == null || response.body().getData().isEmpty()) {
                    Toast.makeText(ExploreActivity.this,
                            "Không tìm thấy truyện: " + query,
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                String mangaId = response.body().getData().get(0).getId();

                Intent intent = new Intent(ExploreActivity.this, ChapterActivity.class);
                intent.putExtra("mangaTitle", query);
                intent.putExtra("mangaId",    mangaId);
                intent.putExtra("mangaCover", "");
                startActivity(intent);
            }

            @Override
            public void onFailure(Call<MangaResponse> call, Throwable t) {
                Toast.makeText(ExploreActivity.this,
                        "Lỗi kết nối: " + t.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}