/*
 * Mata Kuliah     : Pemrograman Berbasis Objek
 * Kelas           : IF504
 * Nama Mahasiswa  : Robi Setia Permadi
 * NIM             : 230401010102
 */

package com.payroll.interfaces;

// Interface untuk perhitungan gaji
public interface ISalary {
    double calculateTotalSalary();
    double calculateBaseSalary();
    double calculateOvertimePay();
    double calculateChildAllowance(int jumlahAnak);
    double calculateWifeAllowance();
    double calculateLateDeduction();
    double calculateEarlyLeaveDeduction();
}
