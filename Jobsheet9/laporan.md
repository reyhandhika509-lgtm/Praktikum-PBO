# Laporan Praktikum Pemrograman Berbasis Objek
## Jobsheet 09: Polimorfisme

**Mata Kuliah:** Praktikum Pemrograman Berbasis Objek (RTI253008)  
**Pertemuan:** 9 (Minggu 9)  
**Topik:** Polimorfisme, *Virtual Method Invocation*, *Heterogeneous Collection*, *Polymorphic Arguments*, Operator `instanceof`, serta *Object Casting* (*Upcasting* dan *Downcasting*).

---

## Daftar Isi
1. [Percobaan 1: Bentuk Dasar Polimorfisme](#percobaan-1-bentuk-dasar-polimorfisme)
2. [Percobaan 2: Virtual Method Invocation](#percobaan-2-virtual-method-invocation)
3. [Percobaan 3: Heterogeneous Collection](#percobaan-3-heterogeneous-collection)
4. [Percobaan 4: Polymorphic Argument, instanceof, dan Casting Objek](#percobaan-4-polymorphic-argument-instanceof-dan-casting-objek)
5. [Tugas 1: Permainan Zombie, Barrier, dan Plant](#tugas-1-permainan-zombie-barrier-dan-plant)
6. [Tugas 2: Heterogeneous Collection, instanceof, dan Casting](#tugas-2-heterogeneous-collection-instanceof-dan-casting)
7. [Tugas 3: Prediksi Hasil Kompilasi & Bukti Kode](#tugas-3-prediksi-hasil-kompilasi--bukti-kode)

---

## Percobaan 1: Bentuk Dasar Polimorfisme

### 1. Kode Program

#### A. Package `id.ac.polinema.polimorfisme.gambaran`
##### `GambaranDasar.java`
```java
package id.ac.polinema.polimorfisme.gambaran;

public class GambaranDasar {
    interface Vegetarian { }
    static class Animal { }
    static class Deer extends Animal implements Vegetarian { }
    static class Lion extends Animal { }

    public static void main(String[] args) {
        Deer d = new Deer();
        Lion l = new Lion();

        Animal a = d;        // valid: Deer adalah Animal
        Animal a2 = l;       // valid: Lion adalah Animal
        Vegetarian v = d;    // valid: Deer implements Vegetarian
        // Vegetarian v2 = l; // tidak valid: Lion tidak implements Vegetarian

        System.out.println("a menunjuk objek " + a.getClass().getSimpleName());
        System.out.println("a2 menunjuk objek " + a2.getClass().getSimpleName());
        System.out.println("v menunjuk objek " + v.getClass().getSimpleName());
    }
}
```

#### B. Package `id.ac.polinema.polimorfisme.pegawai`
##### `Employee.java`
```java
package id.ac.polinema.polimorfisme.pegawai;

public class Employee {
    protected String name;

    public Employee(String name) {
        this.name = name;
    }

    public String getEmployeeInfo() {
        return "Name = " + name;
    }
}
```

##### `Payable.java`
```java
package id.ac.polinema.polimorfisme.pegawai;

public interface Payable {
    int getPaymentAmount();
}
```

##### `InternshipEmployee.java`
```java
package id.ac.polinema.polimorfisme.pegawai;

public class InternshipEmployee extends Employee {
    private int length;

    public InternshipEmployee(String name, int length) {
        super(name);
        this.length = length;
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    @Override
    public String getEmployeeInfo() {
        String info = super.getEmployeeInfo() + "\n";
        info += "Registered as internship employee for " + length + " month/s\n";
        return info;
    }
}
```

##### `PermanentEmployee.java`
```java
package id.ac.polinema.polimorfisme.pegawai;

public class PermanentEmployee extends Employee implements Payable {
    private int salary;

    public PermanentEmployee(String name, int salary) {
        super(name);
        this.salary = salary;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public int getPaymentAmount() {
        return (int) (salary + 0.05 * salary); // gaji + bonus 5%
    }

    @Override
    public String getEmployeeInfo() {
        String info = super.getEmployeeInfo() + "\n";
        info += "Registered as permanent employee with salary " + salary + "\n";
        return info;
    }
}
```

##### `ElectricityBill.java`
```java
package id.ac.polinema.polimorfisme.pegawai;

public class ElectricityBill implements Payable {
    private int kwh;
    private String category;

    public ElectricityBill(int kwh, String category) {
        this.kwh = kwh;
        this.category = category;
    }

    public int getKwh() {
        return kwh;
    }

    public void setKwh(int kwh) {
        this.kwh = kwh;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public int getPaymentAmount() {
        return kwh * getBasePrice();
    }

    public int getBasePrice() {
        return switch (category) {
            case "R-1" -> 100;
            case "R-2" -> 200;
            default -> 0;
        };
    }

    public String getBillInfo() {
        return "kWH = " + kwh + "\n"
                + "Category = " + category + " (" + getBasePrice() + " per kWH)\n";
    }
}
```

##### `MainPercobaan1.java`
```java
package id.ac.polinema.polimorfisme.pegawai;

public class MainPercobaan1 {
    public static void main(String[] args) {
        PermanentEmployee pEmp = new PermanentEmployee("Dedik", 500);
        InternshipEmployee iEmp = new InternshipEmployee("Sunarto", 5);
        ElectricityBill eBill = new ElectricityBill(5, "R-1");
        Employee e;
        Payable p;

        e = pEmp;
        System.out.println("e menunjuk objek " + e.getClass().getSimpleName());
        e = iEmp;
        System.out.println("e menunjuk objek " + e.getClass().getSimpleName());
        p = pEmp;
        System.out.println("p menunjuk objek " + p.getClass().getSimpleName());
        p = eBill;
        System.out.println("p menunjuk objek " + p.getClass().getSimpleName());
    }
}
```

### 2. Output Program

#### A. Output `GambaranDasar`:
```text
a menunjuk objek Deer
a2 menunjuk objek Lion
v menunjuk objek Deer
```

#### B. Output `MainPercobaan1`:
```text
e menunjuk objek PermanentEmployee
e menunjuk objek InternshipEmployee
p menunjuk objek PermanentEmployee
p menunjuk objek ElectricityBill
```

#### C. Catatan Eksperimen Langkah 4 dan Langkah 10:

| Perubahan | Pesan Error Kompilasi | Penjelasan |
| :--- | :--- | :--- |
| Aktifkan baris `Vegetarian v2 = l;` | `incompatible types: Lion cannot be converted to Vegetarian` | Class `Lion` tidak meng-implement interface `Vegetarian`. |
| Tambahkan `p = iEmp;` | `incompatible types: InternshipEmployee cannot be converted to Payable` | `InternshipEmployee` tidak meng-implement interface `Payable`. |
| Tambahkan `e = eBill;` | `incompatible types: ElectricityBill cannot be converted to Employee` | `ElectricityBill` bukan subclass dari `Employee`. |

### 3. Pertanyaan Percobaan 1

1. **Class apa saja yang merupakan turunan dari class Employee?**  
   **Jawab:**  
   Class `PermanentEmployee` dan `InternshipEmployee` (keduanya menggunakan `extends Employee`).

2. **Class apa saja yang meng-implements interface Payable?**  
   **Jawab:**  
   Class `PermanentEmployee` dan `ElectricityBill` (keduanya menggunakan `implements Payable`).

3. **Pada MainPercobaan1, mengapa e dapat diisi dengan objek pEmp (PermanentEmployee) dan iEmp (InternshipEmployee)?**  
   **Jawab:**  
   Karena class `PermanentEmployee` dan `InternshipEmployee` merupakan subclass dari `Employee`. Dalam konsep polimorfisme berdasar hubungan *is-a*, variabel bertipe superclass dapat secara legal menampung referensi objek dari kelas turunannya (*upcasting* implisit).

4. **Pada MainPercobaan1, mengapa p dapat diisi dengan objek pEmp (PermanentEmployee) dan eBill (ElectricityBill)?**  
   **Jawab:**  
   Karena `PermanentEmployee` dan `ElectricityBill` mengimplementasikan interface `Payable`. Variabel bertipe interface dapat menunjuk ke objek dari class mana pun asalkan class tersebut mengimplementasikan interface yang bersangkutan.

5. **Apa penyebab error pada p = iEmp; dan e = eBill;? Bandingkan dengan error pada Vegetarian v2 = l;.**  
   **Jawab:**  
   - `p = iEmp;` gagal karena `InternshipEmployee` tidak mengimplementasikan interface `Payable`.  
   - `e = eBill;` gagal karena `ElectricityBill` bukan merupakan turunan (*subclass*) dari `Employee`.  
   - Kasus ini sama persis dengan `Vegetarian v2 = l;` pada `GambaranDasar`, di mana `Lion` tidak mengimplementasikan `Vegetarian`. Compiler Java selalu melakukan *type-checking* ketat dan menolak penugasan jika tidak ada hubungan pewarisan (*inheritance*) atau realisasi antarmuka (*interface implementation*).

6. **Pada GambaranDasar, variabel a bertipe Animal, tetapi getClass() menampilkan Deer. Apa beda tipe referensi dan tipe objek?**  
   **Jawab:**  
   - **Tipe referensi (*compile-time type*):** Tipe dari variabel yang dideklarasikan (`Animal a`), yang menentukan anggota method/atribut apa saja yang diizinkan untuk dipanggil saat kompilasi.  
   - **Tipe objek (*runtime / dynamic type*):** Tipe dari objek riil yang dibentuk di memori heap melalui operator `new` (`new Deer()`). Method `getClass()` mengembalikan tipe objek riil saat runtime.

7. **Ambil kesimpulan tentang konsep dan bentuk dasar polimorfisme.**  
   **Jawab:**  
   Polimorfisme memungkinkan satu variabel referensi bertipe superclass atau interface untuk menunjuk berbagai jenis objek dari subclass atau implementor-nya. Ini memberikan fleksibilitas tinggi dan mempermudah ekstensibilitas kode.

---

## Percobaan 2: Virtual Method Invocation

### 1. Kode Program

#### `MainPercobaan2.java`
```java
package id.ac.polinema.polimorfisme.pegawai;

public class MainPercobaan2 {
    public static void main(String[] args) {
        PermanentEmployee pEmp = new PermanentEmployee("Dedik", 500);
        Employee e;
        e = pEmp;
        System.out.println(e.getEmployeeInfo());
        System.out.println("------------------");
        System.out.println(pEmp.getEmployeeInfo());

        InternshipEmployee iEmp = new InternshipEmployee("Sunarto", 5);
        e = iEmp;
        System.out.println("------------------");
        System.out.println(e.getEmployeeInfo()); // pernyataan sama, objek berbeda
    }
}
```

### 2. Output Program

```text
Name = Dedik
Registered as permanent employee with salary 500

------------------
Name = Dedik
Registered as permanent employee with salary 500

------------------
Name = Sunarto
Registered as internship employee for 5 month/s
```

#### Catatan Eksperimen Langkah 4:
Menambahkan `System.out.println(e.getSalary());` saat `e` bertipe `Employee` menghasilkan error:
```text
cannot find symbol
  symbol:   method getSalary()
  location: variable e of type Employee
```

### 3. Pertanyaan Percobaan 2

1. **Pada langkah 1, mengapa e.getEmployeeInfo() dan pEmp.getEmployeeInfo() menghasilkan hasil yang sama?**  
   **Jawab:**  
   Karena variabel `e` dan `pEmp` sama-sama menunjuk ke instansi objek yang sama di memori heap, yaitu objek `PermanentEmployee` ("Dedik"). Melalui mekanisme polimorfisme, JVM menjalankan implementasi method milik objek riilnya.

2. **Mengapa pemanggilan e.getEmployeeInfo() disebut pemanggilan method virtual, sedangkan pEmp.getEmployeeInfo() tidak?**  
   **Jawab:**  
   Pada `e.getEmployeeInfo()`, tipe referensi (`Employee`) berbeda dari tipe objek aslinya (`PermanentEmployee`), sehingga JVM harus melakukan *dynamic dispatch* saat runtime untuk menentukan versi method mana yang harus dieksekusi. Sementara pada `pEmp.getEmployeeInfo()`, tipe referensi dan objeknya identik (`PermanentEmployee`), sehingga tidak ada ambiguitas hierarki polimorfik.

3. **Jelaskan maksud virtual method invocation. Mengapa disebut virtual?**  
   **Jawab:**  
   *Virtual method invocation* adalah pemanggilan method yang di-override melalui variabel referensi superclass, di mana versi method yang dijalankan ditentukan secara dinamis oleh JVM saat program berjalan (*runtime*), bukan saat kompilasi. Disebut "virtual" karena method yang tampak dipanggil oleh compiler (milik superclass) berbeda dari method nyata yang dieksekusi oleh mesin Java (milik subclass).

4. **Pada langkah 3, mengapa pernyataan e.getEmployeeInfo() yang sama menghasilkan keluaran berbeda?**  
   **Jawab:**  
   Karena nilai referensi `e` telah diubah untuk menunjuk ke objek baru bertipe `InternshipEmployee` ("Sunarto"). JVM selalu melihat objek riil yang sedang ditunjuk saat method dipanggil, sehingga method `getEmployeeInfo()` milik `InternshipEmployee` yang dieksekusi.

5. **Pada langkah 4, mengapa e.getSalary() ditolak compiler padahal objek yang ditunjuk e adalah PermanentEmployee?**  
   **Jawab:**  
   Karena compiler Java hanya memeriksa ketersediaan method berdasarkan **tipe referensi** variabel (`Employee`), bukan tipe objek yang ditunjuk. Karena method `getSalary()` tidak dideklarasikan di class `Employee`, compiler menolaknya. Untuk mengaksesnya, diperlukan *downcasting* eksplisit ke `PermanentEmployee`.

---

## Percobaan 3: Heterogeneous Collection

### 1. Kode Program

#### `MainPercobaan3.java`
```java
package id.ac.polinema.polimorfisme.pegawai;

public class MainPercobaan3 {
    public static void main(String[] args) {
        PermanentEmployee pEmp = new PermanentEmployee("Dedik", 500);
        InternshipEmployee iEmp = new InternshipEmployee("Sunarto", 5);
        ElectricityBill eBill = new ElectricityBill(5, "R-1");

        Employee[] e = {pEmp, iEmp};
        Payable[] p = {pEmp, eBill};
        // Employee[] e2 = {pEmp, iEmp, eBill}; // tidak valid

        for (Employee emp : e) {
            System.out.println(emp.getEmployeeInfo());
        }

        int total = 0;
        for (Payable tagihan : p) {
            total += tagihan.getPaymentAmount();
        }
        System.out.println("Total tagihan bulan ini = " + total);
    }
}
```

### 2. Output Program

```text
Name = Dedik
Registered as permanent employee with salary 500

Name = Sunarto
Registered as internship employee for 5 month/s

Total tagihan bulan ini = 1025
```

#### Catatan Eksperimen Langkah 3:
Mengaktifkan baris `Employee[] e2 = {pEmp, iEmp, eBill};` memicu error:
```text
incompatible types: ElectricityBill cannot be converted to Employee
```

### 3. Pertanyaan Percobaan 3

1. **Mengapa array e dapat berisi objek pEmp (PermanentEmployee) dan iEmp (InternshipEmployee) yang bertipe berbeda?**  
   **Jawab:**  
   Karena array `e` bertipe superclass `Employee[]`. Menurut aturan polimorfisme, elemen array bertipe superclass dapat diisi oleh objek dari semua subclass turunannya. Array yang menampung berbagai variasi turunan objek ini disebut *heterogeneous collection*.

2. **Mengapa array p dapat berisi objek pEmp (PermanentEmployee) dan eBill (ElectricityBill) yang bertipe berbeda?**  
   **Jawab:**  
   Karena array `p` bertipe interface `Payable[]`. Objek `pEmp` dan `eBill` sama-sama mengimplementasikan interface `Payable`, sehingga keduanya bertipe sah sebagai elemen `Payable`.

3. **Mengapa terjadi error pada Employee[] e2 = {pEmp, iEmp, eBill};?**  
   **Jawab:**  
   Karena class `ElectricityBill` tidak mewarisi class `Employee` (bukan turunan dari `Employee`), sehingga compiler menolak memasukkan objek `eBill` ke dalam array bertipe `Employee[]`.

4. **Pada perulangan for (Employee emp : e), mengapa setiap elemen menghasilkan teks yang berbeda padahal pemanggilannya sama? Hubungkan dengan Percobaan 2.**  
   **Jawab:**  
   Karena terjadi *virtual method invocation* pada setiap elemen perulangan. Pada iterasi pertama, `emp` menunjuk ke objek `PermanentEmployee` sehingga method `getEmployeeInfo()` milik `PermanentEmployee` yang dipanggil. Pada iterasi kedua, `emp` menunjuk ke `InternshipEmployee`, sehingga versi `InternshipEmployee` yang dijalankan.

---

## Percobaan 4: Polymorphic Argument, instanceof, dan Casting Objek

### 1. Kode Program

#### `Owner.java`
```java
package id.ac.polinema.polimorfisme.pegawai;

public class Owner {
    public void pay(Payable p) {
        System.out.println("Total payment = " + p.getPaymentAmount());
        if (p instanceof ElectricityBill) {
            ElectricityBill eb = (ElectricityBill) p;
            System.out.println(eb.getBillInfo());
        } else if (p instanceof PermanentEmployee) {
            PermanentEmployee pe = (PermanentEmployee) p;
            System.out.println(pe.getEmployeeInfo());
        }
    }

    public void showMyEmployee(Employee e) {
        System.out.println(e.getEmployeeInfo());
        if (e instanceof PermanentEmployee) {
            System.out.println("You have to pay her/him monthly!!!");
        } else {
            System.out.println("No need to pay him/her :)");
        }
    }
}
```

#### `MainPercobaan4.java`
```java
package id.ac.polinema.polimorfisme.pegawai;

public class MainPercobaan4 {
    public static void main(String[] args) {
        Owner ow = new Owner();

        ElectricityBill eBill = new ElectricityBill(5, "R-1");
        ow.pay(eBill); // bayar tagihan listrik
        System.out.println("------------------------------");

        PermanentEmployee pEmp = new PermanentEmployee("Dedik", 500);
        ow.pay(pEmp); // bayar pegawai tetap
        System.out.println("------------------------------");

        InternshipEmployee iEmp = new InternshipEmployee("Sunarto", 5);
        ow.showMyEmployee(pEmp); // info pegawai tetap
        System.out.println("------------------------------");
        ow.showMyEmployee(iEmp); // info pegawai magang
    }
}
```

#### `Eksperimen4.java` (Langkah 4)
```java
package id.ac.polinema.polimorfisme.pegawai;

public class Eksperimen4 {
    public static void main(String[] args) {
        Employee e = new InternshipEmployee("Sunarto", 5);
        System.out.println("Sebelum casting");
        PermanentEmployee pe = (PermanentEmployee) e;
        System.out.println("Sesudah casting: " + pe.getSalary());
    }
}
```

### 2. Output Program

#### A. Output `MainPercobaan4`:
```text
Total payment = 500
kWH = 5
Category = R-1 (100 per kWH)

------------------------------
Total payment = 525
Name = Dedik
Registered as permanent employee with salary 500

------------------------------
Name = Dedik
Registered as permanent employee with salary 500

You have to pay her/him monthly!!!
------------------------------
Name = Sunarto
Registered as internship employee for 5 month/s

No need to pay him/her :)
```

#### B. Output `Eksperimen4`:
```text
Sebelum casting
Exception in thread "main" java.lang.ClassCastException: class id.ac.polinema.polimorfisme.pegawai.InternshipEmployee cannot be cast to class id.ac.polinema.polimorfisme.pegawai.PermanentEmployee
	at id.ac.polinema.polimorfisme.pegawai.Eksperimen4.main(Eksperimen4.java:7)
```

### 3. Pertanyaan Percobaan 4

1. **Pada MainPercobaan4, mengapa ow.pay(eBill) dan ow.pay(pEmp) dapat dilakukan, padahal parameter pay() bertipe Payable? Perhatikan bahwa eBill adalah ElectricityBill dan pEmp adalah PermanentEmployee.**  
   **Jawab:**  
   Karena parameter bertipe `Payable` merupakan parameter polimorfik (*polymorphic argument*). Karena `ElectricityBill` dan `PermanentEmployee` mengimplementasikan interface `Payable`, kedua objek tersebut secara otomatis di-*upcast* menjadi referensi bertipe `Payable` ketika dilewatkan ke method `pay()`.

2. **Apa tujuan membuat parameter bertipe Payable pada method pay() di class Owner?**  
   **Jawab:**  
   Tujuannya untuk mencapai abstraksi dan *loose coupling*. Method `pay()` dapat memproses tagihan apa pun yang memiliki kontrak pembayaran (`Payable`) tanpa perlu membuat overload method baru setiap kali ada jenis tagihan baru.

3. **Mengapa ow.pay(iEmp) menyebabkan error?**  
   **Jawab:**  
   Karena class `InternshipEmployee` tidak mengimplementasikan interface `Payable`, sehingga objek `iEmp` tidak memenuhi kontrak tipe data parameter method `pay(Payable p)`.

4. **Pada Owner, untuk apa sintaks p instanceof ElectricityBill diperlukan?**  
   **Jawab:**  
   Untuk memverifikasi tipe objek sebenarnya yang sedang ditunjuk oleh `p` saat runtime sebelum dilakukan *downcasting*. Ini mencegah terjadinya error fatal `ClassCastException`.

5. **Pada Owner, untuk apa casting (ElectricityBill) p diperlukan? Mengapa objek p bertipe Payable harus di-cast ke eb bertipe ElectricityBill? Petunjuk: method apa yang dikenal oleh tipe Payable?**  
   **Jawab:**  
   Karena tipe referensi `Payable` hanya mengenal method yang ada di interfacenya, yaitu `getPaymentAmount()`. Tipe `Payable` tidak mengenal method `getBillInfo()`. Agar compiler mengizinkan pemanggilan `getBillInfo()`, referensi `p` harus di-*downcast* secara eksplisit ke `ElectricityBill`.

6. **Pada Eksperimen4, mengapa kode lolos kompilasi tetapi gagal saat dijalankan? Bagaimana instanceof mencegah kegagalan tersebut?**  
   **Jawab:**  
   - *Lolos kompilasi:* Karena compiler melihat bahwa `PermanentEmployee` dan `Employee` berada dalam hierarki pewarisan yang sama, sehingga kemungkinan casting dianggap masuk akal.  
   - *Gagal runtime:* Karena objek nyata di memori adalah `InternshipEmployee`, bukan `PermanentEmployee`. JVM menolak konversi yang tidak valid ini dan melempar `ClassCastException`.  
   - *Peran `instanceof`:* Dengan pengecekan `if (e instanceof PermanentEmployee)`, blok casting hanya akan dieksekusi jika tipe objeknya memang benar sesuai, sehingga runtime exception dapat dicegah.

---

## Tugas 1: Permainan Zombie, Barrier, dan Plant

### 1. Deskripsi Tugas
- Membangun hierarki permainan di mana `WalkingZombie` dan `JumpingZombie` mewarisi `Zombie` yang mengimplementasikan `Destroyable`.
- `Barrier` mengimplementasikan `Destroyable`.
- `Plant` menerima parameter `Destroyable` pada method `doDestroy(Destroyable d)` dan memanggil `d.destroyed()`.
- Pengurangan health saat `destroyed()`:
  - `WalkingZombie`: `health -= health * 20 / 100`
  - `JumpingZombie`: `health -= health * 10 / 100`
  - `Barrier`: `strength = strength * 9 / 10`

### 2. Kode Program

#### `Destroyable.java`
```java
package id.ac.polinema.polimorfisme.zombie;

public interface Destroyable {
    void destroyed();
}
```

#### `Zombie.java`
```java
package id.ac.polinema.polimorfisme.zombie;

public abstract class Zombie implements Destroyable {
    protected int health;
    protected int level;

    public Zombie(int health, int level) {
        this.health = health;
        this.level = level;
    }

    public abstract void heal();

    @Override
    public abstract void destroyed();

    public String getZombieInfo() {
        return "Health = " + health + "\n"
                + "Level = " + level + "\n";
    }
}
```

#### `WalkingZombie.java`
```java
package id.ac.polinema.polimorfisme.zombie;

public class WalkingZombie extends Zombie {
    public WalkingZombie(int health, int level) {
        super(health, level);
    }

    @Override
    public void heal() {
        int bonus = switch (level) {
            case 1 -> health * 10 / 100;
            case 2 -> health * 30 / 100;
            case 3 -> health * 40 / 100;
            default -> 0;
        };
        health = Math.min(100, health + bonus);
    }

    @Override
    public void destroyed() {
        health -= health * 20 / 100;
    }

    @Override
    public String getZombieInfo() {
        return "Walking Zombie Data = \n" + super.getZombieInfo();
    }
}
```

#### `JumpingZombie.java`
```java
package id.ac.polinema.polimorfisme.zombie;

public class JumpingZombie extends Zombie {
    public JumpingZombie(int health, int level) {
        super(health, level);
    }

    @Override
    public void heal() {
        int bonus = switch (level) {
            case 1 -> health * 30 / 100;
            case 2 -> health * 40 / 100;
            case 3 -> health * 50 / 100;
            default -> 0;
        };
        health = Math.min(100, health + bonus);
    }

    @Override
    public void destroyed() {
        health -= health * 10 / 100;
    }

    @Override
    public String getZombieInfo() {
        return "Jumping Zombie Data = \n" + super.getZombieInfo();
    }
}
```

#### `Barrier.java`
```java
package id.ac.polinema.polimorfisme.zombie;

public class Barrier implements Destroyable {
    private int strength;

    public Barrier(int strength) {
        this.strength = strength;
    }

    public void setStrength(int strength) {
        this.strength = strength;
    }

    public int getStrength() {
        return strength;
    }

    @Override
    public void destroyed() {
        strength = strength * 9 / 10;
    }

    public String getBarrierInfo() {
        return "Barrier Strength = " + strength + "\n";
    }
}
```

#### `Plant.java`
```java
package id.ac.polinema.polimorfisme.zombie;

public class Plant {
    public void doDestroy(Destroyable d) {
        d.destroyed();
    }
}
```

#### `MainTugas1.java`
```java
package id.ac.polinema.polimorfisme.zombie;

public class MainTugas1 {
    public static void main(String[] args) {
        WalkingZombie wz = new WalkingZombie(100, 1);
        JumpingZombie jz = new JumpingZombie(100, 2);
        Barrier b = new Barrier(100);
        Plant p = new Plant();

        System.out.println(wz.getZombieInfo());
        System.out.println(jz.getZombieInfo());
        System.out.println(b.getBarrierInfo());
        System.out.println("----------------------");

        for (int i = 0; i < 4; i++) { // hancurkan 4 kali
            p.doDestroy(wz);
            p.doDestroy(jz);
            p.doDestroy(b);
        }

        System.out.println(wz.getZombieInfo());
        System.out.println(jz.getZombieInfo());
        System.out.println(b.getBarrierInfo());
    }
}
```

### 3. Output Program
```text
Walking Zombie Data = 
Health = 100
Level = 1

Jumping Zombie Data = 
Health = 100
Level = 2

Barrier Strength = 100

----------------------
Walking Zombie Data = 
Health = 42
Level = 1

Jumping Zombie Data = 
Health = 66
Level = 2

Barrier Strength = 64
```

### 4. Pertanyaan Analisis Tugas 1

(a) **Mengapa Plant.doDestroy() dapat menerima WalkingZombie, JumpingZombie, dan Barrier padahal ketiganya tidak berada dalam satu hierarki class?**  
**Jawab:**  
Karena method `Plant.doDestroy(Destroyable d)` menerima parameter bertipe interface `Destroyable`. Baik class `Zombie` (induk dari `WalkingZombie` dan `JumpingZombie`) maupun class `Barrier` sama-sama mengimplementasikan interface `Destroyable`. Interface memungkinkan polimorfisme antar-class yang berbeda hierarki.

(b) **Pada d.destroyed() di dalam Plant, apa tipe referensi dan tipe objek, dan versi destroyed() mana yang dijalankan untuk tiap pemanggilan di MainTugas1?**  
**Jawab:**  
- **Tipe referensi:** `Destroyable` (tipe parameter method).  
- **Tipe objek & versi yang dieksekusi:**  
  1. Untuk `wz`: Tipe objeknya adalah `WalkingZombie`, sehingga yang dieksekusi adalah `destroyed()` milik `WalkingZombie` (health berkurang 20%).  
  2. Untuk `jz`: Tipe objeknya adalah `JumpingZombie`, sehingga yang dieksekusi adalah `destroyed()` milik `JumpingZombie` (health berkurang 10%).  
  3. Untuk `b`: Tipe objeknya adalah `Barrier`, sehingga yang dieksekusi adalah `destroyed()` milik `Barrier` (strength berkurang 10%).

(c) **Apa yang terjadi bila Anda menulis new Zombie(100, 1)? Tuliskan pesan errornya.**  
**Jawab:**  
Terjadi error kompilasi karena class `Zombie` dideklarasikan sebagai abstract class.  
*Pesan error:*
```text
error: Zombie is abstract; cannot be instantiated
```

---

## Tugas 2: Heterogeneous Collection, instanceof, dan Casting

### 1. Kode Program

#### `MainTugas2.java`
```java
package id.ac.polinema.polimorfisme.zombie;

public class MainTugas2 {
    public static void main(String[] args) {
        WalkingZombie wz = new WalkingZombie(100, 1);
        JumpingZombie jz = new JumpingZombie(100, 2);
        Barrier b = new Barrier(100);
        Plant p = new Plant();

        Destroyable[] list = {wz, jz, b};

        // Hancurkan semua elemen array sebanyak 4 kali menggunakan Plant
        for (int i = 0; i < 4; i++) {
            for (Destroyable d : list) {
                p.doDestroy(d);
            }
        }

        // Telusuri array:
        // Jika elemen berupa Zombie, cast ke Zombie, panggil heal(), lalu cetak getZombieInfo().
        // Jika elemen berupa Barrier, cast ke Barrier lalu cetak getBarrierInfo().
        for (Destroyable d : list) {
            if (d instanceof Zombie) {
                Zombie z = (Zombie) d;
                z.heal();
                System.out.println(z.getZombieInfo());
            } else if (d instanceof Barrier) {
                Barrier bar = (Barrier) d;
                System.out.println(bar.getBarrierInfo());
            }
        }
    }
}
```

### 2. Output Program
```text
Walking Zombie Data = 
Health = 46
Level = 1

Jumping Zombie Data = 
Health = 92
Level = 2

Barrier Strength = 64
```

### 3. Pertanyaan Analisis Tugas 2

(a) **Mengapa array harus bertipe Destroyable, bukan Zombie?**  
**Jawab:**  
Karena array tersebut harus dapat menampung objek `Barrier` di samping objek-objek `Zombie`. Class `Barrier` bukan merupakan turunan dari class `Zombie`. Tipe bersama (*common supertype*) dari Zombie dan Barrier adalah interface `Destroyable`.

(b) **Mengapa casting ke Zombie diperlukan sebelum memanggil heal()?**  
**Jawab:**  
Karena method `heal()` didefinisikan pada class `Zombie`, bukan pada interface `Destroyable`. Tipe referensi elemen array adalah `Destroyable`, sehingga compiler tidak mengenali method `heal()` tanpa adanya *downcasting* eksplisit ke `Zombie`.

(c) **Apa yang terjadi bila pemeriksaan instanceof dihilangkan dan elemen Barrier di-cast ke Zombie?**  
**Jawab:**  
Program akan lolos kompilasi, namun saat program berjalan dan loop sampai pada elemen `Barrier`, JVM akan melempar runtime exception:
```text
java.lang.ClassCastException: class Barrier cannot be cast to class Zombie
```
Hal ini menyebabkan program berhenti (*crash*) sebelum sempat memproses Barrier.

---

## Tugas 3: Prediksi Hasil Kompilasi & Bukti Kode

### 1. Tabel Prediksi & Analisis

| Pernyataan | Prediksi | Alasan |
| :--- | :---: | :--- |
| `Zombie z = new WalkingZombie(100, 1);` | **OK** | *Upcasting* yang sah. `WalkingZombie` adalah subclass konkret dari `Zombie`. |
| `Destroyable d = z;` | **OK** | *Upcasting* ke interface. `Zombie` meng-implement interface `Destroyable`. |
| `Zombie z2 = d;` | **Error kompilasi** | Tipe referensi `d` adalah interface `Destroyable`. Diperlukan *explicit casting* `(Zombie) d` agar compiler mengizinkan konversi dari interface ke class implementor. (*incompatible types: Destroyable cannot be converted to Zombie*). |
| `Zombie z3 = (Zombie) d;` | **OK** | *Downcasting* eksplisit yang valid. Objek aslinya adalah `WalkingZombie` yang merupakan turunan dari `Zombie`. |
| `Zombie z4 = new Zombie(100, 1);` | **Error kompilasi** | Class `Zombie` berstatus `abstract`, sehingga tidak dapat diinstansiasi langsung menggunakan kata kunci `new`. (*Zombie is abstract; cannot be instantiated*). |
| `Destroyable d2 = new Plant();` | **Error kompilasi** | Class `Plant` tidak meng-implement interface `Destroyable`, sehingga tipenya tidak kompatibel. (*incompatible types: Plant cannot be converted to Destroyable*). |
| `Zombie z5 = new JumpingZombie(100, 2);` | **OK** | *Upcasting* yang sah. `JumpingZombie` adalah subclass dari `Zombie`. |
| `WalkingZombie w = (WalkingZombie) z5;` | **Error saat dijalankan (Runtime / ClassCastException)** | Lolos kompilasi karena `WalkingZombie` adalah turunan `Zombie`, namun saat runtime JVM menemukan bahwa objek aslinya adalah `JumpingZombie`, sehingga melempar `ClassCastException`. |

### 2. Kode Bukti Pembuktian (`MainTugas3.java`)
```java
package id.ac.polinema.polimorfisme.zombie;

public class MainTugas3 {
    public static void main(String[] args) {
        System.out.println("=== Pembuktian Tugas 3 ===");

        // Baris 1: OK
        Zombie z = new WalkingZombie(100, 1);
        System.out.println("1. Zombie z = new WalkingZombie(100, 1); -> BERHASIL");

        // Baris 2: OK
        Destroyable d = z;
        System.out.println("2. Destroyable d = z; -> BERHASIL");

        // Baris 3: Error Kompilasi jika diaktifkan
        // Zombie z2 = d;
        System.out.println("3. Zombie z2 = d; -> ERROR KOMPILASI (incompatible types)");

        // Baris 4: OK (explicit casting)
        Zombie z3 = (Zombie) d;
        System.out.println("4. Zombie z3 = (Zombie) d; -> BERHASIL");

        // Baris 5: Error Kompilasi jika diaktifkan
        // Zombie z4 = new Zombie(100, 1);
        System.out.println("5. Zombie z4 = new Zombie(100, 1); -> ERROR KOMPILASI (Zombie is abstract)");

        // Baris 6: Error Kompilasi jika diaktifkan
        // Destroyable d2 = new Plant();
        System.out.println("6. Destroyable d2 = new Plant(); -> ERROR KOMPILASI (Plant tidak implements Destroyable)");

        // Baris 7: OK
        Zombie z5 = new JumpingZombie(100, 2);
        System.out.println("7. Zombie z5 = new JumpingZombie(100, 2); -> BERHASIL");

        // Baris 8: Lolos kompilasi tapi ClassCastException saat runtime
        try {
            WalkingZombie w = (WalkingZombie) z5;
            System.out.println("8. WalkingZombie w = (WalkingZombie) z5; -> BERHASIL");
        } catch (ClassCastException ex) {
            System.out.println("8. WalkingZombie w = (WalkingZombie) z5; -> RUNTIME ERROR (" + ex.getMessage() + ")");
        }
    }
}
```

### 3. Output Pembuktian Tugas 3
```text
=== Pembuktian Tugas 3 ===
1. Zombie z = new WalkingZombie(100, 1); -> BERHASIL
2. Destroyable d = z; -> BERHASIL
3. Zombie z2 = d; -> ERROR KOMPILASI (incompatible types)
4. Zombie z3 = (Zombie) d; -> BERHASIL
5. Zombie z4 = new Zombie(100, 1); -> ERROR KOMPILASI (Zombie is abstract)
6. Destroyable d2 = new Plant(); -> ERROR KOMPILASI (Plant tidak implements Destroyable)
7. Zombie z5 = new JumpingZombie(100, 2); -> BERHASIL
8. WalkingZombie w = (WalkingZombie) z5; -> RUNTIME ERROR (class id.ac.polinema.polimorfisme.zombie.JumpingZombie cannot be cast to class id.ac.polinema.polimorfisme.zombie.WalkingZombie)
```
