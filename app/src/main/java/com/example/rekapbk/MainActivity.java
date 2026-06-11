package com.example.rekapbk; // Sudah disesuaikan dengan package di gambarmu

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private TextView tvLogout;
    private CardView btnInputPelanggaran, menuLapSiswa, menuKasusBk, menuLapKelas, menuRekapData, menuProfilBk, menuJadwal;

    @Override
    protected void onCreate(Bundle savedInstanceState) { // Perbaikan typo dari android_onCreate menjadi onCreate
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi komponen view
        tvLogout = findViewById(R.id.tvLogout);
        btnInputPelanggaran = findViewById(R.id.btnInputPelanggaran);

        menuLapSiswa = findViewById(R.id.menuLapSiswa);
        menuKasusBk = findViewById(R.id.menuKasusBk);
        menuLapKelas = findViewById(R.id.menuLapKelas);
        menuRekapData = findViewById(R.id.menuRekapData);
        menuProfilBk = findViewById(R.id.menuProfilBk);
        menuJadwal = findViewById(R.id.menuJadwal);

        // Set Click Listener
        tvLogout.setOnClickListener(this);
        btnInputPelanggaran.setOnClickListener(this);
        menuLapSiswa.setOnClickListener(this);
        menuKasusBk.setOnClickListener(this);
        menuLapKelas.setOnClickListener(this);
        menuRekapData.setOnClickListener(this);
        menuProfilBk.setOnClickListener(this);
        menuJadwal.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        // Logika diubah menggunakan if-else karena R.id bukan lagi konstan di versi terbaru
        int id = v.getId();

        if (id == R.id.tvLogout) {
            Toast.makeText(this, "Berhasil Logout", Toast.LENGTH_SHORT).show();
            Intent intentLogout = new Intent(MainActivity.this, LoginActivity.class);
            intentLogout.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intentLogout);
        }
        else if (id == R.id.btnInputPelanggaran) {
            Toast.makeText(this, "Membuka Input Pelanggaran", Toast.LENGTH_SHORT).show();
            // Intent intent = new Intent(MainActivity.this, InputPelanggaranActivity.class);
            // startActivity(intent);
        }
        else if (id == R.id.menuLapSiswa) {
            Intent intent = new Intent(MainActivity.this, LapSiswaActivity.class);
            startActivity(intent);
        }
        else if (id == R.id.menuKasusBk) {
            Intent intentBk = new Intent(MainActivity.this, KasusBkActivity.class);
            startActivity(intentBk);
        }
        else if (id == R.id.menuLapKelas) {
            Intent intentKelas = new Intent(MainActivity.this, LapKelasActivity.class);
            startActivity(intentKelas);
        }
        else if (id == R.id.menuRekapData) {
            Intent intentRekap = new Intent(MainActivity.this, RekapDataActivity.class);
            startActivity(intentRekap);
        }
        else if (id == R.id.menuProfilBk) {
            Intent intentProfil = new Intent(MainActivity.this, ProfilBkActivity.class);
            startActivity(intentProfil);
        }
        else if (id == R.id.menuJadwal) {
            Intent intentJadwal = new Intent(MainActivity.this, JadwalActivity.class);
            startActivity(intentJadwal);
        }
    }
}