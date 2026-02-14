/*
 * Mata Kuliah     : Pemrograman Berbasis Objek
 * Kelas           : IF504
 * Nama Mahasiswa  : Robi Setia Permadi
 * NIM             : 230401010102
 */

package com.payroll.employee;

import com.payroll.model.Employee;
import com.payroll.model.Presensi;

// Class Karyawan dengan kode KRY
public class Karyawan extends Employee {
    
    private static final double GAJI_POKOK = 1500000;
    private static final double TRANSPORT = 250000;
    private static final double LEMBUR_PER_JAM = 5000;
    private static final double TUNJANGAN_ISTRI = 200000;
    private static final double TUNJANGAN_ANAK_1 = 60000;
    private static final double TUNJANGAN_ANAK_LEBIH_1 = 130000;
    
    public Karyawan(String nip, String nama, Presensi presensi, boolean hasWife, int jumlahAnak) {
        super(nip, nama, presensi, hasWife, jumlahAnak);
        this.kodeJabatan = "KRY";
        this.gajiPokok = GAJI_POKOK;
        this.transport = TRANSPORT;
        this.lemburPerJam = LEMBUR_PER_JAM;
        this.tunjanganIstri = TUNJANGAN_ISTRI;
        this.tunjanganAnak1 = TUNJANGAN_ANAK_1;
        this.tunjanganAnakLebih1 = TUNJANGAN_ANAK_LEBIH_1;
    }
    
    @Override
    public String getNamaJabatan() {
        return "Karyawan";
    }
}
