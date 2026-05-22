package com.example.mangaapp.api;

import java.util.List;

public class ChapterResponse {

    private List<Data> data;

    public List<Data> getData() {
        return data;
    }

    public static class Data {

        private String id;

        public String getId() {
            return id;
        }
    }
}