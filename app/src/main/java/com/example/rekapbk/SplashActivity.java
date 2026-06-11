package com.example.rekapbk; // Pastikan package ini sesuai dengan punyamu

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        ImageView imgLogo = findViewById(R.id.imgLogoSplash);
        TextView tvText = findViewById(R.id.tvTextSplash);
        TextView tvFooter = findViewById(R.id.tvFooterSplash);

        // --- MENGATUR ANIMASI ---
        // Geser posisi awal agak ke bawah sedikit (50 pixel)
        imgLogo.setTranslationY(50f);
        tvText.setTranslationY(50f);

        // Jalankan animasi: Munculkan (alpha 1) dan geser ke atas ke posisi asli (translationY 0)
        imgLogo.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(1000) // Durasi animasi 1 detik
                .setInterpolator(new DecelerateInterpolator())
                .start();

        tvText.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(1000)
                .setStartDelay(200) // Mulai animasi setelah logo jalan sedikit (delay 0.2 detik)
                .setInterpolator(new DecelerateInterpolator())
                .start();

        tvFooter.animate()
                .alpha(1f)
                .setDuration(1000)
                .setStartDelay(500)
                .start();

        // --- TIMER UNTUK PINDAH HALAMAN ---
        // Pindah otomatis ke LoginActivity setelah 3 detik
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
            startActivity(intent);
            finish(); // Tutup Splash Screen agar tidak bisa di-back
        }, 3000); // 3000 milliseconds = 3 detik
    }
}