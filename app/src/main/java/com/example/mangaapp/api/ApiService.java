package com.example.mangaapp.api;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ApiService {

    // Tìm manga
    @GET("manga")
    Call<MangaResponse> searchManga(
            @Query("title") String title
    );

    // Lấy chapter của manga
    @GET("manga/{id}/feed")
    Call<ChapterResponse> getChapters(
            @Path("id") String mangaId
    );

    // Lấy ảnh chapter
    @GET("at-home/server/{id}")
    Call<PageResponse> getPages(
            @Path("id") String chapterId
    );
}