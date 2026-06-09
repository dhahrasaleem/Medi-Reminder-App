package com.example.codecure;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "medicineApp.db";
    private static final int DB_VERSION = 1;

    // Tables
    private static final String TABLE_USERS = "users";
    private static final String TABLE_MEDICINES = "medicines";
    private static final String TABLE_HISTORY = "history";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Users table
        db.execSQL("CREATE TABLE " + TABLE_USERS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT," +
                "email TEXT UNIQUE," +
                "password TEXT)");

        // Medicines table
        db.execSQL("CREATE TABLE " + TABLE_MEDICINES + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT," +
                "dosage TEXT," +
                "date TEXT," +
                "time TEXT)");

        // History table
        db.execSQL("CREATE TABLE " + TABLE_HISTORY + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "medicine_name TEXT," +
                "dosage TEXT," +
                "status TEXT," +
                "date TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MEDICINES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_HISTORY);
        onCreate(db);
    }

    // ✅ Signup User
    public boolean insertUser(String name, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("email", email);
        cv.put("password", password);
        long result = db.insert(TABLE_USERS, null, cv);
        return result != -1;
    }

    // ✅ Login Check
    public boolean checkUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE email=? AND password=?", new String[]{email, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // ✅ Insert Medicine
    public boolean insertMedicine(String name, String dosage, String date, String time) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("dosage", dosage);
        cv.put("date", date);
        cv.put("time", time);
        long result = db.insert(TABLE_MEDICINES, null, cv);
        return result != -1;
    }

    // ✅ Get all Medicines
    public Cursor getAllMedicines() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_MEDICINES + " ORDER BY date, time", null);
    }

    // ✅ Delete Medicine
    public boolean deleteMedicine(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_MEDICINES, "id=?", new String[]{String.valueOf(id)});
        return result > 0;
    }

    // ✅ Insert into History
    public boolean insertHistory(String name, String dosage, String status, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("medicine_name", name);
        cv.put("dosage", dosage);
        cv.put("status", status);
        cv.put("date", date);
        long result = db.insert(TABLE_HISTORY, null, cv);
        return result != -1;
    }

    // ✅ Get all History
    public Cursor getAllHistory() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_HISTORY + " ORDER BY date DESC", null);
    }

    // ✅ Auto-delete history older than 7 days
    public void clearOldHistory() {
        SQLiteDatabase db = this.getWritableDatabase();
        // Delete history entries older than 7 days
        String sql = "DELETE FROM " + TABLE_HISTORY +
                " WHERE date < date('now','-7 day')";
        db.execSQL(sql);
    }
}
