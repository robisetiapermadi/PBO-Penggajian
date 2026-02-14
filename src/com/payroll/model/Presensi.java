/*
 * Mata Kuliah     : Pemrograman Berbasis Objek
 * Kelas           : IF504
 * Nama Mahasiswa  : Robi Setia Permadi
 * NIM             : 230401010102
 */

package com.payroll.model;

// Class untuk mencatat presensi pegawai
public class Presensi {
    private int jamMasuk;
    private int jamPulang;
    
    public static final int JAM_MASUK_NORMAL = 7;
    public static final int JAM_PULANG_NORMAL = 16;
    
    public Presensi(int jamMasuk, int jamPulang) {
        this.jamMasuk = jamMasuk;
        this.jamPulang = jamPulang;
    }
    
    public int getJamMasuk() {
        return jamMasuk;
    }
    
    public void setJamMasuk(int jamMasuk) {
        this.jamMasuk = jamMasuk;
    }
    
    public int getJamPulang() {
        return jamPulang;
    }
    
    public void setJamPulang(int jamPulang) {
        this.jamPulang = jamPulang;
    }
    
    // Hitung jam keterlambatan
    public int getJamKeterlambatan() {
        if (jamMasuk > JAM_MASUK_NORMAL) {
            return jamMasuk - JAM_MASUK_NORMAL;
        }
        return 0;
    }
    
    // Hitung jam kekurangan (pulang cepat)
    public int getJamKekurangan() {
        if (jamPulang < JAM_PULANG_NORMAL) {
            return JAM_PULANG_NORMAL - jamPulang;
        }
        return 0;
    }
    
    // Hitung jam lembur
    public int getJamLembur() {
        if (jamPulang > JAM_PULANG_NORMAL) {
            return jamPulang - JAM_PULANG_NORMAL;
        }
        return 0;
    }
    
    public boolean isTerlambat() {
        return jamMasuk > JAM_MASUK_NORMAL;
    }
    
    public boolean isPulangCepat() {
        return jamPulang < JAM_PULANG_NORMAL;
    }
    
    @Override
    public String toString() {
        return "Masuk: " + jamMasuk + ":00, Pulang: " + jamPulang + ":00";
    }
}
