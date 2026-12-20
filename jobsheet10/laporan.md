# Laporan Praktikum Pemrograman Berbasis Objek
## Jobsheet 10 (Modul 9): Abstract Class dan Interface

**Mata Kuliah:** Praktikum Pemrograman Berbasis Objek (RTI253008)  
**Topik:** Abstract Class, Abstract Method, Interface, dan Multiple Interface Implementation.

---

## Percobaan 1: Abstract Class (`abstractclass`)

### 1. Output Program (`abstractclass.Program`)
```text
Namaku Ani
Hewan peliharaanku berjalan dengan cara: 
Berjalan dengan KAKI, "tap..tap.."
----------------------------------------
Namaku Budi
Hewan peliharaanku berjalan dengan cara: 
Berenang dengan SIRIP, "wush..wush.."
----------------------------------------
```

### 2. Pertanyaan Percobaan 1
1. **Alur program & alasan `this.hewanPeliharaan.bergerak()` menghasilkan output berbeda:**
   - Objek `ani` memelihara `Kucing`, sedangkan `budi` memelihara `Ikan`. Keduanya disimpan pada atribut `hewanPeliharaan` yang bertipe abstract class `Hewan`. Saat `bergerak()` dipanggil, Java menjalankan implementasi milik class aktual objeknya secara dinamis (*dynamic binding*), sehingga milik Ani mencetak cara berjalan kucing dan milik Budi mencetak cara berenang ikan.
2. **Menambahkan `Hewan hewan = new Hewan();` di `main()`:**
   - Menghasilkan compile error: `Hewan is abstract; cannot be instantiated`.
   - Abstract class tidak dapat diinstansiasi secara langsung karena bersifat abstrak dan memiliki method tanpa implementasi (`bergerak()`).
3. **Menghapus `bergerak()` di `Ikan`:**
   - Menghasilkan compile error: `Ikan is not abstract and does not override abstract method bergerak() in Hewan`.
   - Subclass non-abstract wajib mengimplementasikan seluruh abstract method milik superclass-nya; satu-satunya cara melewatkannya adalah dengan menjadikan subclass tersebut `abstract` juga.
4. **Menambahkan `public abstract void bernapas();` di dalam class non-abstract `Ikan`:**
   - Menghasilkan compile error: `Ikan is not abstract and does not override abstract method bernapas() in Ikan`.
   - Melanggar aturan bahwa class biasa (non-abstract) tidak boleh memiliki abstract method; jika sebuah class memiliki abstract method, class tersebut harus dideklarasikan sebagai `abstract class`.

---

## Percobaan 2: Interface (`interfacelatihan`)

### 1. Output Program (Sertifikat Cumlaude)
```text
Saya REKTOR, memberikan sertifikat cumlaude.
Selamat! Silakan perkenalkan diri Anda..
Aku sudah menyelesaikan SKRIPSI
IPK-ku lebih dari 3,51
----------------------------------------
Saya REKTOR, memberikan sertifikat cumlaude.
Selamat! Silakan perkenalkan diri Anda..
Aku sudah menyelesaikan TESIS
IPK-ku lebih dari 3,71
----------------------------------------
```

### 2. Pertanyaan Percobaan 2
1. **Mengapa Langkah 7 (`pakRektor.beriSertifikatCumlaude(mhsBiasa)`) error dan perbaikannya:**
   - Pesan error: `incompatible types: Mahasiswa cannot be converted to ICumlaude`.
   - Alasannya karena `Mahasiswa` tidak mengimplementasikan interface `ICumlaude`, padahal parameter `beriSertifikatCumlaude` bertipe `ICumlaude`. Perbaikannya adalah menghapus/mengomentari pemanggilan untuk `mhsBiasa` sehingga hanya `Sarjana` dan `PascaSarjana` yang dikirim.
2. **Apakah `kuliahDiKampus()` bisa dipanggil pada `sarjanaCumlaude` di `Program`?**
   - **Bisa**, karena `sarjanaCumlaude` bertipe `Sarjana` yang merupakan subclass dari `Mahasiswa`, sehingga mewarisi method `public void kuliahDiKampus()`.
3. **Apakah `kuliahDiKampus()` bisa dipanggil pada `mahasiswaCumlaude` di dalam `Rektor.beriSertifikatCumlaude()`?**
   - **Tidak bisa secara langsung**, karena tipe parameter `mahasiswaCumlaude` adalah interface `ICumlaude` yang hanya mendeklarasikan `lulus()` dan `meraihIPKTinggi()`, tidak mengenal `kuliahDiKampus()`.
