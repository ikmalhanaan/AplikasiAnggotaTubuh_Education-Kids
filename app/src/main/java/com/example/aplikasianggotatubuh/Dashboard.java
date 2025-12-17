package com.example.aplikasianggotatubuh;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import android.animation.ObjectAnimator;

public class Dashboard extends AppCompatActivity {

    private ImageView titleGif;
    private ImageButton kerangkaKotak, organKotak, tubuhKotak, buttonBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Inisialisasi elemen
        titleGif = findViewById(R.id.titleGif);
        kerangkaKotak = findViewById(R.id.kerangkaKotak);
        organKotak = findViewById(R.id.organKotak);
        tubuhKotak = findViewById(R.id.tubuhKotak);
        buttonBack = findViewById(R.id.buttonBack);

        // Animasi GIF Title (Muncul setelah MainActivity)
        new Handler().postDelayed(() -> {
            titleGif.setVisibility(View.VISIBLE);
            Glide.with(this).load(R.drawable.title_gif).into(titleGif); // Pastikan title_gif adalah file GIF valid
        }, 500); // Delay 500ms

        // Set listener untuk kotak tombol
        setButtonClickListener(kerangkaKotak, KerangkaActivity.class);
        setButtonClickListener(organKotak, OrganActivity.class);
        setButtonClickListener(tubuhKotak, TubuhActivity.class);

        // Tombol Kembali
        buttonBack.setOnClickListener(v -> {
            Intent intent = new Intent(Dashboard.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }

    // Fungsi untuk menambahkan animasi klik pada tombol
    private void setButtonClickListener(ImageButton button, Class<?> activityClass) {
        button.setOnClickListener(v -> {
            // Mencegah klik ganda
            button.setEnabled(false);

            // Animasi saat tombol ditekan
            animateButtonClick(button);

            // Pindah ke aktivitas berikutnya setelah animasi selesai
            button.postDelayed(() -> {
                Intent intent = new Intent(Dashboard.this, activityClass);
                startActivity(intent);

                // Mengaktifkan kembali tombol setelah aktivitas dibuka
                button.setEnabled(true);
            }, 300); // Delay untuk animasi
        });
    }

    // Fungsi untuk membuat animasi klik
    private void animateButtonClick(ImageButton button) {
        // Animasi scaleX dan scaleY
        button.setScaleX(0.9f);
        button.setScaleY(0.9f);

        // Delay untuk memberikan efek transisi
        new Handler().postDelayed(() -> {
            button.setScaleX(1f);
            button.setScaleY(1f);
        }, 150); // Delay animasi
    }

    // Fungsi khusus untuk tombol kerangkaKotak
    private void setKerangkaButtonClick() {
        kerangkaKotak.setOnClickListener(v -> {
            kerangkaKotak.setScaleX(0.9f);
            kerangkaKotak.setScaleY(0.9f);
            kerangkaKotak.postDelayed(() -> {
                kerangkaKotak.setScaleX(1f);
                kerangkaKotak.setScaleY(1f);
                startActivity(new Intent(Dashboard.this, KerangkaActivity.class));
            }, 150); // Delay untuk animasi
        });
    }

    // Fungsi khusus untuk tombol organKotak
    private void setOrganButtonClick() {
        organKotak.setOnClickListener(v -> {
            organKotak.setScaleX(0.9f);
            organKotak.setScaleY(0.9f);
            organKotak.postDelayed(() -> {
                organKotak.setScaleX(1f);
                organKotak.setScaleY(1f);
                startActivity(new Intent(Dashboard.this, OrganActivity.class));
            }, 150); // Delay untuk animasi
        });
    }

    // Fungsi khusus untuk tombol tubuhKotak
    private void setTubuhButtonClick() {
        tubuhKotak.setOnClickListener(v -> {
            tubuhKotak.setScaleX(0.9f);
            tubuhKotak.setScaleY(0.9f);
            tubuhKotak.postDelayed(() -> {
                tubuhKotak.setScaleX(1f);
                tubuhKotak.setScaleY(1f);
                startActivity(new Intent(Dashboard.this, TubuhActivity.class));
            }, 150); // Delay untuk animasi
        });
    }
}