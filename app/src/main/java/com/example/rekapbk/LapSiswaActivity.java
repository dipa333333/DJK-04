package com.example.rekapbk;

import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class LapSiswaActivity extends AppCompatActivity {

    private DBHelper myDB;
    private RecyclerView rvLapSiswa;
    private List<Pelanggaran> listSiswa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lap_siswa);

        myDB = new DBHelper(this);
        ImageView btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        rvLapSiswa = findViewById(R.id.rvLapSiswa);
        rvLapSiswa.setLayoutManager(new LinearLayoutManager(this));
        listSiswa = new ArrayList<>();

        loadData();
    }

    private void loadData() {
        listSiswa.clear();
        Cursor cursor = myDB.getAllData();
        if (cursor != null && cursor.getCount() > 0) {
            while (cursor.moveToNext()) {
                listSiswa.add(new Pelanggaran(
                        cursor.getString(0), cursor.getString(1),
                        cursor.getString(2), cursor.getString(3),
                        cursor.getInt(4), cursor.getString(5)
                ));
            }
        }
        rvLapSiswa.setAdapter(new SiswaAdapter(listSiswa));
    }

    private class SiswaAdapter extends RecyclerView.Adapter<SiswaAdapter.ViewHolder> {
        private List<Pelanggaran> data;
        SiswaAdapter(List<Pelanggaran> data) { this.data = data; }

        @NonNull @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_lap_siswa, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            Pelanggaran p = data.get(position);
            holder.tvNama.setText(p.getNama());
            holder.tvKelas.setText("Kelas: " + p.getKelas());
            holder.tvKasus.setText("Kasus: " + p.getKasus());
        }

        @Override public int getItemCount() { return data.size(); }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvNama, tvKelas, tvKasus;
            ViewHolder(View v) { super(v);
                tvNama = v.findViewById(R.id.tvNamaSiswa);
                tvKelas = v.findViewById(R.id.tvKelasSiswa);
                tvKasus = v.findViewById(R.id.tvKasusSiswa);
            }
        }
    }
}