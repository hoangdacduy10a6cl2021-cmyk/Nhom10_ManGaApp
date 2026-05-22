package com.example.mangaapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mangaapp.adapter.ReadAdapter;
import com.example.mangaapp.api.*;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ReadActivity extends AppCompatActivity {

    RecyclerView recyclerRead;
    ReadAdapter adapter;
    ArrayList<ChapterImage> imageList;

    Button btnPrev, btnNext, btnExit;
    TextView txtChapter;

    ArrayList<Chapter> chapterList = new ArrayList<>();

    String mangaTitle;
    String chapterId;

    int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_read);

        recyclerRead = findViewById(R.id.recyclerRead);
        btnPrev = findViewById(R.id.btnPrev);
        btnNext = findViewById(R.id.btnNext);
        btnExit = findViewById(R.id.btnExit);
        txtChapter = findViewById(R.id.txtChapter);

        imageList = new ArrayList<>();
        adapter = new ReadAdapter(imageList);

        recyclerRead.setLayoutManager(new LinearLayoutManager(this));
        recyclerRead.setAdapter(adapter);

        mangaTitle = getIntent().getStringExtra("mangaTitle");
        chapterId = getIntent().getStringExtra("chapterId");

        if (mangaTitle == null || chapterId == null) {
            Toast.makeText(this, "Thiếu dữ liệu", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        loadChapters();

        btnExit.setOnClickListener(v -> finish());

        btnNext.setOnClickListener(v -> {
            if (currentIndex < chapterList.size() - 1) {
                currentIndex++;
                loadChapter();
            } else {
                Toast.makeText(this, "Chap mới nhất", Toast.LENGTH_SHORT).show();
            }
        });

        btnPrev.setOnClickListener(v -> {
            if (currentIndex > 0) {
                currentIndex--;
                loadChapter();
            } else {
                Toast.makeText(this, "Chap đầu", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadChapters() {

        ApiService api = RetrofitClient.getClient().create(ApiService.class);

        api.searchManga(mangaTitle).enqueue(new Callback<MangaResponse>() {
            @Override
            public void onResponse(Call<MangaResponse> call, Response<MangaResponse> response) {

                if (response.body() == null) return;

                String mangaId = response.body().getData().get(0).getId();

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

                        for (int i = 0; i < chapterList.size(); i++) {
                            if (chapterList.get(i).getChapterId().equals(chapterId)) {
                                currentIndex = i;
                                break;
                            }
                        }

                        loadChapter();
                    }

                    @Override
                    public void onFailure(Call<ChapterResponse> call, Throwable t) { }
                });
            }

            @Override
            public void onFailure(Call<MangaResponse> call, Throwable t) { }
        });
    }

    private void loadChapter() {

        Chapter c = chapterList.get(currentIndex);

        chapterId = c.getChapterId();

        txtChapter.setText(c.getChapterTitle());

        loadPages(chapterId);
    }

    private void loadPages(String chapterId) {

        ApiService api = RetrofitClient.getClient().create(ApiService.class);

        api.getPages(chapterId).enqueue(new Callback<PageResponse>() {
            @Override
            public void onResponse(Call<PageResponse> call, Response<PageResponse> response) {

                if (response.body() == null) return;

                imageList.clear();

                String baseUrl = response.body().getBaseUrl();
                String hash = response.body().getChapter().getHash();

                for (String page : response.body().getChapter().getData()) {
                    imageList.add(new ChapterImage(baseUrl + "/data/" + hash + "/" + page));
                }

                adapter.notifyDataSetChanged();
            }

            @Override
            public void onFailure(Call<PageResponse> call, Throwable t) { }
        });
    }
}