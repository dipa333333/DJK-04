package com.example.rekapbk;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class InputPelanggaranActivity extends AppCompatActivity {

    private DBHelper myDB;
    private EditText etNama, etKelas, etKasus, etPoin;
    private Spinner spinStatus;
    private CardView btnSimpan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input_pelanggaran);

        myDB = new DBHelper(this);

        ImageView btnBack = findViewById(R.id.btnBack);
        etNama = findViewById(R.id.etNamaSiswa);
        etKelas = findViewById(R.id.etKelas);
        etKasus = findViewById(R.id.etKasus);
        etPoin = findViewById(R.id.etPoin);
        spinStatus = findViewById(R.id.spinStatus);
        btnSimpan = findViewById(R.id.btnSimpan);

        String[] pilihanStatus = {"Baru", "Diproses", "Selesai"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, pilihanStatus);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinStatus.setAdapter(spinnerAdapter);

        btnBack.setOnClickListener(v -> finish());

        btnSimpan.setOnClickListener(v -> {
            String nama = etNama.getText().toString().trim();
            String kelas = etKelas.getText().toString().trim();
            String kasus = etKasus.getText().toString().trim();
            String poinText = etPoin.getText().toString().trim();
            String status = spinStatus.getSelectedItem().toString();

            if (nama.isEmpty() || kelas.isEmpty() || kasus.isEmpty() || poinText.isEmpty()) {
                Toast.makeText(this, "Semua kolom wajib diisi!", Toast.LENGTH_SHORT).show();
                return;
            }

            int poin = Integer.parseInt(poinText);


            boolean isInserted = myDB.insertData(nama, kelas, kasus, poin, status);

            if (isInserted) {
                Toast.makeText(this, "Data Berhasil Disimpan!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Gagal menyimpan data", Toast.LENGTH_SHORT).show();
            }
        });
    }
}