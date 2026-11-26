package com.example.notesstoring;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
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

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuItem addNote = menu.add(R.string.add_note);
        MenuItem deleteNote = menu.add(R.string.delete_note);

        addNote.setOnMenuItemClickListener(item -> {
            Intent intent = new Intent(MainActivity.this, AddNoteActivity.class);
            startActivity(intent);
            return true;
        });

        deleteNote.setOnMenuItemClickListener(item -> {
            Intent intent = new Intent(MainActivity.this, DeleteNoteActivity.class);
            startActivity(intent);
            return true;
        });

        return true;
    }

    @Override
    protected void onResume() {
        super.onResume();

        ListView notesList = findViewById(R.id.notes);
        ArrayList<String> noteNames = new ArrayList<>();
        SharedPreferences storage = getSharedPreferences("notes_storage", MODE_PRIVATE);

        try {
            JSONArray notes = new JSONArray(storage.getString("notes", "[]"));

            for (int i = 0; i < notes.length(); i++) {
                String name = notes.getJSONObject(i).getString("name");
                noteNames.add(name);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, noteNames);
        notesList.setAdapter(adapter);
    }
}

