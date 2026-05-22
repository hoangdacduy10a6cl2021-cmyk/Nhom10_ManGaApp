package com.example.mangaapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mangaapp.adapter.FollowAdapter;
import com.example.mangaapp.api.ApiService;
import com.example.mangaapp.api.ChapterResponse;
import com.example.mangaapp.api.MangaResponse;
import com.example.mangaapp.api.RetrofitClient;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FollowActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private FollowAdapter adapter;
    private List<FollowItem> followList;
    private TextView tvLoading;

    // 5 truyện cố định với drawable tương ứng
    private static final Object[][] MANGA_DATA = {
            {"Solo Leveling",  R.drawable.solo},
            {"One Piece",      R.drawable.onepice},
            {"Naruto",         R.drawable.naruto},
            {"Jujutsu Kaisen", R.drawable.jujutsu},
            {"Demon Slayer",   R.drawable.kimetsu},
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_follow);

        recyclerView = findViewById(R.id.recyclerFollow);
        tvLoading    = findViewById(R.id.tvLoading);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        followList = new ArrayList<>();
        adapter = new FollowAdapter(this, followList);
        recyclerView.setAdapter(adapter);

        setupBottomNav();
        fetchAllManga();
    }

    private void fetchAllManga() {
        tvLoading.setVisibility(View.VISIBLE);
        ApiService api = RetrofitClient.getClient().create(ApiService.class);

        // Đếm số API đã xong để biết khi nào ẩn loading
        final int[] doneCount = {0};
        final int total = MANGA_DATA.length;

        for (Object[] data : MANGA_DATA) {
            String title  = (String) data[0];
            int    resId  = (int)    data[1];

            // Bước 1: tìm mangaId theo title
            api.searchManga(title).enqueue(new Callback<MangaResponse>() {
                @Override
                public void onResponse(Call<MangaResponse> call, Response<MangaResponse> response) {
                    if (response.body() == null
                            || response.body().getData() == null
                            || response.body().getData().isEmpty()) {
                        addFallback(title, resId, doneCount, total);
                        return;
                    }

                    String mangaId = response.body().getData().get(0).getId();

                    // Bước 2: lấy danh sách chapter → lấy chapter mới nhất
                    api.getChapters(mangaId).enqueue(new Callback<ChapterResponse>() {
                        @Override
                        public void onResponse(Call<ChapterResponse> call2, Response<ChapterResponse> res2) {
                            int latestChap = 0;
                            if (res2.body() != null && !res2.body().getData().isEmpty()) {
                                latestChap = res2.body().getData().size();
                            }

                            FollowItem item = new FollowItem(title, resId, latestChap, System.currentTimeMillis());
                            runOnUiThread(() -> {
                                followList.add(item);
                                adapter.notifyDataSetChanged();
                            });

                            checkDone(doneCount, total);
                        }

                        @Override
                        public void onFailure(Call<ChapterResponse> call2, Throwable t) {
                            addFallback(title, resId, doneCount, total);
                        }
                    });
                }

                @Override
                public void onFailure(Call<MangaResponse> call, Throwable t) {
                    addFallback(title, resId, doneCount, total);
                }
            });
        }
    }

    private void addFallback(String title, int resId, int[] doneCount, int total) {
        FollowItem item = new FollowItem(title, resId, 0, System.currentTimeMillis());
        runOnUiThread(() -> {
            followList.add(item);
            adapter.notifyDataSetChanged();
        });
        checkDone(doneCount, total);
    }

    private void checkDone(int[] doneCount, int total) {
        doneCount[0]++;
        if (doneCount[0] >= total) {
            runOnUiThread(() -> tvLoading.setVisibility(View.GONE));
        }
    }

    private void setupBottomNav() {
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavFollow);
        bottomNav.setSelectedItemId(R.id.nav_follow);

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                startActivity(new Intent(this, MainActivity.class));
                finish(); return true;
            } else if (id == R.id.nav_explore) {
                startActivity(new Intent(this, ExploreActivity.class));
                finish(); return true;
            } else if (id == R.id.nav_library) {
                startActivity(new Intent(this, LibraryActivity.class));
                finish(); return true;
            } else if (id == R.id.nav_follow) {
                return true;
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                finish(); return true;
            }
            return false;
        });
    }
}