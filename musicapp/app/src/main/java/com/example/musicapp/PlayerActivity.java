package com.example.musicapp;

import androidx.appcompat.app.AppCompatActivity;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import java.util.List;

public class PlayerActivity extends AppCompatActivity {

    private MediaPlayer player;
    private ImageButton btnPlay, btnNext, btnPrev;
    private SeekBar seekBar;
    private ImageView imgPlayer;
    private TextView txtTitle, txtArtist;
    private List<SongModel> songList;
    private int position;

    private Handler handler = new Handler();
    private Runnable runnable;
    private Animation rotateAnim;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        // 1. Ánh xạ
        imgPlayer = findViewById(R.id.imgPlayer);
        txtTitle = findViewById(R.id.txtPlayerTitle);
        txtArtist = findViewById(R.id.txtPlayerArtist);
        btnPlay = findViewById(R.id.btnPlayPause);
        btnNext = findViewById(R.id.btnNext);
        btnPrev = findViewById(R.id.btnPrevious);
        seekBar = findViewById(R.id.seekBar);

        // 2. Nhận dữ liệu danh sách
        songList = (List<SongModel>) getIntent().getSerializableExtra("list");
        position = getIntent().getIntExtra("position", 0);

        rotateAnim = AnimationUtils.loadAnimation(this, R.anim.rotate);

        // 3. Bắt đầu bài hát đầu tiên
        initPlayer(position);

        // 4. Sự kiện nút bấm
        btnPlay.setOnClickListener(v -> handlePlayPause());

        btnNext.setOnClickListener(v -> {
            position = (position + 1) % songList.size(); // Chuyển bài kế tiếp
            initPlayer(position);
        });

        btnPrev.setOnClickListener(v -> {
            position = (position > 0) ? position - 1 : songList.size() - 1; // Quay lại bài trước
            initPlayer(position);
        });

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar sb, int p, boolean fromUser) {
                if (fromUser && player != null) player.seekTo(p);
            }
            @Override
            public void onStartTrackingTouch(SeekBar sb) {}
            @Override
            public void onStopTrackingTouch(SeekBar sb) {}
        });
    }

    private void initPlayer(int pos) {
        if (player != null) {
            player.release();
            handler.removeCallbacks(runnable);
        }

        SongModel s = songList.get(pos);
        txtTitle.setText(s.title);
        txtArtist.setText(s.artist.name);
        Glide.with(this).load(s.album.cover).into(imgPlayer);

        player = new MediaPlayer();
        try {
            player.setDataSource(s.url);
            player.prepareAsync();
            player.setOnPreparedListener(mp -> {
                seekBar.setMax(mp.getDuration());
                mp.start();
                btnPlay.setImageResource(android.R.drawable.ic_media_pause);
                imgPlayer.startAnimation(rotateAnim);
                updateSeekBar();
            });
            // Tự động chuyển bài khi hết nhạc
            player.setOnCompletionListener(mp -> btnNext.performClick());
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void handlePlayPause() {
        if (player.isPlaying()) {
            player.pause();
            btnPlay.setImageResource(android.R.drawable.ic_media_play);
            imgPlayer.clearAnimation();
        } else {
            player.start();
            btnPlay.setImageResource(android.R.drawable.ic_media_pause);
            imgPlayer.startAnimation(rotateAnim);
            updateSeekBar();
        }
    }

    private void updateSeekBar() {
        if (player != null && player.isPlaying()) {
            seekBar.setProgress(player.getCurrentPosition());
            runnable = this::updateSeekBar;
            handler.postDelayed(runnable, 1000);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (player != null) player.release();
        handler.removeCallbacks(runnable);
    }
}