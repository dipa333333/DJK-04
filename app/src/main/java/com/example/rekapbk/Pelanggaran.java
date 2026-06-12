package com.example.rekapbk;

public class Pelanggaran {
    private String id, nama, kelas, kasus, status;
    private int poin;

    public Pelanggaran(String id, String nama, String kelas, String kasus, int poin, String status) {
        this.id = id;
        this.nama = nama;
        this.kelas = kelas;
        this.kasus = kasus;
        this.poin = poin;
        this.status = status;
    }

    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getKelas() { return kelas; }
    public String getKasus() { return kasus; }
    public int getPoin() { return poin; }
    public String getStatus() { return status; }
}