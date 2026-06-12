package com.example.rekapbk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class KasusTerbaruAdapter extends RecyclerView.Adapter<KasusTerbaruAdapter.ViewHolder> {

    private List<Pelanggaran> listData;

    public KasusTerbaruAdapter(List<Pelanggaran> listData) {
        this.listData = listData;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_kasus_terbaru, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Pelanggaran data = listData.get(position);
        holder.tvNama.setText(data.getNama());
        holder.tvKelas.setText(data.getKelas());
        holder.tvKasus.setText(data.getKasus());
        holder.tvPoin.setText(String.valueOf(data.getPoin()));
    }

    @Override
    public int getItemCount() {
        return listData.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNama, tvKelas, tvKasus, tvPoin;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNama = itemView.findViewById(R.id.tvNamaDashboard);
            tvKelas = itemView.findViewById(R.id.tvKelasDashboard);
            tvKasus = itemView.findViewById(R.id.tvKasusDashboard);
            tvPoin = itemView.findViewById(R.id.tvPoinDashboard);
        }
    }
}