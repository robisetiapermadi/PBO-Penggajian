/*
 * Mata Kuliah     : Pemrograman Berbasis Objek
 * Kelas           : IF504
 * Nama Mahasiswa  : Robi Setia Permadi
 * NIM             : 230401010102
 */

package com.payroll;

import com.payroll.employee.HRD;
import com.payroll.employee.Karyawan;
import com.payroll.employee.Supervisor;
import com.payroll.employee.Teknisi;
import com.payroll.interfaces.ISalary;
import com.payroll.model.Employee;
import com.payroll.model.Presensi;

// Main class untuk menjalankan program
public class Main {
    
    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println("SISTEM PENGHITUNGAN GAJI PEGAWAI");
        System.out.println("============================================================");
        System.out.println();
        
        // Contoh 1: Supervisor
        System.out.println("CONTOH 1: SUPERVISOR");
        System.out.println("------------------------------------------------------------");
        Presensi presensiSPV = new Presensi(7, 18);
        Supervisor supervisor = new Supervisor("SPV001", "Budi Santoso", presensiSPV, true, 2);
        System.out.println(supervisor.getSalaryDetail());
        
        // Contoh 2: HRD
        System.out.println("CONTOH 2: HRD");
        System.out.println("------------------------------------------------------------");
        Presensi presensiHRD = new Presensi(8, 16);
        HRD hrd = new HRD("HRD001", "Siti Rahayu", presensiHRD, true, 1);
        System.out.println(hrd.getSalaryDetail());
        
        // Contoh 3: Teknisi
        System.out.println("CONTOH 3: TEKNISI");
        System.out.println("------------------------------------------------------------");
        Presensi presensiTKN = new Presensi(7, 15);
        Teknisi teknisi = new Teknisi("TKN001", "Ahmad Wijaya", presensiTKN, false, 0);
        System.out.println(teknisi.getSalaryDetail());
        
        // Contoh 4: Karyawan
        System.out.println("CONTOH 4: KARYAWAN");
        System.out.println("------------------------------------------------------------");
        Presensi presensiKRY = new Presensi(9, 19);
        Karyawan karyawan = new Karyawan("KRY001", "Dewi Lestari", presensiKRY, true, 3);
        System.out.println(karyawan.getSalaryDetail());
        
        // Polimorfisme dengan interface ISalary
        System.out.println();
        System.out.println("============================================================");
        System.out.println("RINGKASAN GAJI (POLIMORFISME)");
        System.out.println("============================================================");
        System.out.println();
        
        ISalary[] daftarPegawai = new ISalary[4];
        daftarPegawai[0] = supervisor;
        daftarPegawai[1] = hrd;
        daftarPegawai[2] = teknisi;
        daftarPegawai[3] = karyawan;
        
        System.out.println("Ringkasan Total Gaji Seluruh Pegawai:");
        System.out.println("------------------------------------------------------------");
        double totalGajiPerusahaan = 0;
        
        for (int i = 0; i < daftarPegawai.length; i++) {
            Employee emp = (Employee) daftarPegawai[i];
            System.out.printf("%-15s %-20s Rp %,.0f\n", 
                emp.getKodeJabatan(), 
                emp.getNama(), 
                daftarPegawai[i].calculateTotalSalary());
            totalGajiPerusahaan += daftarPegawai[i].calculateTotalSalary();
        }
        
        System.out.println("------------------------------------------------------------");
        System.out.printf("TOTAL GAJI PERUSAHAAN: Rp %,.0f\n", totalGajiPerusahaan);
        System.out.println("============================================================");
        
        // Demonstrasi polimorfisme dengan method
        System.out.println();
        System.out.println("============================================================");
        System.out.println("POLIMORFISME DENGAN METHOD");
        System.out.println("============================================================");
        System.out.println();
        
        tampilkanGaji(supervisor, "Supervisor");
        tampilkanGaji(hrd, "HRD");
        tampilkanGaji(teknisi, "Teknisi");
        tampilkanGaji(karyawan, "Karyawan");
    }
    
    // Method untuk menampilkan gaji - menggunakan polimorfisme
    public static void tampilkanGaji(ISalary salary, String jabatan) {
        System.out.printf("Total Gaji %-12s : Rp %,.0f\n", jabatan, salary.calculateTotalSalary());
    }
}
