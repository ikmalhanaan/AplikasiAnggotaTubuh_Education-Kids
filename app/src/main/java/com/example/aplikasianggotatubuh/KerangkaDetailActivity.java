package com.example.aplikasianggotatubuh;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class KerangkaDetailActivity extends AppCompatActivity {

    private ImageView boardImage;
    private ImageView[] tulangImages;
    private ImageButton buttonBack; // Tombol Back
    private ImageButton buttonSkip; // Tombol Skip

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kerangka_detail);

        boardImage = findViewById(R.id.boardImage);
        buttonBack = findViewById(R.id.buttonBack);
        buttonSkip = findViewById(R.id.buttonSkip); // Menemukan tombol skip

        // Array berisi semua ID ImageView tulang
        tulangImages = new ImageView[] {
                findViewById(R.id.Dahi),
                findViewById(R.id.TulangRahang),
                findViewById(R.id.TulangSelangka),
                findViewById(R.id.TulangLengan),
                findViewById(R.id.Tulang_Paha),
                findViewById(R.id.TulangTempurung),
                findViewById(R.id.TulangKering),
                findViewById(R.id.TulangRahangBawah),
                findViewById(R.id.TulangRusuk),
                findViewById(R.id.TulangDada),
                findViewById(R.id.TulangPinggul),
                findViewById(R.id.TulangDuduk),
                findViewById(R.id.TulangBetis)
        };

        // Sembunyikan semua tulang di awal
        for (ImageView tulang : tulangImages) {
            tulang.setAlpha(0f); // Tidak terlihat
        }

        // Mulai animasi slide down untuk board
        animateBoardSlideDown();

        // Atur onClickListener untuk buttonBack
        buttonBack.setOnClickListener(v -> {
            Intent intent = new Intent(KerangkaDetailActivity.this, KerangkaActivity.class);
            startActivity(intent);
            finish(); // Tutup aktivitas saat ini
        });

        // Atur onClickListener untuk buttonSkip
        buttonSkip.setOnClickListener(v -> {
            // Langsung tampilkan semua tulang tanpa animasi fade-in
            showAllBonesImmediately();
        });
    }

    private void animateBoardSlideDown() {
        // Animasi slide down untuk boardImage
        ObjectAnimator slideDown = ObjectAnimator.ofFloat(boardImage, "translationY", -500f, 0f);
        slideDown.setDuration(1000); // Durasi 1 detik

        // Setelah slide down selesai, mulai animasi tulang
        slideDown.addListener(new android.animation.AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(android.animation.Animator animation) {
                super.onAnimationEnd(animation);
                animateTulangImagesSequentially(); // Mulai animasi fade in tulang satu per satu
            }
        });

        slideDown.start();
    }

    private void animateTulangImagesSequentially() {
        Handler handler = new Handler();
        int delay = 0; // Waktu awal delay

        for (int i = 0; i < tulangImages.length; i++) {
            final ImageView tulang = tulangImages[i];
            delay += 3000; // Tambahkan delay 3 detik untuk setiap tulang

            handler.postDelayed(() -> {
                // Animasi fade in untuk setiap tulang
                ObjectAnimator fadeIn = ObjectAnimator.ofFloat(tulang, "alpha", 0f, 1f);
                fadeIn.setDuration(1500); // Durasi fade in 1,5 detik
                fadeIn.start();
            }, delay);
        }
    }

    // Method untuk menampilkan semua tulang secara langsung tanpa animasi fade-in
    private void showAllBonesImmediately() {
        for (ImageView tulang : tulangImages) {
            tulang.setAlpha(1f); // Tampilkan tulang tanpa animasi
        }
    }
}
