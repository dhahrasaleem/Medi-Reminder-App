package com.example.codecure;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class AddMedicineActivity extends AppCompatActivity {

    EditText edtName, edtDosage, edtDate, edtTime;
    Button btnSave;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_medicine);

        // ✅ Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> {
            startActivity(new Intent(AddMedicineActivity.this, HomeActivity.class));
            finish();
        });

        db = new DBHelper(this);

        edtName = findViewById(R.id.edtMedicineName);
        edtDosage = findViewById(R.id.edtDosage);
        edtDate = findViewById(R.id.edtDate);
        edtTime = findViewById(R.id.edtTime);
        btnSave = findViewById(R.id.btnSaveMedicine);

        btnSave.setOnClickListener(v -> {
            String name = edtName.getText().toString();
            String dosage = edtDosage.getText().toString();
            String date = edtDate.getText().toString();   // format: yyyy-MM-dd
            String time = edtTime.getText().toString();   // format: HH:mm

            if (db.insertMedicine(name, dosage, date, time)) {
                // ✅ Schedule Reminder after saving
                scheduleReminder(name, dosage, date, time);

                Toast.makeText(this, "Medicine saved", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(AddMedicineActivity.this, RemindersActivity.class));
                finish();
            }
        });
    }

    private void scheduleReminder(String name, String dosage, String date, String time) {
        try {
            // Parse date & time to Calendar
            SimpleDateFormat sdf = new SimpleDateFormat("YYYY-MM-DD HH:MM", Locale.getDefault());
            Calendar cal = Calendar.getInstance();
            cal.setTime(sdf.parse(date + " " + time));

            // Intent for ReminderReceiver
            Intent intent = new Intent(this, ReminderReceiver.class);
            intent.putExtra("medicine_name", name);
            intent.putExtra("dosage", dosage);

            PendingIntent pendingIntent = PendingIntent.getBroadcast(
                    this,
                    (int) System.currentTimeMillis(), // unique requestCode
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
            );

            // Schedule with AlarmManager
            AlarmManager alarmManager = (AlarmManager) getSystemService(ALARM_SERVICE);
            if (alarmManager != null) {
                alarmManager.setExact(AlarmManager.RTC_WAKEUP, cal.getTimeInMillis(), pendingIntent);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
