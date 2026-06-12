package com.example.rekapbk;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class LapKelasActivity extends AppCompatActivity {

    private DBHelper myDB;
    private RecyclerView rvLapKelas;
    private KelasAdapter adapter;
    private List<KelasStat> listKelas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lap_kelas);

        myDB = new DBHelper(this);

        ImageView btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        rvLapKelas = findViewById(R.id.rvLapKelas);
        rvLapKelas.setLayoutManager(new LinearLayoutManager(this));

        listKelas = new ArrayList<>();
        adapter = new KelasAdapter(listKelas);
        rvLapKelas.setAdapter(adapter);

        loadRekapData();
    }

    private void loadRekapData() {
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