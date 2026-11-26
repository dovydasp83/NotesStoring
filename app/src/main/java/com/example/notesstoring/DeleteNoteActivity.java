package com.example.notesstoring;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONException;

import java.util.ArrayList;

public class DeleteNoteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_delete_note);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ListView notesList = findViewById(R.id.notesToDelete);
        SharedPreferences storage = getSharedPreferences("notes_storage", MODE_PRIVATE);
        String savedNotes = storage.getString("notes", "[]");
        ArrayList<String> noteNames = new ArrayList<>();
        JSONArray notes;

        try {
            notes = new JSONArray(savedNotes);

            for (int i = 0; i < notes.length(); i++) {
                String name = notes.getJSONObject(i).getString("name");
                noteNames.add(name);
            }
        } catch (JSONException e) {
            e.printStackTrace();
            return;
        }

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, noteNames);
        notesList.setAdapter(adapter);

        notesList.setOnItemClickListener((parent, view, position, id) -> {
            notes.remove(position);
            storage.edit().putString("notes", notes.toString()).apply();
            finish();
        });
    }
}