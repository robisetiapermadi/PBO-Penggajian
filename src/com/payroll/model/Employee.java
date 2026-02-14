/*
 * Mata Kuliah     : Pemrograman Berbasis Objek
 * Kelas           : IF504
 * Nama Mahasiswa  : Robi Setia Permadi
 * NIM             : 230401010102
 */

package com.payroll.model;

import com.payroll.interfaces.ISalary;

// Abstract class Employee
public abstract class Employee implements ISalary {
    protected String nip;
    protected String nama;
    protected String kodeJabatan;
    protected Presensi presensi;
    protected boolean hasWife;
    protected int jumlahAnak;
    
    // Komponen gaji
    protected double gajiPokok;
    protected double transport;
    protected double lemburPerJam;
    protected double tunjanganIstri;
    protected double tunjanganAnak1;
    protected double tunjanganAnakLebih1;
    
    protected static final double POTONGAN_PER_JAM = 100000;
    
    public Employee(String nip, String nama, Presensi presensi, boolean hasWife, int jumlahAnak) {
        this.nip = nip;
        this.nama = nama;
        this.presensi = presensi;
        this.hasWife = hasWife;
        this.jumlahAnak = jumlahAnak;
    }
    
    public abstract String getNamaJabatan();
    
    @Override
    public double calculateBaseSalary() {
        double baseSalary = gajiPokok;
        baseSalary -= calculateLateDeduction();
        baseSalary -= calculateEarlyLeaveDeduction();
        return baseSalary;
    }
    
    @Override
    public double calculateOvertimePay() {
        if (presensi != null) {
            return presensi.getJamLembur() * lemburPerJam;
        }
        return 0;
    }
    
    @Override
    public double calculateChildAllowance(int jumlahAnak) {
        if (jumlahAnak <= 0) {
            return 0;
        } else if (jumlahAnak == 1) {
            return tunjanganAnak1;
        } else {
            return tunjanganAnakLebih1;
        }
    }
    
    @Override
    public double calculateWifeAllowance() {
        return hasWife ? tunjanganIstri : 0;
    }
    
    @Override
    public double calculateLateDeduction() {
        if (presensi != null && presensi.isTerlambat()) {
            return presensi.getJamKeterlambatan() * POTONGAN_PER_JAM;
        }
        return 0;
    }
    
    @Override
    public double calculateEarlyLeaveDeduction() {
        if (presensi != null && presensi.isPulangCepat()) {
            return presensi.getJamKekurangan() * POTONGAN_PER_JAM;
        }
        return 0;
    }
    
    @Override
    public double calculateTotalSalary() {
        double total = calculateBaseSalary();
        total += transport;
        total += calculateOvertimePay();
        total += calculateWifeAllowance();
        total += calculateChildAllowance(jumlahAnak);
        return total;
    }
    
    // Getter dan Setter
    public String getNip() { return nip; }
    public void setNip(String nip) { this.nip = nip; }
    
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    
    public String getKodeJabatan() { return kodeJabatan; }
    
    public Presensi getPresensi() { return presensi; }
    public void setPresensi(Presensi presensi) { this.presensi = presensi; }
    
    public boolean isHasWife() { return hasWife; }
    public void setHasWife(boolean hasWife) { this.hasWife = hasWife; }
    
    public int getJumlahAnak() { return jumlahAnak; }
    public void setJumlahAnak(int jumlahAnak) { this.jumlahAnak = jumlahAnak; }
    
    public double getGajiPokok() { return gajiPokok; }
    public double getTransport() { return transport; }
    public double getLemburPerJam() { return lemburPerJam; }
    
    // Menampilkan detail gaji
    public String getSalaryDetail() {
        String result = "";
        result += "=================================================\n";
        result += "DETAIL GAJI PEGAWAI\n";
        result += "=================================================\n";
        result += "NIP           : " + nip + "\n";
        result += "Nama          : " + nama + "\n";
        result += "Jabatan       : " + getNamaJabatan() + " (" + kodeJabatan + ")\n";
        result += "Presensi      : " + presensi + "\n";
        result += "-------------------------------------------------\n";
        result += "KOMPONEN GAJI:\n";
        result += "-------------------------------------------------\n";
        result += "Gaji Pokok    : Rp " + String.format("%,.0f", gajiPokok) + "\n";
        result += "Pot. Terlambat: Rp " + String.format("%,.0f", calculateLateDeduction()) + " (" + (presensi != null ? presensi.getJamKeterlambatan() : 0) + " jam)\n";
        result += "Pot. Pulang   : Rp " + String.format("%,.0f", calculateEarlyLeaveDeduction()) + " (" + (presensi != null ? presensi.getJamKekurangan() : 0) + " jam)\n";
        result += "Gaji Bersih   : Rp " + String.format("%,.0f", calculateBaseSalary()) + "\n";
        result += "-------------------------------------------------\n";
        result += "Transport     : Rp " + String.format("%,.0f", transport) + "\n";
        result += "Lembur        : Rp " + String.format("%,.0f", calculateOvertimePay()) + " (" + (presensi != null ? presensi.getJamLembur() : 0) + " jam x Rp " + String.format("%,.0f", lemburPerJam) + ")\n";
        result += "Tunj. Istri   : Rp " + String.format("%,.0f", calculateWifeAllowance()) + "\n";
        result += "Tunj. Anak    : Rp " + String.format("%,.0f", calculateChildAllowance(jumlahAnak)) + " (" + jumlahAnak + " anak)\n";
        result += "=================================================\n";
        result += "TOTAL GAJI    : Rp " + String.format("%,.0f", calculateTotalSalary()) + "\n";
        result += "=================================================\n";
        return result;
    }
}
