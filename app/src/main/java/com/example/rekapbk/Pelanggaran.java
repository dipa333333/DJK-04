package com.example.rekapbk; // Sesuaikan package kamu

public class Pelanggaran {
    private String id, nama, kelas, kasus;

    public Pelanggaran(String id, String nama, String kelas, String kasus) {
        this.id = id;
        this.nama = nama;
        this.kelas = kelas;
        this.kasus = kasus;
    }

    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getKelas() { return kelas; }
    public String getKasus() { return kasus; }
}