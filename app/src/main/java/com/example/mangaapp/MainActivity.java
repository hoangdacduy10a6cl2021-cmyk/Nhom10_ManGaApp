package com.example.mangaapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mangaapp.adapter.MangaAdapter;
import com.example.mangaapp.api.ApiService;
import com.example.mangaapp.api.MangaResponse;
import com.example.mangaapp.api.RetrofitClient;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerManga;
    ArrayList<Manga> mangaList;
    ArrayList<Manga> filteredList;
    MangaAdapter adapter;
    BottomNavigationView bottomNav;
    SearchView searchView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ View
        recyclerManga =
                findViewById(R.id.recyclerManga);

        searchView =
                findViewById(R.id.searchView);

        bottomNav =
                findViewById(R.id.bottomNav);

        // RecyclerView
        mangaList = new ArrayList<>();

        adapter =
                new MangaAdapter(
                        mangaList
                );

        recyclerManga.setLayoutManager(
                new LinearLayoutManager(this)
        );

        recyclerManga.setAdapter(
                adapter
        );

        // DATA LOCAL
        loadLocalManga();

        // Bottom Navigation
        setupBottomNav();

        // Search
        setupSearch();

        // Test API
        searchMangaOnline(
                "Solo Leveling"
        );
    }

    // ==========================
    // LOAD DATA LOCAL
    // ==========================
    private void loadLocalManga() {

        mangaList.add(new Manga(
                R.drawable.solo,
                "Solo Leveling",
                "Action • Fantasy",
                "4.9",
                "Một thợ săn yếu nhất thế giới tên Sung Jin-Woo bất ngờ nhận được hệ thống bí ẩn giúp anh tăng cấp."
        ));

        mangaList.add(new Manga(
                R.drawable.onepice,
                "One Piece",
                "Adventure • Action",
                "4.8",
                "Monkey D. Luffy cùng băng Mũ Rơm tìm kho báu huyền thoại One Piece."
        ));

        mangaList.add(new Manga(
                R.drawable.naruto,
                "Naruto",
                "Ninja • Action",
                "4.7",
                "Naruto Uzumaki quyết tâm trở thành Hokage."
        ));

        mangaList.add(new Manga(
                R.drawable.jujutsu,
                "Jujutsu Kaisen",
                "Dark Fantasy",
                "4.8",
                "Yuji Itadori bước vào thế giới chú thuật."
        ));

        mangaList.add(new Manga(
                R.drawable.kimetsu,
                "Demon Slayer",
                "Fantasy • Action",
                "4.9",
                "Tanjiro chiến đấu với quỷ dữ để cứu em gái."
        ));

        adapter.notifyDataSetChanged();
    }

    // ==========================
    // BOTTOM NAVIGATION
    // ==========================
    private void setupBottomNav() {

        bottomNav.setSelectedItemId(
                R.id.nav_home
        );

        bottomNav.setOnItemSelectedListener(item -> {

            if (item.getItemId()
                    == R.id.nav_explore) {

                startActivity(new Intent(
                        MainActivity.this,
                        ExploreActivity.class
                ));

                finish();
                return true;
            }

            if (item.getItemId()
                    == R.id.nav_library) {

                startActivity(new Intent(
                        MainActivity.this,
                        LibraryActivity.class
                ));

                finish();
                return true;
            }

            if (item.getItemId()
                    == R.id.nav_follow) {

                startActivity(new Intent(
                        MainActivity.this,
                        FollowActivity.class
                ));

                finish();
                return true;
            }

            if (item.getItemId()
                    == R.id.nav_profile) {

                startActivity(new Intent(
                        MainActivity.this,
                        ProfileActivity.class
                ));

                finish();
                return true;
            }

            return true;
        });
    }

    // ==========================
    // SEARCH
    // ==========================
    private void setupSearch() {

        searchView.setOnQueryTextListener(
                new SearchView.OnQueryTextListener() {

                    @Override
                    public boolean onQueryTextSubmit(
                            String query
                    ) {

                        if(query != null
                                && !query.isEmpty()) {

                            filterList(query);

                            searchMangaOnline(query);
                        }

                        return true;
                    }

                    @Override
                    public boolean onQueryTextChange(
                            String newText
                    ) {

                        filterList(newText);

                        return true;
                    }
                }
        );
    }

    // ==========================
    // FILTER LOCAL
    // ==========================
    private void filterList(String text) {

        filteredList =
                new ArrayList<>();

        for (Manga manga : mangaList) {

            if (manga.getTitle()
                    .toLowerCase()
                    .contains(
                            text.toLowerCase()
                    )) {

                filteredList.add(manga);
            }
        }

        adapter =
                new MangaAdapter(
                        filteredList
                );

        recyclerManga.setAdapter(
                adapter
        );
    }

    // ==========================
    // SEARCH API MANGADEX
    // ==========================
    private void searchMangaOnline(
            String mangaTitle
    ) {

        ApiService apiService =
                RetrofitClient
                        .getClient()
                        .create(
                                ApiService.class
                        );

        Call<MangaResponse> call =
                apiService.searchManga(
                        mangaTitle
                );

        call.enqueue(
                new Callback<MangaResponse>() {

                    @Override
                    public void onResponse(
                            Call<MangaResponse> call,
                            Response<MangaResponse> response
                    ) {

                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body()
                                .getData() != null
                                && !response.body()
                                .getData()
                                .isEmpty()) {

                            String mangaId =
                                    response.body()
                                            .getData()
                                            .get(0)
                                            .getId();

                            Log.d(
                                    "MANGA_API",
                                    "ID: " + mangaId
                            );

                        } else {

                            Log.d(
                                    "MANGA_API",
                                    "Không có dữ liệu"
                            );
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<MangaResponse> call,
                            Throwable t
                    ) {

                        Log.e(
                                "MANGA_API",
                                "ERROR: "
                                        + t.getMessage()
                        );
                    }
                }
        );
    }
}