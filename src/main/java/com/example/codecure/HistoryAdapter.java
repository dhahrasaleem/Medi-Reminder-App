package com.example.codecure;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {

    Context context;
    Cursor cursor;

    public HistoryAdapter(Context context, Cursor cursor) {
        this.context = context;
        this.cursor = cursor;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_history, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        if(cursor.moveToPosition(position)) {
            holder.txtName.setText(cursor.getString(cursor.getColumnIndexOrThrow("medicine_name")));
            holder.txtDosage.setText(cursor.getString(cursor.getColumnIndexOrThrow("dosage")));
            holder.txtStatus.setText(cursor.getString(cursor.getColumnIndexOrThrow("status")));
            holder.txtDate.setText(cursor.getString(cursor.getColumnIndexOrThrow("date")));
        }
    }

    @Override
    public int getItemCount() {
        return cursor.getCount();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtName, txtDosage, txtStatus, txtDate;
        public ViewHolder(View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.txtMedicineName);
            txtDosage = itemView.findViewById(R.id.txtDosage);
            txtStatus = itemView.findViewById(R.id.txtStatus);
            txtDate = itemView.findViewById(R.id.txtDate);
        }
    }
}
