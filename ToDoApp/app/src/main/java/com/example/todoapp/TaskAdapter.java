package com.example.todoapp;

import android.content.*;
import android.view.*;
import android.widget.*;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.ViewHolder> {

    Context context;
    ArrayList<Task> list;

    public TaskAdapter(Context context, ArrayList<Task> list){
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_task, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int pos) {
        Task t = list.get(pos);
        h.title.setText(t.title);

        h.itemView.setOnClickListener(v -> {
            Intent i = new Intent(context, EditTaskActivity.class);
            i.putExtra("id", t.id);
            i.putExtra("title", t.title);
            i.putExtra("description", t.description);
            context.startActivity(i);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title;
        public ViewHolder(@NonNull View v) {
            super(v);
            title = v.findViewById(R.id.taskTitle);
        }
    }
}
