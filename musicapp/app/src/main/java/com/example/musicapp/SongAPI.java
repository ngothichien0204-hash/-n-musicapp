package com.example.musicapp;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface SongAPI {
    @GET("search")
    Call<DeezerResponse> searchSongs(@Query("q") String query);
}