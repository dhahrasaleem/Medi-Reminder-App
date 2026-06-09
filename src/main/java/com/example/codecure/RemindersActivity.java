package com.example.codecure;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class RemindersActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    DBHelper db;
    RemindersAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reminders);

        db = new DBHelper(this);
        recyclerView = findViewById(R.id.recyclerReminders);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new RemindersAdapter(this, db.getAllMedicines(), db);
        recyclerView.setAdapter(adapter);

        findViewById(R.id.toolbarReminders).setOnClickListener(v -> {
            startActivity(new Intent(RemindersActivity.this, HomeActivity.class));
            finish();
        });
    }
}
