package com.example.todoapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.*;

import java.util.HashMap;

public class EditTaskActivity extends AppCompatActivity {

    EditText title, description;
    Button save, deleteBtn;

    String BASE_URL = "https://noted-game-unicorn.ngrok-free.app/";
    int taskId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_task);

        title = findViewById(R.id.title);
        description = findViewById(R.id.description);
        save = findViewById(R.id.saveBtn);
        deleteBtn = findViewById(R.id.deleteBtn);

        taskId = getIntent().getIntExtra("id", -1);
        title.setText(getIntent().getStringExtra("title"));
        description.setText(getIntent().getStringExtra("description"));

        save.setOnClickListener(v -> updateTask());
        deleteBtn.setOnClickListener(v -> deleteTask());
    }

    void updateTask() {
        new Thread(() -> {
            try {
                HashMap<String, String> map = new HashMap<>();
                map.put("id", String.valueOf(taskId));
                map.put("title", title.getText().toString());
                map.put("description", description.getText().toString());

                ApiRequest.POST(BASE_URL + "editTask.php", map);

                runOnUiThread(this::finish);

            } catch (Exception ignored) {}
        }).start();
    }

    void deleteTask() {
        new Thread(() -> {
            try {
                HashMap<String, String> map = new HashMap<>();
                map.put("id", String.valueOf(taskId));

                ApiRequest.POST(BASE_URL + "deleteTask.php", map);

                runOnUiThread(this::finish);

            } catch (Exception ignored) {}
        }).start();
    }
}
