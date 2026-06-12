package com.example.rekapbk;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private DBHelper myDB;
    private TextView tvTotalKasus, tvTotalSiswa, tvTotalPoin;
    private RecyclerView rvKasusTerbaru;
    private KasusTerbaruAdapter adapter;
    private List<Pelanggaran> listTerbaru;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myDB = new DBHelper(this);

        // Inisialisasi Teks Statistik
        tvTotalKasus = findViewById(R.id.tvTotalKasus);
        tvTotalSiswa = findViewById(R.id.tvTotalSiswa);
        tvTotalPoin = findViewById(R.id.tvTotalPoin);

        // Inisialisasi RecyclerView Kasus Terbaru
        rvKasusTerbaru = findViewById(R.id.rvKasusTerbaru);
        rvKasusTerbaru.setLayoutManager(new LinearLayoutManager(this));
        listTerbaru = new ArrayList<>();
        adapter = new KasusTerbaruAdapter(listTerbaru);
        rvKasusTerbaru.setAdapter(adapter);

        // Inisialisasi Tombol Navigasi
        findViewById(R.id.tvLogout).setOnClickListener(this);
        findViewById(R.id.btnInputPelanggaran).setOnClickListener(this);
        findViewById(R.id.menuLapSiswa).setOnClickListener(this);
        findViewById(R.id.menuKasusBk).setOnClickListener(this);
        findViewById(R.id.menuLapKelas).setOnClickListener(this);
        findViewById(R.id.menuRekapData).setOnClickListener(this);
        findViewById(R.id.menuProfilBk).setOnClickListener(this);
        findViewById(R.id.menuJadwal).setOnClickListener(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshDashboardData();
    }

    private void refreshDashboardData() {
        tvTotalKasus.setText(String.valueOf(myDB.getTotalKasus()));
        tvTotalSiswa.setText(String.valueOf(myDB.getTotalSiswa()));
        tvTotalPoin.setText(String.valueOf(myDB.getTotalPoin()));

        listTerbaru.clear();
        Cursor cursor = myDB.getLatestData(3);
        if (cursor != null && cursor.getCount() > 0) {
            while (cursor.moveToNext()) {
                listTerbaru.add(new Pelanggaran(
                        cursor.getString(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getInt(4),
                        cursor.getString(5)
                ));
            }
        }
        adapter.notifyDataSetChanged();
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.tvLogout) {
            Toast.makeText(this, "Berhasil Logout", Toast.LENGTH_SHORT).show();
            Intent intentLogout = new Intent(MainActivity.this, LoginActivity.class);
            intentLogout.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intentLogout);
        } else if (id == R.id.btnInputPelanggaran) {
            startActivity(new Intent(MainActivity.this, InputPelanggaranActivity.class));
        } else if (id == R.id.menuLapSiswa) {
            startActivity(new Intent(MainActivity.this, LapSiswaActivity.class));
        } else if (id == R.id.menuKasusBk) {
            startActivity(new Intent(MainActivity.this, KasusBkActivity.class));
        } else if (id == R.id.menuLapKelas) {
            startActivity(new Intent(MainActivity.this, LapKelasActivity.class));
        } else if (id == R.id.menuRekapData) {
            startActivity(new Intent(MainActivity.this, RekapDataActivity.class));
        } else if (id == R.id.menuProfilBk) {
            startActivity(new Intent(MainActivity.this, ProfilBkActivity.class));
        } else if (id == R.id.menuJadwal) {
            startActivity(new Intent(MainActivity.this, JadwalActivity.class));
        }
    }
}