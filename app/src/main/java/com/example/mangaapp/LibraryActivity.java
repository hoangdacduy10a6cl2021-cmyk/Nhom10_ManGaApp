package com.example.mangaapp;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mangaapp.adapter.HistoryAdapter;
import com.example.mangaapp.adapter.ReadingAdapter;
import com.example.mangaapp.adapter.SavedAdapter;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.tabs.TabLayout;

public class LibraryActivity extends AppCompatActivity {

    private TabLayout tabLayout;
    private RecyclerView recyclerView;
    private TextView tvEmpty;
    private BottomNavigationView bottomNav;

    private LibraryDao libraryDao;

    private ReadingAdapter readingAdapter;
    private SavedAdapter savedAdapter;
    private HistoryAdapter historyAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_library);

        libraryDao   = AppDatabase.getInstance(this).libraryDao();
        tabLayout    = findViewById(R.id.tabLayout);
        recyclerView = findViewById(R.id.recyclerView);
        tvEmpty      = findViewById(R.id.tvEmpty);
        bottomNav    = findViewById(R.id.bottomNav);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        setupAdapters();
        setupTabs();
        setupBottomNav();
        showTab(0);
    }

    private void setupAdapters() {
        readingAdapter = new ReadingAdapter(this, manga -> {
            // TODO: mở ChapterActivity với manga.lastReadChapter
        });

        savedAdapter = new SavedAdapter(this, manga -> {
            // TODO: mở DetailActivity
        }, manga -> {
            new Thread(() -> libraryDao.removeSavedManga(manga.mangaId)).start();
        });

        historyAdapter = new HistoryAdapter(this, history -> {
            // TODO: mở lại chương đó
        });
    }

    private void setupTabs() {
        tabLayout.addTab(tabLayout.newTab().setText("Đang đọc"));
        tabLayout.addTab(tabLayout.newTab().setText("Đã lưu"));
        tabLayout.addTab(tabLayout.newTab().setText("Lịch sử"));

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                showTab(tab.getPosition());
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });
    }

    private void setupBottomNav() {
        // Đánh dấu tab "Thư viện" đang active
        bottomNav.setSelectedItemId(R.id.nav_library);

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                startActivity(new Intent(this, MainActivity.class));
                finish();
                return true;
            } else if (id == R.id.nav_explore) {
                startActivity(new Intent(this, ExploreActivity.class));
                finish();
                return true;
            } else if (id == R.id.nav_library) {
                return true; // đang ở đây rồi
            } else if (id == R.id.nav_follow) {
                startActivity(new Intent(this, FollowActivity.class));
                finish();
                return true;
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                finish();
                return true;
            }
            return false;
        });
    }

    private void showTab(int position) {
        libraryDao.getReadingManga().removeObservers(this);
        libraryDao.getAllSavedManga().removeObservers(this);
        libraryDao.getAllHistory().removeObservers(this);

        switch (position) {
            case 0:
                recyclerView.setAdapter(readingAdapter);
                libraryDao.getReadingManga().observe(this, list -> {
                    readingAdapter.setData(list);
                    tvEmpty.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
                    tvEmpty.setText("Bạn chưa đọc truyện nào");
                });
                break;
            case 1:
                recyclerView.setAdapter(savedAdapter);
                libraryDao.getAllSavedManga().observe(this, list -> {
                    savedAdapter.setData(list);
                    tvEmpty.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
                    tvEmpty.setText("Bạn chưa lưu truyện nào");
                });
                break;
            case 2:
                recyclerView.setAdapter(historyAdapter);
                libraryDao.getAllHistory().observe(this, list -> {
                    historyAdapter.setData(list);
                    tvEmpty.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
                    tvEmpty.setText("Lịch sử trống");
                });
                break;
        }
    }

    public static void saveReadingProgress(Context context, String mangaId, int chapterNumber) {
        new Thread(() -> AppDatabase.getInstance(context).libraryDao()
                .updateLastReadChapter(mangaId, chapterNumber)).start();
    }
}