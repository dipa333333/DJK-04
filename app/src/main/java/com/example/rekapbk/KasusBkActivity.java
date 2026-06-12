package com.example.rekapbk;

import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class KasusBkActivity extends AppCompatActivity {

    private DBHelper myDB;
    private RecyclerView rvSemuaKasus;
    private PelanggaranAdapter adapter;
    private List<Pelanggaran> listSemuaKasus;
    private TextView tvStatBaru, tvStatProses, tvStatSelesai;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kasus_bk);

        myDB = new DBHelper(this);

        ImageView btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        // Inisialisasi Kotak Skor Status
        tvStatBaru = findViewById(R.id.tvStatBaru);
        tvStatProses = findViewById(R.id.tvStatProses);
        tvStatSelesai = findViewById(R.id.tvStatSelesai);

        rvSemuaKasus = findViewById(R.id.rvSemuaKasus);
        rvSemuaKasus.setLayoutManager(new LinearLayoutManager(this));
        listSemuaKasus = new ArrayList<>();

        adapter = new PelanggaranAdapter(listSemuaKasus, new PelanggaranAdapter.OnItemClickListener() {
            @Override
            public void onEdit(Pelanggaran p) {
                tampilkanDialogEdit(p);
            }

            @Override
            public void onDelete(String id) {
                new AlertDialog.Builder(KasusBkActivity.this)
                        .setTitle("Hapus Kasus")
                        .setMessage("Yakin ingin menghapus data pelanggaran ini?")
                        .setPositiveButton("Ya, Hapus", (dialog, which) -> {
                            myDB.deleteData(id);
                            loadData();
                            Toast.makeText(KasusBkActivity.this, "Data berhasil dihapus", Toast.LENGTH_SHORT).show();
                        })
                        .setNegativeButton("Batal", null)
                        .show();
            }
        });

        rvSemuaKasus.setAdapter(adapter);


        loadData();
    }

    private void loadData() {
        tvStatBaru.setText(String.valueOf(myDB.getCountByStatus("Baru")));
        tvStatProses.setText(String.valueOf(myDB.getCountByStatus("Diproses")));
        tvStatSelesai.setText(String.valueOf(myDB.getCountByStatus("Selesai")));

        listSemuaKasus.clear();
        Cursor cursor = myDB.getAllData();
        if (cursor != null && cursor.getCount() > 0) {
            while (cursor.moveToNext()) {
                listSemuaKasus.add(new Pelanggaran(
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

    private void tampilkanDialogEdit(Pelanggaran p) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_edit_pelanggaran, null);
        builder.setView(dialogView);

        AlertDialog alertDialog = builder.create();

        EditText etEditNama = dialogView.findViewById(R.id.etEditNama);
        EditText etEditKelas = dialogView.findViewById(R.id.etEditKelas);
        EditText etEditKasus = dialogView.findViewById(R.id.etEditKasus);
        EditText etEditPoin = dialogView.findViewById(R.id.etEditPoin);
        Spinner spinEditStatus = dialogView.findViewById(R.id.spinEditStatus);
        Button btnSimpanEdit = dialogView.findViewById(R.id.btnSimpanEdit);
        Button btnBatalEdit = dialogView.findViewById(R.id.btnBatalEdit);

        // Setup Spinner
        String[] pilihanStatus = {"Baru", "Diproses", "Selesai"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, pilihanStatus);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinEditStatus.setAdapter(spinnerAdapter);

        // Isi form otomatis
        etEditNama.setText(p.getNama());
        etEditKelas.setText(p.getKelas());
        etEditKasus.setText(p.getKasus());
        etEditPoin.setText(String.valueOf(p.getPoin()));

        // Pilih status di spinner sesuai data asli
        if (p.getStatus().equals("Baru")) spinEditStatus.setSelection(0);
        else if (p.getStatus().equals("Diproses")) spinEditStatus.setSelection(1);
        else if (p.getStatus().equals("Selesai")) spinEditStatus.setSelection(2);

        btnBatalEdit.setOnClickListener(v -> alertDialog.dismiss());

        btnSimpanEdit.setOnClickListener(v -> {
            String namaBaru = etEditNama.getText().toString().trim();
            String kelasBaru = etEditKelas.getText().toString().trim();
            String kasusBaru = etEditKasus.getText().toString().trim();
            String poinText = etEditPoin.getText().toString().trim();
            String statusBaru = spinEditStatus.getSelectedItem().toString();

            if (namaBaru.isEmpty() || kelasBaru.isEmpty() || kasusBaru.isEmpty() || poinText.isEmpty()) {
                Toast.makeText(this, "Form edit tidak boleh kosong!", Toast.LENGTH_SHORT).show();
            } else {
                int poinBaru = Integer.parseInt(poinText);
                boolean isUpdated = myDB.updateData(p.getId(), namaBaru, kelasBaru, kasusBaru, poinBaru, statusBaru);

                if (isUpdated) {
                    Toast.makeText(this, "Data berhasil diupdate!", Toast.LENGTH_SHORT).show();
                    loadData();
                    alertDialog.dismiss();
                } else {
                    Toast.makeText(this, "Gagal update data", Toast.LENGTH_SHORT).show();
                }
            }
        });

        alertDialog.show();
    }
}