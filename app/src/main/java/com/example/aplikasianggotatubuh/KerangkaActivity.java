package com.example.aplikasianggotatubuh;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class KerangkaActivity extends AppCompatActivity {

    private ImageView characterImage;
    private ImageButton boardImage, buttonBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kerangka);

        // Inisialisasi elemen
        characterImage = findViewById(R.id.characterImage);
        boardImage = findViewById(R.id.boardImage);
        buttonBack = findViewById(R.id.buttonBack);

        // Tambahkan animasi untuk karakter (fade in)
        Animation fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.fade_in);
        characterImage.startAnimation(fadeInAnimation);

        // Tambahkan animasi untuk papan tulis (slide down)
        Animation slideDownAnimation = AnimationUtils.loadAnimation(this, R.anim.slide_down);
        boardImage.startAnimation(slideDownAnimation);

        // Navigasi ketika papan tulis diklik
        boardImage.setOnClickListener(v -> {
            Intent intent = new Intent(KerangkaActivity.this, KerangkaDetailActivity.class);
            startActivity(intent);
        });

        // Kembali ke halaman sebelumnya ketika tombol kembali diklik
        buttonBack.setOnClickListener(v -> {
            Intent intent = new Intent(KerangkaActivity.this, Dashboard.class);
            startActivity(intent);
            finish();
        });
    }
}
