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
