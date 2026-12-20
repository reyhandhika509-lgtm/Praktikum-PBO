# Laporan Praktikum Pemrograman Berbasis Objek
## Jobsheet 11: SOLID Principle dan Collections

**Mata Kuliah:** Praktikum Pemrograman Berbasis Objek (RTI253008)  
**Topik:** Collections (`LinkedHashMap`, `ArrayList`), Single Responsibility Principle (SRP), Open/Closed Principle (OCP), Liskov Substitution Principle (LSP), Interface Segregation Principle (ISP), dan Dependency Inversion Principle (DIP).

---

## 1. Checkpoint Output Langkah 3 (Baseline Array)

Output sebelum refactoring (7 baris):
```text
Withdrawal failed: A003: insufficient balance for a withdrawal of 70000.0
Withdrawal succeeded, new balance: 70000.0
A001 interest applied, new balance: 505000.0
A001 monthly fee: 0.0
A002 monthly fee: 15000.0
A003 interest applied, new balance: 71400.0
A003 monthly fee: 0.0
```

---

## 2. Checkpoint Output Langkah 4–6 (Collections, SRP, DIP)

Perubahan yang dilakukan:
- **Langkah 4 (`LinkedHashMap`):** Mengganti array `Account[]` pada `Bank` dengan `Map<String, Account> accounts = new LinkedHashMap<>()`.
- **Langkah 5 (`ArrayList` + SRP):** Menambahkan `TransactionType` dan `Transaction` serta `List<Transaction> history` di `Account` dan `Bank.printHistory(String)`.
- **Langkah 6 (DIP):** Membuat interface `AccountRepository` dan implementasi `InMemoryAccountRepository`, lalu menyuntikkan `AccountRepository` lewat konstruktor `Bank(AccountRepository repository)`.

Output setelah Langkah 6 (9 baris):
```text
Withdrawal failed: A003: insufficient balance for a withdrawal of 70000.0
Withdrawal succeeded, new balance: 70000.0
A001 interest applied, new balance: 505000.0
A001 monthly fee: 0.0
A002 monthly fee: 15000.0
A003 interest applied, new balance: 71400.0
A003 monthly fee: 0.0
A003 WITHDRAW 30000.0
A003 DEPOSIT 1400.0
```

---

## 3. Verifikasi Langkah 7 (OCP, LSP, ISP)

- **7a (OCP):** Nama `SavingsAccount` dan `CheckingAccount` tidak pernah muncul di dalam `Account.java` maupun `Bank.java`.
- **7b (LSP):** `Bank.processMonthEnd()` memanggil `acc.monthlyFee()` secara polimorfis tanpa `if/else` per jenis akun (`0.0` untuk A001/A003, `15000.0` untuk A002).
- **7c (ISP):** Interface `InterestBearing` hanya diimplementasikan oleh `SavingsAccount`, tidak oleh `CheckingAccount`.

---

## 4. Tugas Mandiri: `BusinessAccount`

Menambahkan `BusinessAccount extends Account` (saldo minimum Rp1.000.000, tanpa bunga, biaya bulanan `0`, dan `printInfo()` mencetak `Account type: Business`) lalu menambahkannya di `Main.java` **tanpa mengubah `Account.java` maupun `Bank.java`**.

### Output Akhir Tugas Mandiri
```text
Withdrawal failed: A003: insufficient balance for a withdrawal of 70000.0
Withdrawal succeeded, new balance: 70000.0
A001 interest applied, new balance: 505000.0
A001 monthly fee: 0.0
A002 monthly fee: 15000.0
A003 interest applied, new balance: 71400.0
A003 monthly fee: 0.0
A004 monthly fee: 0.0
A003 WITHDRAW 30000.0
A003 DEPOSIT 1400.0
A001 - Nadia - balance: 505000.0
Account type: Savings, interest rate: 0.01
A002 - Sari - balance: 200000.0
Account type: Checking, overdraft limit: 50000.0
A003 - Rian - balance: 71400.0
Account type: Savings, interest rate: 0.02
A004 - Budi - balance: 2000000.0
Account type: Business
```

Bukti prinsip SOLID pada output:
- **OCP & LSP:** `A004 monthly fee: 0.0` dan `A004 - Budi - balance: 2000000.0` + `Account type: Business` tampil normal meski `Account.java` dan `Bank.java` tidak disentuh.
- **ISP:** Tidak ada baris `A004 interest applied` karena `BusinessAccount` tidak mengimplementasikan `InterestBearing`.

---

## 5. Jawaban Pertanyaan Singkat

- **(a) Prinsip SOLID yang dibuktikan oleh tidak berubahnya `Account.java` dan `Bank.java` saat menambah `BusinessAccount`:**  
  Hal ini membuktikan **Open/Closed Principle (OCP)** dan **Liskov Substitution Principle (LSP)**. Sistem terbuka untuk perluasan (*extension*) melalui penambahan subclass `BusinessAccount` tanpa perlu memodifikasi kode `Account` maupun `Bank` yang sudah ada, dan `BusinessAccount` dapat menggantikan `Account` secara langsung pada seluruh operasi `Bank`.

- **(b) Mengapa `BusinessAccount` otomatis tidak mendapat bunga meski `Bank.java` tidak mengenalnya:**  
  `Bank.processMonthEnd()` memeriksa kapabilitas melalui abstraksi `instanceof InterestBearing`, bukan nama class konkret seperti `SavingsAccount`. Karena `BusinessAccount` tidak mengimplementasikan `InterestBearing` (sesuai **Interface Segregation Principle**), pengecekan tersebut otomatis bernilai `false` sehingga proses pemberian bunga dilewati tanpa `Bank` perlu tahu tentang keberadaan `BusinessAccount`.

- **(c) Mengapa `Bank.java` tidak perlu diubah jika `InMemoryAccountRepository` diganti implementasi database:**  
  `Bank` hanya bergantung pada abstraksi interface `AccountRepository` yang disuntikkan melalui konstruktor, bukan pada implementasi penyimpanan konkretnya. Ini dimungkinkan oleh **Dependency Inversion Principle (DIP)**, sehingga kita cukup membuat class baru yang mengimplementasikan `AccountRepository` lalu memberikannya saat membuat objek `Bank` di `Main`.
