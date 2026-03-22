package com.example.musicapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import retrofit2.*;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {
    EditText edtSearch;
    Button btnSearch;
    RecyclerView recycler;
    SongAPI api;
    SongAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtSearch = findViewById(R.id.edtSearch);
        btnSearch = findViewById(R.id.btnSearch);
        recycler = findViewById(R.id.recyclerSongs);

        recycler.setLayoutManager(new LinearLayoutManager(this));
        adapter = new SongAdapter(this, new ArrayList<>());
        recycler.setAdapter(adapter);

        // Đổi Base URL sang Deezer
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://api.deezer.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        api = retrofit.create(SongAPI.class);

        // Mặc định load nhạc hot khi mở app
        loadSongs("trending");

        btnSearch.setOnClickListener(v -> {
            String key = edtSearch.getText().toString().trim();
            if (key.isEmpty()) {
                loadSongs("trending");
            } else {
                loadSongs(key);
            }
        });
    }

    private void loadSongs(String query) {
        api.searchSongs(query).enqueue(new Callback<DeezerResponse>() {
            @Override
            public void onResponse(Call<DeezerResponse> call, Response<DeezerResponse> res) {
                if (res.isSuccessful() && res.body() != null) {
                    List<SongModel> songs = res.body().data;
                    adapter.updateData(songs);
                } else {
                    Log.e("API_ERROR", "Code: " + res.code());
                }
            }

            @Override
            public void onFailure(Call<DeezerResponse> call, Throwable t) {
                Log.e("API_ERROR", "Error: " + t.getMessage());
                Toast.makeText(MainActivity.this, "Lỗi kết nối Deezer", Toast.LENGTH_SHORT).show();
            }
        });
    }
}