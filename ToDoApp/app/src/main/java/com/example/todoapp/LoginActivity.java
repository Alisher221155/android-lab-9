package com.example.todoapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;

import org.json.JSONObject;

import java.util.HashMap;

public class LoginActivity extends AppCompatActivity {

    EditText email, password;
    Button loginBtn, toRegisterBtn;
    String BASE_URL = "https://noted-game-unicorn.ngrok-free.app/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        int savedId = getSharedPreferences("user", MODE_PRIVATE)
                .getInt("user_id", -1);

        if (savedId != -1) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
            return;
        }


        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        loginBtn = findViewById(R.id.loginBtn);
        toRegisterBtn = findViewById(R.id.toRegisterBtn);

        toRegisterBtn.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));

        loginBtn.setOnClickListener(v -> login());
    }

    void login() {
        new Thread(() -> {
            try {
                HashMap<String, String> data = new HashMap<>();
                data.put("email", email.getText().toString());
                data.put("password", password.getText().toString());

                String res = ApiRequest.POST(BASE_URL + "login.php", data);
                JSONObject json = new JSONObject(res);

                if (json.getBoolean("success")) {
                    int userId = json.getInt("user_id");

                    getSharedPreferences("user", MODE_PRIVATE)
                            .edit()
                            .putInt("user_id", userId)
                            .apply();

                    runOnUiThread(() ->
                            startActivity(new Intent(this, MainActivity.class)));
                } else {
                    runOnUiThread(() ->
                            Toast.makeText(this, "Неверные данные", Toast.LENGTH_SHORT).show());
                }

            } catch (Exception e) {
                runOnUiThread(() ->
                        Toast.makeText(this, "Ошибка подключения", Toast.LENGTH_SHORT).show());
            }
        }).start();
    }
}
