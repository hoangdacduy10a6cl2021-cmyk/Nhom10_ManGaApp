package com.example.mangaapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText edtName, edtEmail, edtPassword;
    Button btnRegister;
    TextView txtLogin;

    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        edtName = findViewById(R.id.edtName);
        edtEmail = findViewById(R.id.edtEmail);
        edtPassword = findViewById(R.id.edtPassword);

        btnRegister = findViewById(R.id.btnRegister);
        txtLogin = findViewById(R.id.txtLogin);

        preferences =
                getSharedPreferences(
                        "USER_FILE",
                        MODE_PRIVATE
                );

        btnRegister.setOnClickListener(v -> {

            String name =
                    edtName.getText().toString();

            String email =
                    edtEmail.getText().toString();

            String password =
                    edtPassword.getText().toString();

            if(name.isEmpty()
                    || email.isEmpty()
                    || password.isEmpty()) {

                Toast.makeText(
                        this,
                        "Nhập đầy đủ thông tin",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            SharedPreferences.Editor editor =
                    preferences.edit();

            editor.putString("name", name);
            editor.putString("email", email);
            editor.putString("password", password);

            editor.apply();

            Toast.makeText(
                    this,
                    "Đăng ký thành công",
                    Toast.LENGTH_SHORT
            ).show();

            startActivity(
                    new Intent(
                            RegisterActivity.this,
                            LoginActivity.class
                    )
            );

            finish();
        });

        txtLogin.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            RegisterActivity.this,
                            LoginActivity.class
                    )
            );

            finish();
        });
    }
}