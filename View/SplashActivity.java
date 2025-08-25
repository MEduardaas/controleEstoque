package com.mariaeduarda.controleestoque.View;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.mariaeduarda.controleestoque.R;

public class SplashActivity extends AppCompatActivity {

    public static final int TIME_OUT_SPLASH = 2000;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);

        comutartelaSplash();
    }
    private void comutartelaSplash() {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent telaLogin = new Intent(SplashActivity.this, RegistroActivity.class);
                startActivity(telaLogin);
                finish();
            }
        }, TIME_OUT_SPLASH);
    }
}
