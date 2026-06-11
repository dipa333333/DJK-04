package com.example.rekapbk;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class InputPelanggaranActivity extends AppCompatActivity {

    private DBHelper myDB;
    private EditText etNama, etKelas, etKasus;
    private Button btnSimpan;
    private RecyclerView rvPelanggaran;

    private PelanggaranAdapter adapter;
    private List<Pelanggaran> listPelanggaran;

    // Variabel untuk menyimpan ID jika sedang mode Edit
    private String currentEditId = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input_pelanggaran);

        myDB = new DBHelper(this);

        ImageView btnBack = findViewById(R.id.btnBack);
        etNama = findViewById(R.id.etNamaSiswa);
        etKelas = findViewById(R.id.etKelas);
        etKasus = findViewById(R.id.etKasus);
        btnSimpan = findViewById(R.id.btnSimpan);
        rvPelanggaran = findViewById(R.id.rvPelanggaran);

        btnBack.setOnClickListener(v -> finish());

        // Setup RecyclerView
        rvPelanggaran.setLayoutManager(new LinearLayoutManager(this));
        listPelanggaran = new ArrayList<>();

        // Setup Adapter & Listener Edit/Delete
        adapter = new PelanggaranAdapter(listPelanggaran, new PelanggaranAdapter.OnItemClickListener() {
            @Override
            public void onEdit(Pelanggaran p) {
                // Pindahkan data ke form atas
                etNama.setText(p.getNama());
                etKelas.setText(p.getKelas());
                etKasus.setText(p.getKasus());

                // Ubah status ke mode UPDATE
                currentEditId = p.getId();
                btnSimpan.setText("UPDATE DATA");
            }

            @Override
            public void onDelete(String id) {
                // Munculkan konfirmasi sebelum hapus
                new AlertDialog.Builder(InputPelanggaranActivity.this)
                        .setTitle("Hapus Data")
                        .setMessage("Yakin ingin menghapus data ini?")
                        .setPositiveButton("Ya", (dialog, which) -> {
                            myDB.deleteData(id);
                            loadData(); // Refresh list
                            Toast.makeText(InputPelanggaranActivity.this, "Data dihapus", Toast.LENGTH_SHORT).show();
                        })
                        .setNegativeButton("Batal", null)
                        .show();
            }
        });
        rvPelanggaran.setAdapter(adapter);

        // Load data pertama kali
        loadData();

        // Aksi Tombol Simpan / Update
        btnSimpan.setOnClickListener(v -> {
            String nama = etNama.getText().toString().trim();
            String kelas = etKelas.getText().toString().trim();
            String kasus = etKasus.getText().toString().trim();

            if (nama.isEmpty() || kelas.isEmpty() || kasus.isEmpty()) {
                Toast.makeText(this, "Semua kolom wajib diisi!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (currentEditId.isEmpty()) {
                // MODE INSERT (CREATE)
                boolean isInserted = myDB.insertData(nama, kelas, kasus);
                if (isInserted) Toast.makeText(this, "Data Disimpan", Toast.LENGTH_SHORT).show();
            } else {
                // MODE UPDATE
                boolean isUpdated = myDB.updateData(currentEditId, nama, kelas, kasus);
                if (isUpdated) {
                    Toast.makeText(this, "Data Diperbarui", Toast.LENGTH_SHORT).show();
                    currentEditId = ""; // Kembalikan ke mode Insert
                    btnSimpan.setText("SIMPAN DATA");
                }
            }

            // Bersihkan form & refresh list
            etNama.setText("");
            etKelas.setText("");
            etKasus.setText("");
            loadData();
        });
    }

    // Method untuk menarik data dari SQLite ke list
    private void loadData() {
        listPelanggaran.clear();
        Cursor cursor = myDB.getAllData();
        if (cursor != null && cursor.getCount() > 0) {
            while (cursor.moveToNext()) {
                listPelanggaran.add(new Pelanggaran(
                        cursor.getString(0), // ID
                        cursor.getString(1), // Nama
                        cursor.getString(2), // Kelas
                        cursor.getString(3)  // Kasus
                ));
            }
        }
        adapter.notifyDataSetChanged(); // Beri tahu list untuk render ulang
    }
}