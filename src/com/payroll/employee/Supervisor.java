/*
 * Mata Kuliah     : Pemrograman Berbasis Objek
 * Kelas           : IF504
 * Nama Mahasiswa  : Robi Setia Permadi
 * NIM             : 230401010102
 */

package com.payroll.employee;

import com.payroll.model.Employee;
import com.payroll.model.Presensi;

// Class Supervisor dengan kode SPV
public class Supervisor extends Employee {
    
    private static final double GAJI_POKOK = 10000000;
    private static final double TRANSPORT = 1000000;
    private static final double LEMBUR_PER_JAM = 10000;
    private static final double TUNJANGAN_ISTRI = 300000;
    private static final double TUNJANGAN_ANAK_1 = 100000;
    private static final double TUNJANGAN_ANAK_LEBIH_1 = 200000;
    
    public Supervisor(String nip, String nama, Presensi presensi, boolean hasWife, int jumlahAnak) {
        super(nip, nama, presensi, hasWife, jumlahAnak);
        this.kodeJabatan = "SPV";
        this.gajiPokok = GAJI_POKOK;
        this.transport = TRANSPORT;
        this.lemburPerJam = LEMBUR_PER_JAM;
        this.tunjanganIstri = TUNJANGAN_ISTRI;
        this.tunjanganAnak1 = TUNJANGAN_ANAK_1;
        this.tunjanganAnakLebih1 = TUNJANGAN_ANAK_LEBIH_1;
    }
    
    @Override
    public String getNamaJabatan() {
        return "Supervisor";
    }
}