4. **Menghapus `public` pada `Sarjana.lulus()`:**
   - Menghasilkan compile error: `lulus() in Sarjana cannot implement lulus() in ICumlaude; attempting to assign weaker access privileges; was public`.
   - Method pada interface secara implisit bersifat `public abstract`, sehingga implementasinya di class wajib `public`.

---

## Percobaan 3: Multiple Interface (`interfacelatihan`)

### 1. Output Program (`interfacelatihan.Program` — Akhir)
```text
Saya REKTOR, memberikan sertifikat cumlaude.
Selamat! Silakan perkenalkan diri Anda..
Aku sudah menyelesaikan SKRIPSI
IPK-ku lebih dari 3,51
----------------------------------------
Saya REKTOR, memberikan sertifikat cumlaude.
Selamat! Silakan perkenalkan diri Anda..
Aku sudah menyelesaikan TESIS
IPK-ku lebih dari 3,71
----------------------------------------
Saya REKTOR, memberikan sertifikat MAWAPRES.
Selamat! Bagaimana Anda bisa berprestasi?
Saya telah menjuarai kompetisi NASIONAL
Saya menerbitkan artikel di jurnal NASIONAL
----------------------------------------
Saya REKTOR, memberikan sertifikat MAWAPRES.
Selamat! Bagaimana Anda bisa berprestasi?
Saya telah menjuarai kompetisi INTERNASIONAL
Saya menerbitkan artikel di jurnal INTERNASIONAL
----------------------------------------
```

### 2. Pertanyaan Percobaan 3
1. **Mengubah `menjuaraiKompetisi()` menjadi `protected` dan `membuatPublikasiIlmiah()` menjadi `private` di `IBerprestasi`:**
   - `protected` menghasilkan compile error: `modifier protected not allowed here` karena method interface tidak boleh `protected`.
   - `private` tanpa body menghasilkan compile error: `private interface methods should have a body` karena di Java modern method `private` pada interface hanya boleh berupa helper yang memiliki body, bukan kontrak abstrak.
2. **Menambahkan `IBerprestasi prestasi = new IBerprestasi();` di `main()`:**
   - Menghasilkan compile error: `IBerprestasi is abstract; cannot be instantiated`. Interface tidak bisa diinstansiasi langsung karena hanya berisi kontrak tanpa implementasi konkret.
3. **Modifikasi `Sarjana` mengimplementasikan `IBerprestasi`:**
   - `Sarjana` diubah menjadi `extends Mahasiswa implements ICumlaude, IBerprestasi` dengan pesan kompetisi & jurnal tingkat `NASIONAL`, sehingga `pakRektor.beriSertifikatMawapres(sarjanaCumlaude)` berjalan normal seperti output di atas.

---

## Tugas: Sistem Binatang (`tugas`)

### 1. Diagram UML
```mermaid
classDiagram
    class Binatang {
        <<abstract>>
        #String nama
        #int jmlKaki
        +Binatang(nama: String, jmlKaki: int)
        +setNama(nama: String) void
        +getNama() String
        +setKaki(jmlKaki: int) void
        +getKaki() int
        +displayBinatang()* void
    }

    class IKarnivora {
        <<interface>>
        +displayMakan() void
    }

    class IHerbivora {
        <<interface>>
        +displayMakan() void
    }

    class Keledai {
        -String suara
        -String warnaBulu
        +displayMakan() void
        +displayBinatang() void
        +displayData() void
    }

    class Gorilla {
        -String suara
        -String warnaBulu
        +displayMakan() void
        +displayBinatang() void
        +displayData() void
    }

    class Singa {
        -String suara
        -String warnaBulu
        +displayMakan() void
        +displayBinatang() void
        +displayData() void
    }

    Binatang <|-- Keledai
    Binatang <|-- Gorilla
    Binatang <|-- Singa
    IHerbivora <|.. Keledai
    IKarnivora <|.. Gorilla
    IHerbivora <|.. Gorilla
    IKarnivora <|.. Singa
```

### 2. Output Program (`tugas.MainTugas`)
```text
Jenis: Herbivora
Makanan: Tumbuhan
Nama: Keledai
Jumlah Kaki: 4
Suara: Hehehehe
Warna Bulu: Abu-Abu

Jenis: Karnivora + Herbivora
Makanan: Daging + Tumbuhan
Nama: Gulali
Jumlah Kaki: 4
Suara: Haaum Hauum
Warna Bulu: Hitam Manis

Jenis: Karnivora
Makanan: Daging
Nama: CingaCing
Jumlah Kaki: 4
Suara: Roaar Roaaar
Warna Bulu: Coklat
```
