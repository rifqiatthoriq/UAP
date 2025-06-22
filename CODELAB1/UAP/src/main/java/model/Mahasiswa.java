package model;

import java.time.LocalDate;

public class Mahasiswa {
    private String nim;
    private String nama;
    private String prodi;
    private int angkatan;
    private LocalDate tanggal;

    public Mahasiswa(String nim, String nama, String prodi, int angkatan, LocalDate tanggal) {
        this.nim = nim;
        this.nama = nama;
        this.prodi = prodi;
        this.angkatan = angkatan;
        this.tanggal = tanggal;
    }

    public String getNim() { return nim; }
    public String getNama() { return nama; }
    public String getProdi() { return prodi; }
    public int getAngkatan() { return angkatan; }
    public LocalDate getTanggal() { return tanggal; }

    public String toCSV() {
        return nim + "," + nama + "," + prodi + "," + angkatan + "," + tanggal;
    }
}

