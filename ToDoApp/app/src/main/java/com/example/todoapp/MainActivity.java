package com.example.todoapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager; // ← ДОБАВИТЬ ЭТО!

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<Task> tasks = new ArrayList<>();
    TaskAdapter adapter;

    RecyclerView recycler;
    int userId;

    String BASE_URL = "https://noted-game-unicorn.ngrok-free.app/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        userId = getSharedPreferences("user", MODE_PRIVATE).getInt("user_id", -1);

        if (userId == -1) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        recycler = findViewById(R.id.recyclerView);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TaskAdapter(this, tasks);
        recycler.setAdapter(adapter);

        findViewById(R.id.addBtn).setOnClickListener(v ->
                startActivity(new Intent(this, AddTaskActivity.class)));

        // 🟦 Кнопка выхода
        findViewById(R.id.logoutBtn).setOnClickListener(v -> logout());

        loadTasks();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTasks();
    }

    void loadTasks() {
        new Thread(() -> {
            try {
                String res = ApiRequest.GET(BASE_URL + "getTasks.php?user_id=" + userId);
                JSONArray arr = new JSONArray(res);

                tasks.clear();
                for (int i = 0; i < arr.length(); i++) {
                    JSONObject o = arr.getJSONObject(i);
                    tasks.add(new Task(
                            o.getInt("id"),
                            o.getString("title"),
                            o.getString("description")
                    ));
                }

                runOnUiThread(() -> adapter.notifyDataSetChanged());

            } catch (Exception e) {
                e.printStackTrace(); // Лог в Logcat

                runOnUiThread(() ->
                        Toast.makeText(this, "Ошибка: " + e.getMessage(), Toast.LENGTH_LONG).show());
            }

        }).start();
    }

    void logout() {
        getSharedPreferences("user", MODE_PRIVATE)
                .edit()
                .remove("user_id")
                .apply();

        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }
}
