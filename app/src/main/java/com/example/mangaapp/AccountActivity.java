package com.example.mangaapp;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class AccountActivity extends AppCompatActivity {

    TextView btnBack;
    EditText edtName, edtEmail, edtCurrentPassword, edtNewPassword, edtConfirmPassword;
    CardView btnSaveName, btnSavePassword, btnBackBottom;
    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_account);

        preferences = getSharedPreferences("USER_FILE", MODE_PRIVATE);

        btnBack            = findViewById(R.id.btnBack);
        edtName            = findViewById(R.id.edtName);
        edtEmail           = findViewById(R.id.edtEmail);
        edtCurrentPassword = findViewById(R.id.edtCurrentPassword);
        edtNewPassword     = findViewById(R.id.edtNewPassword);
        edtConfirmPassword = findViewById(R.id.edtConfirmPassword);
        btnSaveName        = findViewById(R.id.btnSaveName);
        btnSavePassword    = findViewById(R.id.btnSavePassword);
        btnBackBottom      = findViewById(R.id.btnBackBottom); // ← THÊM DÒNG NÀY

        // Set hint color bằng Java
        int hintColor = Color.parseColor("#666666");
        edtName.setHintTextColor(hintColor);
        edtEmail.setHintTextColor(hintColor);
        edtCurrentPassword.setHintTextColor(hintColor);
        edtNewPassword.setHintTextColor(hintColor);
        edtConfirmPassword.setHintTextColor(hintColor);

        // Load thông tin hiện tại
        edtName.setText(preferences.getString("name", ""));
        edtEmail.setText(preferences.getString("email", ""));

        // Nút back
        btnBack.setClickable(true);
        btnBack.setFocusable(true);
        btnBack.setOnClickListener(v -> onBackPressed());

        if (btnBackBottom != null) {
            btnBackBottom.setOnClickListener(v -> onBackPressed());
        }

        // Lưu tên / email
        btnSaveName.setOnClickListener(v -> {
            String name  = edtName.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(email)) {
                Toast.makeText(this, "Vui lòng điền đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }
            preferences.edit()
                    .putString("name", name)
                    .putString("email", email)
                    .apply();
            Toast.makeText(this, "Đã cập nhật thông tin", Toast.LENGTH_SHORT).show();
        });

        // Đổi mật khẩu
        btnSavePassword.setOnClickListener(v -> {
            String current   = edtCurrentPassword.getText().toString().trim();
            String newPass   = edtNewPassword.getText().toString().trim();
            String confirm   = edtConfirmPassword.getText().toString().trim();
            String savedPass = preferences.getString("password", "");

            if (TextUtils.isEmpty(current) || TextUtils.isEmpty(newPass) || TextUtils.isEmpty(confirm)) {
                Toast.makeText(this, "Vui lòng điền đầy đủ mật khẩu", Toast.LENGTH_SHORT).show();
                return;
            }
            if (!current.equals(savedPass)) {
                Toast.makeText(this, "Mật khẩu hiện tại không đúng", Toast.LENGTH_SHORT).show();
                return;
            }
            if (!newPass.equals(confirm)) {
                Toast.makeText(this, "Mật khẩu mới không khớp", Toast.LENGTH_SHORT).show();
                return;
            }
            if (newPass.length() < 6) {
                Toast.makeText(this, "Mật khẩu phải có ít nhất 6 ký tự", Toast.LENGTH_SHORT).show();
                return;
            }
            preferences.edit().putString("password", newPass).apply();
            edtCurrentPassword.setText("");
            edtNewPassword.setText("");
            edtConfirmPassword.setText("");
            Toast.makeText(this, "Đổi mật khẩu thành công", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
}