package com.example.todoapp;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private List<Task> tasks = new ArrayList<>();
    private TaskAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        loadTasks();

        RecyclerView recyclerView = findViewById(R.id.recyclerViewTasks);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TaskAdapter(tasks, this::saveTasks);
        recyclerView.setAdapter(adapter);

        EditText editText = findViewById(R.id.editTextTask);
        Button addButton = findViewById(R.id.buttonAdd);

        addButton.setOnClickListener(v -> {
            String text = editText.getText().toString().trim();
            if (!text.isEmpty()) {
                tasks.add(new Task(text));
                adapter.notifyItemInserted(tasks.size() - 1);
                saveTasks();
                editText.setText("");
            }
        });
    }

    private void saveTasks() {
        SharedPreferences prefs = getSharedPreferences("todo_prefs", Context.MODE_PRIVATE);
        JSONArray jsonArray = new JSONArray();
        try {
            for (Task task : tasks) {
                JSONObject obj = new JSONObject();
                obj.put("id", task.getId());
                obj.put("text", task.getText());
                obj.put("isCompleted", task.isCompleted());
                jsonArray.put(obj);
            }
            prefs.edit().putString("tasks", jsonArray.toString()).apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadTasks() {
        SharedPreferences prefs = getSharedPreferences("todo_prefs", Context.MODE_PRIVATE);
        String json = prefs.getString("tasks", "[]");
        try {
            JSONArray jsonArray = new JSONArray(json);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                Task task = new Task(obj.getString("text"));
                task.setId(obj.getLong("id"));
                task.setCompleted(obj.getBoolean("isCompleted"));
                tasks.add(task);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}