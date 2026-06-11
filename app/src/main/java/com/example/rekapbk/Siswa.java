package com.example.rekapbk; // Ganti sesuai nama package kamu

public class Siswa {
    private String nama;
    private String kelas;
    private String nis;

    public Siswa(String nama, String kelas, String nis) {
        this.nama = nama;
        this.kelas = kelas;
        this.nis = nis;
    }

    public String getNama() { return nama; }
    public String getKelas() { return kelas; }
    public String getNis() { return nis; }
}