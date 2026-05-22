package com.example.mangaapp;

public class Chapter {

    String chapterId;
    String chapterTitle;
    int chapterNumber;

    public Chapter(
            String chapterId,
            String chapterTitle,
            int chapterNumber
    ) {

        this.chapterId =
                chapterId;

        this.chapterTitle =
                chapterTitle;

        this.chapterNumber =
                chapterNumber;
    }

    public String getChapterId() {
        return chapterId;
    }

    public String getChapterTitle() {
        return chapterTitle;
    }

    public int getChapterNumber() {
        return chapterNumber;
    }
}