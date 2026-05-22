package com.example.mangaapp;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "read_history")
public class ReadHistory {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String mangaId;
    public String mangaTitle;
    public String mangaCover;
    public int chapterNumber;
    public String chapterTitle;
    public long readAt; // timestamp

    public ReadHistory(String mangaId, String mangaTitle, String mangaCover,
                       int chapterNumber, String chapterTitle) {
        this.mangaId = mangaId;
        this.mangaTitle = mangaTitle;
        this.mangaCover = mangaCover;
        this.chapterNumber = chapterNumber;
        this.chapterTitle = chapterTitle;
        this.readAt = System.currentTimeMillis();
    }
}