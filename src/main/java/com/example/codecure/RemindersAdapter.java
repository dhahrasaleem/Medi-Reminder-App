package com.example.codecure;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

public class RemindersAdapter extends RecyclerView.Adapter<RemindersAdapter.ViewHolder> {

    Context context;
    Cursor cursor;
    DBHelper db;

    public RemindersAdapter(Context context, Cursor cursor, DBHelper db) {
        this.context = context;
        this.cursor = cursor;
        this.db = db;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_reminders, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        if(cursor.moveToPosition(position)) {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
            String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
            String dosage = cursor.getString(cursor.getColumnIndexOrThrow("dosage"));
            String date = cursor.getString(cursor.getColumnIndexOrThrow("date"));
            String time = cursor.getString(cursor.getColumnIndexOrThrow("time"));

            holder.txtName.setText(name);
            holder.txtDateTime.setText(date + " " + time);

            holder.btnTaken.setOnClickListener(v -> {
                db.insertHistory(name, dosage, "Taken", date);
            });

            holder.btnMissed.setOnClickListener(v -> {
                db.insertHistory(name, dosage, "Missed", date);
            });

            holder.btnDelete.setOnClickListener(v -> {
                db.deleteMedicine(id);
                cursor = db.getAllMedicines();
                notifyDataSetChanged();
            });
        }
    }

    @Override
    public int getItemCount() {
        return cursor.getCount();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtName, txtDateTime;
        Button btnTaken, btnMissed, btnDelete;

        public ViewHolder(View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.txtReminderName);
            txtDateTime = itemView.findViewById(R.id.txtReminderDateTime);
            btnTaken = itemView.findViewById(R.id.btnTaken);
            btnMissed = itemView.findViewById(R.id.btnMissed);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
