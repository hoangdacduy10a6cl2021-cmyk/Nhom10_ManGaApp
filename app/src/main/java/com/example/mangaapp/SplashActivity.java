package com.example.mangaapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        preferences =
                getSharedPreferences(
                        "USER_FILE",
                        MODE_PRIVATE
                );

        new Handler().postDelayed(() -> {

            boolean isLogin =
                    preferences.getBoolean(
                            "isLogin",
                            false
                    );

            Intent intent;

            if(isLogin){

                intent =
                        new Intent(
                                SplashActivity.this,
                                MainActivity.class
                        );

            }else{

                intent =
                        new Intent(
                                SplashActivity.this,
                                LoginActivity.class
                        );
            }

            startActivity(intent);
            finish();

        }, 2500);
    }
}