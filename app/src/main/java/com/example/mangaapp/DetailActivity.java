package com.example.mangaapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    ImageView imgDetail;
    TextView txtTitle, txtGenre, txtRating, txtDescription;
    Button btnRead;
    Button btnHome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        imgDetail       = findViewById(R.id.imgDetail);
        txtTitle        = findViewById(R.id.txtTitle);
        txtGenre        = findViewById(R.id.txtGenre);
        txtRating       = findViewById(R.id.txtRating);
        txtDescription  = findViewById(R.id.txtDescription);
        btnRead         = findViewById(R.id.btnRead);
        btnHome         = findViewById(R.id.btnHome);

        // Nhận dữ liệu
        int    image       = getIntent().getIntExtra("image", 0);
        String title       = getIntent().getStringExtra("title");
        String genre       = getIntent().getStringExtra("genre");
        String rating      = getIntent().getStringExtra("rating");
        String description = getIntent().getStringExtra("description");

        // --- THÊM 2 dòng này để nhận mangaId và mangaCover ---
        String mangaId    = getIntent().getStringExtra("mangaId");
        String mangaCover = getIntent().getStringExtra("mangaCover");
        // Nếu không có URL thì dùng tên resource để lưu nhận dạng
        if (mangaCover == null || mangaCover.isEmpty()) {
            mangaCover = String.valueOf(image); // lưu resource id dạng String
        }
        if (mangaId == null || mangaId.isEmpty()) {
            mangaId = title; // fallback dùng title làm id
        }
        // ------------------------------------------------------

        // Hiển thị
        imgDetail.setImageResource(image);
        txtTitle.setText(title);
        txtGenre.setText(genre);
        txtRating.setText("⭐ " + rating);
        txtDescription.setText(description);

        // Dùng final để lambda dùng được
        final String finalMangaId    = mangaId;
        final String finalMangaCover = mangaCover;
        final String finalTitle      = title;

        // Đọc truyện
        btnRead.setOnClickListener(v -> {
            Intent intent = new Intent(DetailActivity.this, ChapterActivity.class);
            intent.putExtra("mangaTitle", finalTitle);
            intent.putExtra("mangaId",    finalMangaId);    // THÊM
            intent.putExtra("mangaCover", finalMangaCover); // THÊM
            startActivity(intent);
        });

        // Quay về trang chủ
        btnHome.setOnClickListener(v -> {
            Intent intent = new Intent(DetailActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        });
    }
}