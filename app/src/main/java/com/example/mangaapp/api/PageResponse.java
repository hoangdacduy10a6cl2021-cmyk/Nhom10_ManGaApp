package com.example.mangaapp.api;

import java.util.List;

public class PageResponse {

    private String baseUrl;
    private Chapter chapter;

    public String getBaseUrl() {
        return baseUrl;
    }

    public Chapter getChapter() {
        return chapter;
    }

    public static class Chapter {

        private String hash;
        private List<String> data;

        public String getHash() {
            return hash;
        }

        public List<String> getData() {
            return data;
        }
    }
}