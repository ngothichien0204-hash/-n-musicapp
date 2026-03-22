package com.example.musicapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.io.Serializable;
import java.util.List;

public class SongAdapter extends RecyclerView.Adapter<SongAdapter.ViewHolder> {
    Context context;
    List<SongModel> list;

    public SongAdapter(Context context, List<SongModel> list) {
        this.context = context;
        this.list = list;
    }

    public void updateData(List<SongModel> newList) {
        this.list = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_song, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int i) {
        SongModel s = list.get(i);
        holder.txtTitle.setText(s.title);
        holder.txtArtist.setText(s.artist != null ? s.artist.name : "Unknown");

        Glide.with(context)
                .load(s.album != null ? s.album.cover : "")
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(holder.img);

        // THAY ĐỔI TẠI ĐÂY: Gửi toàn bộ List và Position
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, PlayerActivity.class);
            intent.putExtra("list", (Serializable) list); // Gửi cả danh sách
            intent.putExtra("position", i);               // Gửi vị trí bài đang chọn
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() { return list != null ? list.size() : 0; }

    class ViewHolder extends RecyclerView.ViewHolder {
        ImageView img;
        TextView txtTitle, txtArtist;
        public ViewHolder(@NonNull View v) {
            super(v);
            img = v.findViewById(R.id.imgSong);
            txtTitle = v.findViewById(R.id.txtTitle);
            txtArtist = v.findViewById(R.id.txtArtist);
        }
    }
}