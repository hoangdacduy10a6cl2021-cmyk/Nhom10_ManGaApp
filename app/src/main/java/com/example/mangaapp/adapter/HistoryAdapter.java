package com.example.mangaapp.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.mangaapp.R;
import com.example.mangaapp.ReadHistory;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {

    public interface OnItemClick { void onClick(ReadHistory history); }

    private final Context context;
    private final OnItemClick listener;
    private List<ReadHistory> data = new ArrayList<>();

    public HistoryAdapter(Context context, OnItemClick listener) {
        this.context  = context;
        this.listener = listener;
    }

    public void setData(List<ReadHistory> list) {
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
        ReadHistory item = data.get(pos);

        h.tvTitle.setText(item.mangaTitle);
        h.tvChapter.setText("Chương " + item.chapterNumber + " - " + item.chapterTitle);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
        h.tvMeta.setText(sdf.format(new Date(item.readAt)));

        // Load ảnh: thử parse số (resource id) trước, không được thì dùng Glide load URL
        loadCover(h.ivCover, item.mangaCover);

        h.itemView.setOnClickListener(v -> listener.onClick(item));
    }

    private void loadCover(ImageView imageView, String cover) {
        if (cover == null || cover.isEmpty()) {
            imageView.setImageResource(R.drawable.ic_book);
            return;
        }
        try {
            // Nếu cover là resource id dạng số (ảnh local)
            int resId = Integer.parseInt(cover);
            imageView.setImageResource(resId);
        } catch (NumberFormatException e) {
            // Nếu cover là URL thì dùng Glide
            Glide.with(context)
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