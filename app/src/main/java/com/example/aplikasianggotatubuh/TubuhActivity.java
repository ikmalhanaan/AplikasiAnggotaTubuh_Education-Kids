package com.example.aplikasianggotatubuh;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class TubuhActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tubuh);

        // Inisialisasi elemen-elemen dari layout
        ImageButton karakterButton = findViewById(R.id.karakter);
        ImageButton buttonBack = findViewById(R.id.buttonBack); // Tombol kembali
        ImageView imageTeacher = findViewById(R.id.ImageTeacher);

        // Load animasi dari folder res/anim
        Animation fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.fade_in);
        Animation bounceAnimation = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        // Terapkan animasi ke elemen-elemen
        karakterButton.startAnimation(fadeInAnimation);
        imageTeacher.startAnimation(fadeInAnimation);

        // Menambahkan listener untuk klik pada ImageButton karakter
        karakterButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Intent untuk membuka DetailActivity
                Intent intent = new Intent(TubuhActivity.this, DetailActivityTubuh.class);
                startActivity(intent);
            }
        });

        // Menambahkan listener untuk klik pada buttonBack
        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(TubuhActivity.this, Dashboard.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
