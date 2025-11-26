package com.example.todoapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.*;

import java.util.HashMap;

public class RegisterActivity extends AppCompatActivity {

    EditText name, email, password;
    Button registerBtn;

    String BASE_URL = "https://noted-game-unicorn.ngrok-free.app/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        registerBtn = findViewById(R.id.registerBtn);

        registerBtn.setOnClickListener(v -> register());
    }

    void register() {
        new Thread(() -> {
            try {
                HashMap<String, String> map = new HashMap<>();
                map.put("name", name.getText().toString());
                map.put("email", email.getText().toString());
                map.put("password", password.getText().toString());

                ApiRequest.POST(BASE_URL + "signup.php", map);

                runOnUiThread(() ->
                        Toast.makeText(this, "Готово! Теперь войдите", Toast.LENGTH_SHORT).show());

                finish();

            } catch (Exception e) {
                runOnUiThread(() ->
                        Toast.makeText(this, "Ошибка!", Toast.LENGTH_SHORT).show());
            }
        }).start();
    }
}
