package com.example.aplikasianggotatubuh;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import android.view.WindowManager;
import android.view.View;

public class MainActivity extends AppCompatActivity {

    private ImageView imageView2, imageView3, leftCharacter, imageView4;
    private ImageButton buttonMusic, buttonInfo, buttonQuestion, buttonPlay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);

        setContentView(R.layout.activity_main);

        imageView2 = findViewById(R.id.imageView2);
        imageView3 = findViewById(R.id.imageView3);
        leftCharacter = findViewById(R.id.leftCharacter);
        imageView4 = findViewById(R.id.imageView4);

        buttonMusic = findViewById(R.id.button_music);
        buttonInfo = findViewById(R.id.button_info);
        buttonQuestion = findViewById(R.id.button_question);
        buttonPlay = findViewById(R.id.button_play);

        // Load animasi
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);
        Animation slideInLeft = AnimationUtils.loadAnimation(this, R.anim.slide_in_left);

        // Terapkan animasi pada ImageView dan ImageButton
        imageView2.startAnimation(slideInLeft);
        imageView3.startAnimation(fadeIn);
        leftCharacter.startAnimation(slideInLeft);
        imageView4.startAnimation(fadeIn);

        buttonMusic.startAnimation(fadeIn);
        buttonInfo.startAnimation(fadeIn);
        buttonQuestion.startAnimation(fadeIn);
        buttonPlay.startAnimation(slideInLeft);

        // Set OnClickListener untuk membuka activity yang berbeda
        buttonInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, InfoActivity.class);
                startActivity(intent);
            }
        });

        buttonQuestion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, QuestionActivity.class);
                startActivity(intent);
            }
        });

        buttonPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, Dashboard.class);
                startActivity(intent);
            }
        });
    }
}
