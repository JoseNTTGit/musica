package com.example.mp0489_nf02_rodriguezgutierrez_josemanuel_v2;

import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;
import java.util.ArrayList;

public class ReproductorActivity extends AppCompatActivity {

    private DataBaseSQL db;
    private MediaPlayer mediaPlayer;
    private String audioUrl = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        db = new DataBaseSQL(this);
        setContentView(R.layout.activity_reproductor);

        TextView tituloAudio = findViewById(R.id.text_titulo_audio_reproductor);
        TextView urlAudio = findViewById(R.id.text_url_audio_reproductor);
        Button botonPlay = findViewById(R.id.boton_play_reproductor);
        Button botonPause = findViewById(R.id.boton_pause_reproductor);
        Button botonStop = findViewById(R.id.boton_stop_reproductor);
        Button botonVolver = findViewById(R.id.boton_volver_reproductor);

        int id = getIntent().getIntExtra("id", -1);
        ArrayList<String> audioObtenido = db.getAudio(id);

        if (audioObtenido.size() == 3) {
            tituloAudio.setText(audioObtenido.get(1));
            urlAudio.setText(audioObtenido.get(2));
            audioUrl = audioObtenido.get(2);
        }

        botonPlay.setOnClickListener(v -> reproducirAudio());

        botonPause.setOnClickListener(v -> {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            }
        });

        botonStop.setOnClickListener(v -> pararAudio());

        botonVolver.setOnClickListener(v -> {
            pararAudio();
            finish();
        });
    }

    private void reproducirAudio() {
        if (audioUrl.isEmpty()) {
            Toast.makeText(this, getString(R.string.imposible_reproducir), Toast.LENGTH_SHORT).show();
            return;
        }

        pararAudio();
        mediaPlayer = new MediaPlayer();

        try {
            mediaPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
            mediaPlayer.setDataSource(audioUrl);
            mediaPlayer.prepareAsync();
            mediaPlayer.setOnPreparedListener(MediaPlayer::start);
        } catch (IOException e) {
            Toast.makeText(this, getString(R.string.imposible_reproducir), Toast.LENGTH_SHORT).show();
            pararAudio();
        }
    }

    private void pararAudio() {
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        pararAudio();
    }
}
