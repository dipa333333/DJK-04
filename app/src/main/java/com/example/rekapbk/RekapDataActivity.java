package com.example.rekapbk;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class RekapDataActivity extends AppCompatActivity {

    private DBHelper myDB;
    private TextView tvRekapTotalKasus, tvRekapTotalPoin;
    private RecyclerView rvRekapListKelas;
    private RekapKelasAdapter adapter;
    private List<KelasStat> listKelas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rekap_data);

        myDB = new DBHelper(this);

        // Inisialisasi Header & Tombol Back
        ImageView btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        // Inisialisasi Teks Statistik
        tvRekapTotalKasus = findViewById(R.id.tvRekapTotalKasus);
        tvRekapTotalPoin = findViewById(R.id.tvRekapTotalPoin);

        // Inisialisasi RecyclerView
        rvRekapListKelas = findViewById(R.id.rvRekapListKelas);
        rvRekapListKelas.setLayoutManager(new LinearLayoutManager(this));

        listKelas = new ArrayList<>();
        adapter = new RekapKelasAdapter(listKelas);
        rvRekapListKelas.setAdapter(adapter);

        // Muat semua data dari SQLite
        loadRekapData();
    }

    private void loadRekapData() {
        tvRekapTotalKasus.setText(String.valueOf(myDB.getTotalKasus()));
        tvRekapTotalPoin.setText(String.valueOf(myDB.getTotalPoin()));

        listKelas.clear();
        Cursor cursor = myDB.getRekapKelas();

        if (cursor != null && cursor.getCount() > 0) {
            while (cursor.moveToNext()) {
                listKelas.add(new KelasStat(
                        cursor.getString(0),
                        cursor.getInt(1)
                ));
            }
        }

        adapter.notifyDataSetChanged();
    }
}