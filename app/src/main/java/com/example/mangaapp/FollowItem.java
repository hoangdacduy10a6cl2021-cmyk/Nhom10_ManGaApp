package com.example.mangaapp;

public class FollowItem {
    public String title;
    public int imageRes;
    public int latestChapter;
    public long updatedAt;

    public FollowItem(String title, int imageRes, int latestChapter, long updatedAt) {
        this.title         = title;
        this.imageRes      = imageRes;
        this.latestChapter = latestChapter;
        this.updatedAt     = updatedAt;
    }
}