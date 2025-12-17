package com.example.aplikasianggotatubuh;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import android.widget.ImageView;

public class SplashScreenActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);

        ImageView gifImageView = findViewById(R.id.gifImageView);

        // Menampilkan GIF menggunakan Glide
        Glide.with(this).asGif().load(R.drawable.splash).into(gifImageView);

        // Menunda splash screen selama 3 detik sebelum beralih ke MainActivity
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Pindah ke MainActivity
                Intent intent = new Intent(SplashScreenActivity.this, MainActivity.class);
                startActivity(intent);
                finish();

                getSupportActionBar().hide();
            }
        }, 5000); // 3000 ms = 3 detik
    }
}
