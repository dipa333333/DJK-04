package com.example.rekapbk;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "SimpelsDB.db";
    private static final int DATABASE_VERSION = 3;

    private static final String TABLE_NAME = "tb_pelanggaran";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAMA = "nama_siswa";
    private static final String COLUMN_KELAS = "kelas";
    private static final String COLUMN_KASUS = "jenis_kasus";
    private static final String COLUMN_POIN = "poin";
    private static final String COLUMN_STATUS = "status";

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NAMA + " TEXT, " +
                COLUMN_KELAS + " TEXT, " +
                COLUMN_KASUS + " TEXT, " +
                COLUMN_POIN + " INTEGER, " +
                COLUMN_STATUS + " TEXT)"; // Ditambahkan ke tabel
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // --- CRUD DASAR ---

    public boolean insertData(String nama, String kelas, String kasus, int poin, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COLUMN_NAMA, nama);
        contentValues.put(COLUMN_KELAS, kelas);
        contentValues.put(COLUMN_KASUS, kasus);
        contentValues.put(COLUMN_POIN, poin);
        contentValues.put(COLUMN_STATUS, status);
        long result = db.insert(TABLE_NAME, null, contentValues);
        return result != -1;
    }

    public Cursor getAllData() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME + " ORDER BY " + COLUMN_ID + " DESC", null);
    }

    public boolean updateData(String id, String nama, String kelas, String kasus, int poin, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COLUMN_NAMA, nama);
        contentValues.put(COLUMN_KELAS, kelas);
        contentValues.put(COLUMN_KASUS, kasus);
        contentValues.put(COLUMN_POIN, poin);
        contentValues.put(COLUMN_STATUS, status);
        db.update(TABLE_NAME, contentValues, "id = ?", new String[]{id});
        return true;
    }

    public Integer deleteData(String id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_NAME, "id = ?", new String[]{id});
    }

    // --- FUNGSI KHUSUS DASHBOARD ---

    public Cursor getLatestData(int limit) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME + " ORDER BY " + COLUMN_ID + " DESC LIMIT " + limit, null);
    }

    public int getTotalKasus() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_NAME, null);
        int count = 0;
        if(cursor.moveToFirst()) count = cursor.getInt(0);
        cursor.close();
        return count;
    }

    public int getTotalSiswa() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(DISTINCT " + COLUMN_NAMA + ") FROM " + TABLE_NAME, null);
        int count = 0;
        if(cursor.moveToFirst()) count = cursor.getInt(0);
        cursor.close();
        return count;
    }

    public int getTotalPoin() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT SUM(" + COLUMN_POIN + ") FROM " + TABLE_NAME, null);
        int sum = 0;
        if(cursor.moveToFirst()) sum = cursor.getInt(0);
        cursor.close();
        return sum;
    }

    // --- FUNGSI KHUSUS STATUS UNTUK HALAMAN KASUS BK ---
    public int getCountByStatus(String status) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_NAME + " WHERE " + COLUMN_STATUS + " = ?", new String[]{status});
        int count = 0;
        if(cursor.moveToFirst()) count = cursor.getInt(0);
        cursor.close();
        return count;
    }

    // --- FUNGSI KHUSUS LAPORAN KELAS ---

    public Cursor getRekapKelas() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT " + COLUMN_KELAS + ", COUNT(" + COLUMN_ID + ") as jumlah_kasus FROM " + TABLE_NAME + " GROUP BY " + COLUMN_KELAS + " ORDER BY jumlah_kasus DESC", null);
    }
}