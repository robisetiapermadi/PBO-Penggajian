# Sistem Penggajian Pegawai

Program untuk menghitung gaji pegawai berdasarkan presensi dan lembur menggunakan konsep OOP (Interface, Polimorfisme, Package).

## Struktur Package

```
com.payroll
├── interfaces/
│   └── ISalary.java
├── model/
│   ├── Presensi.java
│   └── Employee.java
├── employee/
│   ├── Supervisor.java
│   ├── HRD.java
│   ├── Teknisi.java
│   └── Karyawan.java
└── Main.java
```

## Cara Compile & Run

```bash
cd src
javac com/payroll/interfaces/ISalary.java
javac com/payroll/model/Presensi.java
javac com/payroll/model/Employee.java
javac com/payroll/employee/*.java
javac com/payroll/Main.java
java com.payroll.Main
```

## Ketentuan

### Jam Kerja
- Jam berupa angka 1-24
- Jam kerja normal: 07:00 - 16:00
- Jika masuk > jam 7, dianggap terlambat
- Jika pulang < jam 16, dianggap pulang cepat
- Jika pulang > jam 16, dianggap lembur

### Potongan
- Keterlambatan: Rp 100.000 x jam keterlambatan
- Pulang cepat: Rp 100.000 x jam kekurangan

### Kode Jabatan

| Jabatan | Kode |
|---------|------|
| Supervisor | SPV |
| HRD | HRD |
| Teknisi | TKN |
| Karyawan | KRY |

### Komponen Gaji per Jabatan

| Komponen | Supervisor | HRD | Teknisi | Karyawan |
|----------|------------|-----|---------|----------|
| Gaji Pokok | 10.000.000 | 5.000.000 | 3.000.000 | 1.500.000 |
| Transport | 1.000.000 | 750.000 | 500.000 | 250.000 |
| Lembur/jam | 10.000 | 7.500 | 5.000 | 5.000 |
| Tunj. Istri | 300.000 | 250.000 | 200.000 | 200.000 |
| Tunj. Anak 1 | 100.000 | 90.000 | 75.000 | 60.000 |
| Tunj. Anak >1 | 200.000 | 190.000 | 150.000 | 130.000 |
