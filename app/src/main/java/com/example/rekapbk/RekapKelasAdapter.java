package com.example.rekapbk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RekapKelasAdapter extends RecyclerView.Adapter<RekapKelasAdapter.ViewHolder> {

    private List<KelasStat> listData;

    public RekapKelasAdapter(List<KelasStat> listData) {
        this.listData = listData;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_rekap_kelas, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        KelasStat data = listData.get(position);
        holder.tvNamaKelas.setText(data.getNamaKelas());
        holder.tvJumlahKasus.setText(data.getJumlahKasus() + " Kasus");
    }

    @Override
    public int getItemCount() {
        return listData.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNamaKelas, tvJumlahKasus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNamaKelas = itemView.findViewById(R.id.tvNamaKelasRekapItem);
            tvJumlahKasus = itemView.findViewById(R.id.tvJumlahKasusRekapItem);
        }
    }
}