# Laporan Praktikum Pemrograman Berbasis Objek
## Jobsheet 14 (Pertemuan 13): Database dengan JDBC (PostgreSQL)

**Mata Kuliah:** Praktikum Pemrograman Berbasis Objek (RTI253008)  
**Topik:** JDBC (`DriverManager`, `Connection`, `PreparedStatement`, `ResultSet`), `try-with-resources`, Generated Keys, Penanganan Foreign Key Constraint, dan Pemisahan Layer `backend`/`frontend`.

---

## 1. Pengujian Koneksi (`frontend.TestKoneksi`)

Konfigurasi `backend.DBHelper`:
- DBMS: PostgreSQL (`jdbc:postgresql://localhost:5432/dbperpus`)
- Driver: `postgresql-42.7.15.jar`

Output `TestKoneksi`:
```text
Koneksi berhasil ke database: dbperpus
```

---

## 2. Pengujian Backend (`frontend.TestBackend`)

`backend.Kategori` dan `backend.Buku` telah direfactor menggunakan `PreparedStatement` (`?`), `try-with-resources`, `Statement.RETURN_GENERATED_KEYS`, `fromRow(ResultSet)`, dan membungkus `SQLException` ke `RuntimeException`. `FrmBuku` dan `TestBackend` tetap tidak diubah.

Output `TestBackend`:
```text
1 Novel
2 Referensi
3 Komik
4 Buku gambar
5 oke baik
Timun Mas - Novel
```

Verifikasi keamanan & constraint:
- Penyimpanan kategori dengan tanda kutip tunggal (`"Sci-fi's"`): **berhasil** tersimpan dan dibaca kembali tanpa error SQL karena memakai `PreparedStatement`.
- Penghapusan kategori yang masih direferensikan tabel `buku` (misalnya `Novel`): melempar `RuntimeException("Gagal menghapus kategori")` yang ditangkap oleh `FrmKategori` lalu menampilkan dialog `JOptionPane`: `"Kategori tidak dapat dihapus karena masih dipakai oleh data buku."`.

*(Slot Screenshot: `TestKoneksi`, tabel `kategori` & `buku` di pgAdmin/database client, serta dialog `JOptionPane` error foreign key pada `FrmKategori` dapat ditempelkan di sini bila diperlukan.)*

---

## 3. Jawaban Pertanyaan

- **(a) Mengapa query ditulis dengan `?` pada `PreparedStatement`, dan apa yang terjadi pada `Sci-fi's` bila SQL dirakit dengan penyambungan teks:**  
  Placeholder `?` memisahkan struktur perintah SQL dari nilai data sehingga driver JDBC mengirim data sebagai parameter terpisah, bukan bagian dari sintaks SQL; cara ini mencegah error karakter khusus dan serangan *SQL injection*. Jika SQL dirakit dengan penyambungan teks (`'Sci-fi's'`), tanda petik tunggal di dalam `Sci-fi's` akan menutup string SQL terlalu awal sehingga menimbulkan *SQL syntax error*.

- **(b) `FrmKategori` hampir tidak berubah saat backend pindah dari memori ke database — konsep OOP apa yang memungkinkan ini, dan di bagian kode mana kontraknya ditulis:**  
  Konsep yang memungkinkan hal ini adalah **enkapsulasi dan abstraksi** (pemisahan *interface* publik dari detail implementasi). Kontraknya ditulis pada signature method publik di class `backend.Kategori` dan `backend.Buku` (`getAll()`, `getById(int)`, `search(String)`, `save()`, `delete()`), sehingga selama kontrak tersebut dipertahankan, `FrmKategori` dan `FrmBuku` tidak peduli apakah data disimpan di `ArrayList` atau database.

- **(c) `DBHelper.getConnection()` membuka koneksi baru untuk setiap operasi — sebutkan 1 kelebihan dan 1 kekurangan:**  
  - **Kelebihan:** Pengelolaan sumber daya sederhana dan aman dengan `try-with-resources` (setiap koneksi langsung ditutup setelah query selesai sehingga tidak ada koneksi menggantung atau konflik state antar operasi).
  - **Kekurangan:** Membuka dan menutup koneksi TCP/autentikasi database berulang kali pada setiap query menambah *overhead* latensi, sehingga kurang efisien jika aplikasi melayani banyak permintaan secara bersamaan (di produksi biasanya diatasi dengan *connection pool*).
