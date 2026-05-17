package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddNoteActivity extends AppCompatActivity {

    EditText titleEdit, contentEdit;
    Button saveBtn;

    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        titleEdit = findViewById(R.id.titleEdit);
        contentEdit = findViewById(R.id.contentEdit);
        saveBtn = findViewById(R.id.saveBtn);

        databaseHelper = new DatabaseHelper(this);

        saveBtn.setOnClickListener(v -> {

            String title = titleEdit.getText().toString();
            String content = contentEdit.getText().toString();

            databaseHelper.insertNote(title, content);

            Toast.makeText(this,
                    "Note Saved",
                    Toast.LENGTH_SHORT).show();

            finish();
        });
    }
}