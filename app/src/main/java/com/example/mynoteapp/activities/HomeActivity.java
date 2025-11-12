package com.example.mynoteapp.activities;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mynoteapp.R;
import com.example.mynoteapp.adapters.NoteAdapter;
import com.example.mynoteapp.models.Note;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {
    RecyclerView rvNotes;
    FloatingActionButton fabAdd;
    NoteAdapter adapter;
    List<Note> noteList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        rvNotes = findViewById(R.id.rvNotes);
        fabAdd = findViewById(R.id.fabAddNote);

        adapter = new NoteAdapter(noteList);
        rvNotes.setLayoutManager(new LinearLayoutManager(this));
        rvNotes.setAdapter(adapter);

        fabAdd.setOnClickListener(v -> showAddNoteDialog());
    }

    private void showAddNoteDialog() {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_note, null);
        EditText etTitle = dialogView.findViewById(R.id.etNoteTitle);
        EditText etContent = dialogView.findViewById(R.id.etNoteContent);

        new AlertDialog.Builder(this)
                .setTitle("Thêm ghi chú")
                .setView(dialogView)
                .setPositiveButton("Lưu", (dialog, which) -> {
                    String title = etTitle.getText().toString();
                    String content = etContent.getText().toString();
                    if (!title.isEmpty()) {
                        adapter.addNote(new Note(title, content));
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

}
