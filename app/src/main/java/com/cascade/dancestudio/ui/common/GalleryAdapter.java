package com.cascade.dancestudio.ui.common;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.cascade.dancestudio.R;
import com.cascade.dancestudio.data.model.GalleryMedia;
import java.util.ArrayList;
import java.util.List;

public class GalleryAdapter extends RecyclerView.Adapter<GalleryAdapter.GalleryViewHolder> {

    private List<GalleryMedia> mediaList = new ArrayList<>();
    private OnMediaClickListener listener;

    public interface OnMediaClickListener {
        void onMediaClick(GalleryMedia media);
        void onLikeClick(GalleryMedia media);
    }

    public GalleryAdapter(OnMediaClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public GalleryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
            .inflate(R.layout.item_gallery_image, parent, false);
        return new GalleryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GalleryViewHolder holder, int position) {
        GalleryMedia media = mediaList.get(position);
        holder.bind(media);
    }

    @Override
    public int getItemCount() {
        return mediaList.size();
    }

    public void setMedia(List<GalleryMedia> media) {
        this.mediaList = media != null ? media : new ArrayList<>();
        notifyDataSetChanged();
    }

    public void addMedia(List<GalleryMedia> media) {
        if (media != null) {
            int startPosition = this.mediaList.size();
            this.mediaList.addAll(media);
            notifyItemRangeInserted(startPosition, media.size());
        }
    }

    public void clear() {
        this.mediaList.clear();
        notifyDataSetChanged();
    }

    class GalleryViewHolder extends RecyclerView.ViewHolder {
        private ImageView ivMedia;
        private TextView tvTitle;
        private TextView tvLikes;
        private ImageView ivLike;

        public GalleryViewHolder(@NonNull View itemView) {
            super(itemView);
            ivMedia = itemView.findViewById(R.id.ivMedia);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvLikes = itemView.findViewById(R.id.tvLikes);
            ivLike = itemView.findViewById(R.id.ivLike);
        }

        public void bind(GalleryMedia media) {
            tvTitle.setText(media.getTitle());
            tvLikes.setText(String.valueOf(media.getLikesCount()));

            // Load image using Glide
            Glide.with(itemView.getContext())
                .load(media.getFileUrl())
                .placeholder(R.drawable.ic_default_avatar)
                .error(R.drawable.ic_default_avatar)
                .centerCrop()
                .into(ivMedia);

            // Update like button state
            ivLike.setImageResource(media.getLikesCount() > 0 ?
                R.drawable.ic_star : R.drawable.ic_star);

            // Click listeners
            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onMediaClick(media);
                }
            });

            ivLike.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onLikeClick(media);
                }
            });
        }
    }
}
