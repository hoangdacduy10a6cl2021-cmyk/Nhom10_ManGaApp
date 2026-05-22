package com.example.mangaapp;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "saved_manga")
public class SavedManga {

    @PrimaryKey
    @NonNull
    public String mangaId;

    public String mangaTitle;
    public String mangaCover;
    public String author;
    public String status;
    public int lastReadChapter;
    public long savedAt;

    public SavedManga(String mangaId, String mangaTitle, String mangaCover,
                      String author, String status) {
        this.mangaId = mangaId;
        this.mangaTitle = mangaTitle;
        this.mangaCover = mangaCover;
        this.author = author;
        this.status = status;
        this.lastReadChapter = 0;
        this.savedAt = System.currentTimeMillis();
    }
}