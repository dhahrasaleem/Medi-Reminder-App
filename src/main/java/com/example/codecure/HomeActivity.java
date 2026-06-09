package com.example.codecure;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;

public class HomeActivity extends AppCompatActivity {

    Button btnAddMedicine, btnReminders, btnHistory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        btnAddMedicine = findViewById(R.id.btnAddMedicine);
        btnReminders = findViewById(R.id.btnReminders);
        btnHistory = findViewById(R.id.btnHistory);

        btnAddMedicine.setOnClickListener(v -> startActivity(new Intent(HomeActivity.this, AddMedicineActivity.class)));
        btnReminders.setOnClickListener(v -> startActivity(new Intent(HomeActivity.this, RemindersActivity.class)));
        btnHistory.setOnClickListener(v -> startActivity(new Intent(HomeActivity.this, HistoryActivity.class)));
    }
}
