package com.example.rekapbk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SiswaAdapter extends RecyclerView.Adapter<SiswaAdapter.SiswaViewHolder> {

    private List<Pelanggaran> listSiswa;

    public SiswaAdapter(List<Pelanggaran> listSiswa) {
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
        Pelanggaran siswa = listSiswa.get(position);
        holder.tvNamaSiswa.setText(siswa.getNama());
        // Sesuaikan dengan data yang ada di class Pelanggaran
        holder.tvKelasSiswa.setText("Kelas: " + siswa.getKelas());
        holder.tvKasusSiswa.setText("Kasus: " + siswa.getKasus());

        holder.itemView.setOnClickListener(v -> {
            Toast.makeText(v.getContext(), "Detail: " + siswa.getNama(), Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return listSiswa.size();
    }

    public static class SiswaViewHolder extends RecyclerView.ViewHolder {
        TextView tvNamaSiswa, tvKelasSiswa, tvKasusSiswa;

        public SiswaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNamaSiswa = itemView.findViewById(R.id.tvNamaSiswa);
            tvKelasSiswa = itemView.findViewById(R.id.tvKelasSiswa);
            tvKasusSiswa = itemView.findViewById(R.id.tvKasusSiswa);
        }
    }
}