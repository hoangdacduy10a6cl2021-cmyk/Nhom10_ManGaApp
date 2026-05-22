package com.example.mangaapp.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mangaapp.FollowItem;
import com.example.mangaapp.R;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class FollowAdapter extends RecyclerView.Adapter<FollowAdapter.ViewHolder> {

    private final Context context;
    private final List<FollowItem> list;

    public FollowAdapter(Context context, List<FollowItem> list) {
        this.context = context;
        this.list    = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_follow, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int pos) {
        FollowItem item = list.get(pos);

        h.ivCover.setImageResource(item.imageRes);
        h.tvTitle.setText(item.title);

        if (item.latestChapter > 0) {
            h.tvChapter.setText("Chương mới: " + item.latestChapter);
        } else {
            h.tvChapter.setText("Không lấy được chapter");
        }

        // Hiển thị thời gian cập nhật dạng "X phút trước"
        h.tvTime.setText(getTimeAgo(item.updatedAt));
    }

    private String getTimeAgo(long time) {
        long diff = System.currentTimeMillis() - time;
        long minutes = diff / 60000;
        if (minutes < 1)   return "Vừa xong";
        if (minutes < 60)  return minutes + " phút trước";
        long hours = minutes / 60;
        if (hours < 24)    return hours + " giờ trước";
        long days = hours / 24;
        return days + " ngày trước";
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivCover;
        TextView tvTitle, tvChapter, tvTime;
        ViewHolder(View v) {
            super(v);
            ivCover   = v.findViewById(R.id.ivCover);
            tvTitle   = v.findViewById(R.id.tvTitle);
            tvChapter = v.findViewById(R.id.tvChapter);
            tvTime    = v.findViewById(R.id.tvTime);
        }
    }
}