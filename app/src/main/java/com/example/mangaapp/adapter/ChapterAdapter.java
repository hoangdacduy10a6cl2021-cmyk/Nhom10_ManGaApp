package com.example.mangaapp.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mangaapp.AppDatabase;
import com.example.mangaapp.Chapter;
import com.example.mangaapp.LibraryDao;
import com.example.mangaapp.R;
import com.example.mangaapp.ReadActivity;
import com.example.mangaapp.ReadHistory;
import com.example.mangaapp.SavedManga;

import java.util.ArrayList;

public class ChapterAdapter extends RecyclerView.Adapter<ChapterAdapter.ViewHolder> {

    ArrayList<Chapter> list;
    String mangaTitle;
    String mangaId;
    String mangaCover;

    public ChapterAdapter(ArrayList<Chapter> list, String mangaTitle, String mangaId, String mangaCover) {
        this.list       = list;
        this.mangaTitle = mangaTitle;
        this.mangaId    = mangaId;
        this.mangaCover = mangaCover;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_chapter, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Chapter chapter = list.get(position);
        holder.txtChapter.setText(chapter.getChapterTitle());

        holder.itemView.setOnClickListener(v -> {
            Context context = v.getContext();

            new Thread(() -> {
                LibraryDao dao = AppDatabase.getInstance(context).libraryDao();

                // 1. Lưu lịch sử đọc
                ReadHistory history = new ReadHistory(
                        mangaId,
                        mangaTitle,
                        mangaCover,
                        chapter.getChapterNumber(),
                        chapter.getChapterTitle()
                );
                dao.insertHistory(history);

                // 2. Tự động lưu vào "Đang đọc" nếu chưa có
                if (dao.isSaved(mangaId) == 0) {
                    SavedManga saved = new SavedManga(
                            mangaId,
                            mangaTitle,
                            mangaCover,
                            "",
                            "Đang đọc"
                    );
                    dao.saveManga(saved);
                }

                // 3. Cập nhật chương đang đọc dở
                dao.updateLastReadChapter(mangaId, chapter.getChapterNumber());

            }).start();

            // Mở ReadActivity
            Intent intent = new Intent(context, ReadActivity.class);
            intent.putExtra("chapterId",     chapter.getChapterId());
            intent.putExtra("chapterNumber", chapter.getChapterNumber());
            intent.putExtra("mangaTitle",    mangaTitle);
            intent.putExtra("mangaCover",    mangaCover); // ← ĐÃ THÊM
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtChapter;
        ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtChapter = itemView.findViewById(R.id.txtChapter);
        }
    }
}