package com.example.todoapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.*;

import java.util.HashMap;

public class AddTaskActivity extends AppCompatActivity {

    EditText title, description;
    Button save;

    String BASE_URL = "https://noted-game-unicorn.ngrok-free.app/";
    int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        userId = getSharedPreferences("user", MODE_PRIVATE).getInt("user_id", -1);

        title = findViewById(R.id.title);
        description = findViewById(R.id.description);
        save = findViewById(R.id.saveBtn);

        save.setOnClickListener(v -> saveTask());
    }

    void saveTask() {
        new Thread(() -> {
            try {
                HashMap<String, String> map = new HashMap<>();
                map.put("user_id", String.valueOf(userId));
                map.put("title", title.getText().toString());
                map.put("description", description.getText().toString());

                ApiRequest.POST(BASE_URL + "addTask.php", map);

                runOnUiThread(this::finish);

            } catch (Exception ignored) {}
        }).start();
    }
}
