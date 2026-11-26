package com.example.notesstoring;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class AddNoteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_note);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });

        EditText noteNameInput = findViewById(R.id.editNoteName);
        EditText noteContentInput = findViewById(R.id.editNoteContent);
        Button saveNoteButton = findViewById(R.id.saveButton);

        saveNoteButton.setOnClickListener(view -> {
            String name = noteNameInput.getText().toString().trim();
            String content = noteContentInput.getText().toString().trim();

            if (name.isEmpty() || content.isEmpty()) {
                Toast.makeText(this, R.string.empty_note_warning, Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences storage = getSharedPreferences("notes_storage", MODE_PRIVATE);

            try {
                JSONArray notes = new JSONArray(storage.getString("notes", "[]"));

                JSONObject note = new JSONObject();
                note.put("name", name);
                note.put("content", content);
                notes.put(note);

                storage.edit().putString("notes", notes.toString()).apply();
                finish();
            } catch (JSONException e) {
                Toast.makeText(this, R.string.save_note_error, Toast.LENGTH_SHORT).show();
            }
        });

    }
}