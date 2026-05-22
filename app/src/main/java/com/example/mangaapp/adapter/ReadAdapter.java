package com.example.mangaapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.mangaapp.ChapterImage;
import com.example.mangaapp.R;

import java.util.ArrayList;

public class ReadAdapter
        extends RecyclerView.Adapter<
        ReadAdapter.ViewHolder> {

    ArrayList<ChapterImage> imageList;

    public ReadAdapter(
            ArrayList<ChapterImage> imageList
    ) {

        this.imageList =
                imageList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {

        View view =
                LayoutInflater.from(
                        parent.getContext()
                ).inflate(
                        R.layout.item_read,
                        parent,
                        false
                );

        return new ViewHolder(
                view
        );
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position
    ) {

        Glide.with(
                        holder.itemView
                                .getContext()
                )
                .load(
                        imageList
                                .get(position)
                                .getImageUrl()
                )
                .into(
                        holder.imageManga
                );
    }

    @Override
    public int getItemCount() {

        return imageList.size();
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        ImageView imageManga;

        public ViewHolder(
                @NonNull View itemView
        ) {
            super(itemView);

            imageManga =
                    itemView.findViewById(
                            R.id.imageManga
                    );
        }
    }
}