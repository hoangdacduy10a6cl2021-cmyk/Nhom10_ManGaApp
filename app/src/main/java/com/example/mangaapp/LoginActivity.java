package com.example.mangaapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText edtEmail, edtPassword;
    Button btnLogin;
    TextView txtRegister;

    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edtEmail = findViewById(R.id.edtEmail);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);
        txtRegister = findViewById(R.id.txtRegister);

        preferences =
                getSharedPreferences(
                        "USER_FILE",
                        MODE_PRIVATE
                );
        boolean isLogin =
                preferences.getBoolean(
                        "isLogin",
                        false
                );

        if(isLogin){

            startActivity(
                    new Intent(
                            LoginActivity.this,
                            MainActivity.class
                    )
            );

            finish();
        }

        btnLogin.setOnClickListener(v -> {

            String email =
                    edtEmail.getText().toString();

            String password =
                    edtPassword.getText().toString();

            String savedEmail =
                    preferences.getString(
                            "email",
                            ""
                    );

            String savedPassword =
                    preferences.getString(
                            "password",
                            ""
                    );

            if(email.equals(savedEmail)
                    && password.equals(savedPassword)) {

                Toast.makeText(
                        this,
                        "Đăng nhập thành công",
                        Toast.LENGTH_SHORT
                ).show();
                SharedPreferences.Editor editor =
                        preferences.edit();

                editor.putBoolean(
                        "isLogin",
                        true
                );

                editor.apply();

                startActivity(
                        new Intent(
                                LoginActivity.this,
                                MainActivity.class
                        )
                );

                finish();

            } else {

                Toast.makeText(
                        this,
                        "Sai tài khoản hoặc mật khẩu",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        txtRegister.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            LoginActivity.this,
                            RegisterActivity.class
                    )
            );
        });
    }
}