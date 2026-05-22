package com.example.mangaapp;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface LibraryDao {

    // ==================== ĐANG ĐỌC ====================
    // Lấy tất cả truyện đã lưu có lastReadChapter > 0 (đang đọc dở)
    @Query("SELECT * FROM saved_manga WHERE lastReadChapter > 0 ORDER BY savedAt DESC")
    LiveData<List<SavedManga>> getReadingManga();

    // Cập nhật chương đang đọc + cập nhật savedAt để sort mới nhất lên đầu
    @Query("UPDATE saved_manga SET lastReadChapter = :chapterNumber, savedAt = :time WHERE mangaId = :mangaId")
    void updateLastReadChapter(String mangaId, int chapterNumber, long time);

    // Overload tiện dụng không cần truyền time
    default void updateLastReadChapter(String mangaId, int chapterNumber) {
        updateLastReadChapter(mangaId, chapterNumber, System.currentTimeMillis());
    }

    // ==================== ĐÃ LƯU ====================
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void saveManga(SavedManga manga);

    @Query("DELETE FROM saved_manga WHERE mangaId = :mangaId")
    void removeSavedManga(String mangaId);

    @Query("SELECT * FROM saved_manga ORDER BY savedAt DESC")
    LiveData<List<SavedManga>> getAllSavedManga();

    @Query("SELECT COUNT(*) FROM saved_manga WHERE mangaId = :mangaId")
    int isSaved(String mangaId);

    // ==================== LỊCH SỬ ====================
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertHistory(ReadHistory history);

    @Query("SELECT * FROM read_history ORDER BY readAt DESC")
    LiveData<List<ReadHistory>> getAllHistory();

    @Query("DELETE FROM read_history")
    void clearAllHistory();

    @Query("DELETE FROM read_history WHERE mangaId = :mangaId")
    void clearHistoryForManga(String mangaId);
}