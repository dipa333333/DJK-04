package com.example.rekapbk;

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

        imgLogo.setTranslationY(50f);
        tvText.setTranslationY(50f);

        imgLogo.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(1000)
                .setInterpolator(new DecelerateInterpolator())
                .start();

        tvText.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(1000)
                .setStartDelay(200)
                .setInterpolator(new DecelerateInterpolator())
                .start();

        tvFooter.animate()
                .alpha(1f)
                .setDuration(1000)
                .setStartDelay(500)
                .start();


        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        }, 3000);
    }
}