#!/bin/bash

cd src
javac com/payroll/interfaces/ISalary.java
javac com/payroll/model/Presensi.java
javac com/payroll/model/Employee.java
javac com/payroll/employee/Supervisor.java
javac com/payroll/employee/HRD.java
javac com/payroll/employee/Teknisi.java
javac com/payroll/employee/Karyawan.java
javac com/payroll/Main.java
java com.payroll.Main
