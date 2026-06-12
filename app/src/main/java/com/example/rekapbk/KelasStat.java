package com.example.rekapbk;

public class KelasStat {
    private String namaKelas;
    private int jumlahKasus;

    public KelasStat(String namaKelas, int jumlahKasus) {
        this.namaKelas = namaKelas;
        this.jumlahKasus = jumlahKasus;
    }

    public String getNamaKelas() { return namaKelas; }
    public int getJumlahKasus() { return jumlahKasus; }
}