package com.example.mangaapp.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mangaapp.DetailActivity;
import com.example.mangaapp.Manga;
import com.example.mangaapp.R;

import java.util.ArrayList;

public class MangaAdapter
        extends RecyclerView.Adapter<MangaAdapter.ViewHolder> {

    ArrayList<Manga> list;

    public MangaAdapter(ArrayList<Manga> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {

        View view = LayoutInflater.from(
                parent.getContext()
        ).inflate(
                R.layout.item_manga,
                parent,
                false
        );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position
    ) {

        Manga manga = list.get(position);

        // Hiển thị dữ liệu
        holder.imgManga.setImageResource(
                manga.getImage()
        );

        holder.txtTitle.setText(
                manga.getTitle()
        );

        holder.txtGenre.setText(
                manga.getGenre()
        );

        holder.txtRating.setText(
                "⭐ " + manga.getRating()
        );

        // Click vào manga
        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(
                    v.getContext(),
                    DetailActivity.class
            );

            // Truyền dữ liệu qua Detail
            intent.putExtra(
                    "image",
                    manga.getImage()
            );

            intent.putExtra(
                    "title",
                    manga.getTitle()
            );

            intent.putExtra(
                    "genre",
                    manga.getGenre()
            );

            intent.putExtra(
                    "rating",
                    manga.getRating()
            );

            intent.putExtra(
                    "description",
                    manga.getDescription()
            );

            // Truyền title để gọi API chapter
            intent.putExtra(
                    "mangaTitle",
                    manga.getTitle()
            );

            v.getContext().startActivity(
                    intent
            );
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        ImageView imgManga;
        TextView txtTitle,
                txtGenre,
                txtRating;

        public ViewHolder(
                @NonNull View itemView
        ) {
            super(itemView);

            imgManga =
                    itemView.findViewById(
                            R.id.imgManga
                    );

            txtTitle =
                    itemView.findViewById(
                            R.id.txtTitle
                    );

            txtGenre =
                    itemView.findViewById(
                            R.id.txtGenre
                    );

            txtRating =
                    itemView.findViewById(
                            R.id.txtRating
                    );
        }
    }
}