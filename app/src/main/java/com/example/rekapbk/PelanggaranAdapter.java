package com.example.rekapbk;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PelanggaranAdapter extends RecyclerView.Adapter<PelanggaranAdapter.ViewHolder> {

    private List<Pelanggaran> listData;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onEdit(Pelanggaran p);
        void onDelete(String id);
    }

    public PelanggaranAdapter(List<Pelanggaran> listData, OnItemClickListener listener) {
        this.listData = listData;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_crud_pelanggaran, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Pelanggaran data = listData.get(position);
        holder.tvNama.setText(data.getNama());
        holder.tvKelas.setText("Kelas: " + data.getKelas());
        holder.tvKasus.setText("Kasus: " + data.getKasus());
        holder.tvPoin.setText(String.valueOf(data.getPoin()));

        String status = data.getStatus();
        holder.tvStatus.setText(status);
        if (status.equals("Baru")) {
            holder.tvStatus.setBackgroundColor(Color.parseColor("#0084FF"));
        } else if (status.equals("Diproses")) {
            holder.tvStatus.setBackgroundColor(Color.parseColor("#F57C00"));
        } else if (status.equals("Selesai")) {
            holder.tvStatus.setBackgroundColor(Color.parseColor("#4CAF50"));
        }

        holder.btnEdit.setOnClickListener(v -> listener.onEdit(data));
        holder.btnDelete.setOnClickListener(v -> listener.onDelete(data.getId()));
    }

    @Override
    public int getItemCount() {
        return listData.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNama, tvKelas, tvKasus, tvPoin, tvStatus;
        ImageView btnEdit, btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNama = itemView.findViewById(R.id.tvNamaItem);
            tvKelas = itemView.findViewById(R.id.tvKelasItem);
            tvKasus = itemView.findViewById(R.id.tvKasusItem);
            tvPoin = itemView.findViewById(R.id.tvPoinItem);
            tvStatus = itemView.findViewById(R.id.tvStatusItem);
            btnEdit = itemView.findViewById(R.id.btnEditItem);
            btnDelete = itemView.findViewById(R.id.btnDeleteItem);
        }
    }
}