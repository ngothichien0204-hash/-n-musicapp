package com.example.musicapp;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

// Giao diện Serializable cho phép truyền object/list qua Intent
public class SongModel implements Serializable {
    public String title;

    @SerializedName("preview")
    public String url;

    @SerializedName("artist")
    public ArtistInfo artist;

    @SerializedName("album")
    public AlbumInfo album;

    // Các class con cũng PHẢI implements Serializable
    public static class ArtistInfo implements Serializable {
        public String name;
    }

    public static class AlbumInfo implements Serializable {
        @SerializedName("cover_medium")
        public String cover;
    }
}

// Class bao ngoài để hứng mảng data từ Deezer
class DeezerResponse {
    @SerializedName("data")
    public List<SongModel> data;
}