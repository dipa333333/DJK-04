package com.example.rekapbk; // Ganti sesuai nama package kamu

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SiswaAdapter extends RecyclerView.Adapter<SiswaAdapter.SiswaViewHolder> {

    private List<Siswa> listSiswa;

    public SiswaAdapter(List<Siswa> listSiswa) {
        this.listSiswa = listSiswa;
    }

    @NonNull
    @Override
    public SiswaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_lap_siswa, parent, false);
        return new SiswaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SiswaViewHolder holder, int position) {
        Siswa siswa = listSiswa.get(position);
        holder.tvNamaSiswa.setText(siswa.getNama());
        holder.tvKelasNis.setText(siswa.getKelas() + " • NIS: " + siswa.getNis());

        // Aksi ketika salah satu kotak siswa diklik
        holder.itemView.setOnClickListener(v -> {
            Toast.makeText(v.getContext(), "Detail: " + siswa.getNama(), Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return listSiswa.size();
    }

    public static class SiswaViewHolder extends RecyclerView.ViewHolder {
        TextView tvNamaSiswa, tvKelasNis;

        public SiswaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNamaSiswa = itemView.findViewById(R.id.tvNamaSiswa);
            tvKelasNis = itemView.findViewById(R.id.tvKelasNis);
        }
    }
}