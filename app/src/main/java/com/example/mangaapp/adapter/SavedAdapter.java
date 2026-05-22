package com.example.mangaapp.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mangaapp.R;
import com.example.mangaapp.SavedManga;

import java.util.ArrayList;
import java.util.List;

public class SavedAdapter extends RecyclerView.Adapter<SavedAdapter.ViewHolder> {

    public interface OnItemClick     { void onClick(SavedManga manga); }
    public interface OnItemLongClick { void onLongClick(SavedManga manga); }

    private final Context context;
    private final OnItemClick listener;
    private final OnItemLongClick longListener;
    private List<SavedManga> data = new ArrayList<>();

    public SavedAdapter(Context context, OnItemClick listener, OnItemLongClick longListener) {
        this.context      = context;
        this.listener     = listener;
        this.longListener = longListener;
    }

    public void setData(List<SavedManga> list) {
        this.data = list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_library, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int pos) {
        SavedManga m = data.get(pos);
        h.tvTitle.setText(m.mangaTitle);
        h.tvChapter.setText(m.lastReadChapter > 0
                ? "Đọc đến chương " + m.lastReadChapter
                : "Chưa đọc");
        h.tvMeta.setText(m.author != null ? m.author : "");

        loadCover(h.ivCover, m.mangaCover);
        h.itemView.setOnClickListener(v -> listener.onClick(m));
        h.itemView.setOnLongClickListener(v -> {
            longListener.onLongClick(m);
            return true;
        });
    }

    private void loadCover(ImageView imageView, String cover) {
        if (cover == null || cover.isEmpty()) {
            imageView.setImageResource(R.drawable.ic_book);
            return;
        }
        try {
            int resId = Integer.parseInt(cover);
            imageView.setImageResource(resId);
        } catch (NumberFormatException e) {
            com.bumptech.glide.Glide.with(context)
                    .load(cover)
                    .placeholder(R.drawable.ic_book)
                    .error(R.drawable.ic_book)
                    .into(imageView);
        }
    }

    @Override
    public int getItemCount() { return data.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivCover;
        TextView tvTitle, tvChapter, tvMeta;

        ViewHolder(View v) {
            super(v);
            ivCover   = v.findViewById(R.id.ivCover);
            tvTitle   = v.findViewById(R.id.tvTitle);
            tvChapter = v.findViewById(R.id.tvChapter);
            tvMeta    = v.findViewById(R.id.tvMeta);
        }
    }
}