package com.example.rekapbk; // Sesuaikan dengan nama package kamu

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "SimpelsDB.db";
    private static final int DATABASE_VERSION = 1;

    // Nama Tabel dan Kolom
    private static final String TABLE_NAME = "tb_pelanggaran";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAMA = "nama_siswa";
    private static final String COLUMN_KELAS = "kelas";
    private static final String COLUMN_KASUS = "jenis_kasus";

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NAMA + " TEXT, " +
                COLUMN_KELAS + " TEXT, " +
                COLUMN_KASUS + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // --- C: CREATE (Insert Data) ---
    public boolean insertData(String nama, String kelas, String kasus) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COLUMN_NAMA, nama);
        contentValues.put(COLUMN_KELAS, kelas);
        contentValues.put(COLUMN_KASUS, kasus);

        long result = db.insert(TABLE_NAME, null, contentValues);
        return result != -1; // Mengembalikan true jika berhasil, false jika gagal
    }

    // --- R: READ (Ambil Semua Data) ---
    public Cursor getAllData() {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME + " ORDER BY " + COLUMN_ID + " DESC", null);
    }

    // --- U: UPDATE (Edit Data) ---
    public boolean updateData(String id, String nama, String kelas, String kasus) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COLUMN_NAMA, nama);
        contentValues.put(COLUMN_KELAS, kelas);
        contentValues.put(COLUMN_KASUS, kasus);

        db.update(TABLE_NAME, contentValues, "id = ?", new String[]{id});
        return true;
    }

    // --- D: DELETE (Hapus Data) ---
    public Integer deleteData(String id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_NAME, "id = ?", new String[]{id});
    }
}