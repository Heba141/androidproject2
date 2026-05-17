package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    Button addBtn;

    DatabaseHelper databaseHelper;
    ArrayList<Note> notes;

    NoteAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        addBtn = findViewById(R.id.addBtn);

        databaseHelper = new DatabaseHelper(this);

        notes = databaseHelper.getAllNotes();

        adapter = new NoteAdapter(notes);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this));

        recyclerView.setAdapter(adapter);

        addBtn.setOnClickListener(v -> {

            Intent intent =
                    new Intent(MainActivity.this,
                            AddNoteActivity.class);

            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        notes.clear();
        notes.addAll(databaseHelper.getAllNotes());

        adapter.notifyDataSetChanged();
    }
}