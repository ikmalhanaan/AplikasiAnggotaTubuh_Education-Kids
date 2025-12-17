package com.example.aplikasianggotatubuh;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class OrganActivity extends AppCompatActivity {

    private ImageView imgDoctor;
    private ImageButton imgKertas;
    private ImageButton buttonBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_organ);

        // Referensi elemen
        imgDoctor = findViewById(R.id.img_dokter);
        imgKertas = findViewById(R.id.img_kertas);
        buttonBack = findViewById(R.id.buttonBack);

        // Load animasi
        Animation slideInLeft = AnimationUtils.loadAnimation(this, R.anim.slide_in_left);
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        // Jalankan animasi
        imgDoctor.startAnimation(slideInLeft);
        imgKertas.startAnimation(fadeIn);

        // Klik listener untuk img_kertas
        imgKertas.setOnClickListener(view -> {
            Intent intent = new Intent(OrganActivity.this, DetailOrganActivity.class);
            startActivity(intent);
        });

        // Klik listener untuk buttonBack
        buttonBack.setOnClickListener(v -> {
            Intent intent = new Intent(OrganActivity.this, Dashboard.class);
            startActivity(intent);
            finish(); // Menutup aktivitas saat ini
        });
        // Klik listener untuk img_kertas
        imgKertas.setOnClickListener(view -> {
            Intent intent = new Intent(OrganActivity.this, DetailOrganActivity.class);
            startActivity(intent);
        });
    }
}
