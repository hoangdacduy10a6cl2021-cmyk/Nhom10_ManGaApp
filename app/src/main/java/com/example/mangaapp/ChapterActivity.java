package com.example.mangaapp;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mangaapp.adapter.ChapterAdapter;
import com.example.mangaapp.api.*;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ChapterActivity extends AppCompatActivity {

    RecyclerView recyclerChapter;
    ArrayList<Chapter> chapterList;
    ChapterAdapter adapter;

    String mangaTitle;

    // Thêm 2 biến này
    String mangaId;
    String mangaCover;

    Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chapter);

        recyclerChapter = findViewById(R.id.recyclerChapter);
        recyclerChapter.setLayoutManager(new LinearLayoutManager(this));

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Chapter");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        mangaTitle = getIntent().getStringExtra("mangaTitle");
        mangaId    = getIntent().getStringExtra("mangaId");
        mangaCover = getIntent().getStringExtra("mangaCover");

        if (mangaId == null) mangaId = "";
        if (mangaCover == null) mangaCover = "";

        if (mangaTitle == null) {
            Toast.makeText(this, "Thiếu mangaTitle", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        chapterList = new ArrayList<>();
        adapter = new ChapterAdapter(chapterList, mangaTitle, mangaId, mangaCover);
        recyclerChapter.setAdapter(adapter);

        // THÊM - hardcode ID cho Demon Slayer
        if (mangaTitle.equals("Demon Slayer")) {
            loadChapters("62040a44-0935-46b7-a691-5ae5833af0ae");
        } else {
            searchManga(mangaTitle);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    private void searchManga(String title) {

        ApiService api = RetrofitClient.getClient().create(ApiService.class);

        api.searchManga(title).enqueue(new Callback<MangaResponse>() {
            @Override
            public void onResponse(Call<MangaResponse> call, Response<MangaResponse> response) {

                if (response.body() == null || response.body().getData().isEmpty()) return;

                String mangaId = response.body().getData().get(0).getId();
                loadChapters(mangaId);
            }

            @Override
            public void onFailure(Call<MangaResponse> call, Throwable t) { }
        });
    }

    private void loadChapters(String mangaId) {

        ApiService api = RetrofitClient.getClient().create(ApiService.class);

        api.getChapters(mangaId).enqueue(new Callback<ChapterResponse>() {
            @Override
            public void onResponse(Call<ChapterResponse> call, Response<ChapterResponse> response) {

                if (response.body() == null) return;

                chapterList.clear();

                int total = response.body().getData().size();

                for (int i = total - 1; i >= 0; i--) {

                    String id = response.body().getData().get(i).getId();
                    int num = total - i;

                    chapterList.add(new Chapter(id, "Chapter " + num, num));
                }

                adapter.notifyDataSetChanged();
            }

            @Override
            public void onFailure(Call<ChapterResponse> call, Throwable t) { }
        });
    }
}