package com.example.rekapbk; // Ganti sesuai nama package kamu

import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class LapSiswaActivity extends AppCompatActivity {

    private ImageView btnBack;
    private RecyclerView rvSiswa;
    private SiswaAdapter adapter;
    private List<Siswa> listSiswa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lap_siswa);

        btnBack = findViewById(R.id.btnBack);
        rvSiswa = findViewById(R.id.rvSiswa);

        // Aksi tombol back
        btnBack.setOnClickListener(v -> {
            finish(); // Menutup halaman ini dan kembali ke Dashboard
        });

        // Setup Data Dummy Siswa
        listSiswa = new ArrayList<>();
        listSiswa.add(new Siswa("Budi Santoso", "X IPA 1", "1001"));
        listSiswa.add(new Siswa("Siti Aminah", "X IPS 2", "1002"));
        listSiswa.add(new Siswa("Andi Darmawan", "XI IPA 3", "1003"));
        listSiswa.add(new Siswa("Dewi Lestari", "XI BAHASA", "1004"));
        listSiswa.add(new Siswa("Rizky Firdaus", "XII IPA 1", "1005"));
        listSiswa.add(new Siswa("Ayu Wandira", "XII IPS 1", "1006"));

        // Setup RecyclerView
        rvSiswa.setLayoutManager(new LinearLayoutManager(this));
        adapter = new SiswaAdapter(listSiswa);
        rvSiswa.setAdapter(adapter);
    }
}