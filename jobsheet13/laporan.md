# Laporan Praktikum Pemrograman Berbasis Objek
## Jobsheet 13 (Pertemuan 12): GUI dan Event Handling

**Mata Kuliah:** Praktikum Pemrograman Berbasis Objek (RTI253008)  
**Topik:** Java Swing (`JFrame`, `JTable`, `JComboBox`, `JOptionPane`), Event Handling (`ActionListener`, `MouseListener`), dan Pemisahan Layer `frontend` & `backend`.

---

## 1. Pengujian Backend (`frontend.TestBackend`)

Output terminal:
```text
1 Novel
2 Referensi
3 Komik
Timun Mas - Novel
```

---

## 2. Implementasi Form GUI

### a. `frontend.FrmKategori`
- Judul jendela: `Data Kategori`.
- Komponen: `txtIdKategori` (non-editable), `txtNama`, `txtKeterangan`, `btnSimpan`, `btnTambahBaru`, `btnHapus`, `txtCari`, `btnCari`, dan `tblKategori` (kolom `ID`, `Nama`, `Keterangan`, non-editable).
- Fitur yang diimplementasikan:
  - Validasi `Nama Kategori` tidak kosong via `JOptionPane`.
  - Simpan (tambah baru jika `id == 0`, ubah jika `id > 0`) lalu refresh tabel lewat `tampilkanData()`.
  - Klik baris tabel (`tblKategoriMouseClicked`) mengisi form dari baris terpilih.
  - Hapus dengan pengecekan baris terpilih + dialog konfirmasi `YES_NO_OPTION`.
  - Pencarian kata kunci (`btnCari`) dan reset form (`btnTambahBaru`).

*(Slot Screenshot `FrmKategori` + dialog `JOptionPane`: jalankan `frontend.FrmKategori` di NetBeans / terminal lalu tempelkan screenshot di sini bila diperlukan untuk pengumpulan.)*

### b. Tugas Mandiri: `backend.Kategori.toString()` & `frontend.FrmBuku`
- Menambahkan `@Override public String toString() { return nama; }` pada `backend/Kategori.java` agar `JComboBox` menampilkan nama kategori, bukan alamat objek.
- Membangun `frontend/FrmBuku.java` (judul `Data Buku`) dengan `txtIdBuku` (non-editable), `cmbKategori`, `txtJudul`, `txtPenerbit`, `txtPenulis`, tombol CRUD + Cari, serta `tblBuku` (kolom `ID`, `Kategori`, `Judul`, `Penulis`, `Penerbit`).
- Saat baris tabel buku diklik, `cmbKategori.setSelectedItem(buku.getKategori())` otomatis memilih kategori buku berkat method `equals()` dan `hashCode()` pada `Kategori`.

*(Slot Screenshot `FrmBuku`: jalankan `frontend.FrmBuku` lalu tempelkan screenshot di sini bila diperlukan.)*

---

## 3. Jawaban Pertanyaan

- **(a) Perbedaan *event source*, *event listener*, dan *event handler* (contoh tombol `Simpan`) serta alasan `initComponents()` tidak boleh diedit langsung pada NetBeans Matisse:**  
  *Event source* adalah komponen pemicu kejadian (`btnSimpan`), *event listener* adalah antarmuka yang mendengarkan kejadian tersebut (`ActionListener` yang didaftarkan via `addActionListener`), dan *event handler* adalah method yang dieksekusi saat kejadian terjadi (`btnSimpanActionPerformed`). Pada NetBeans Matisse, blok `initComponents()` di-generate otomatis dari berkas `.form`, sehingga mengeditnya langsung berisiko merusak sinkronisasi dengan GUI Builder atau tertimpa ulang saat desain diubah.

- **(b) Mengapa setelah `save()` memanggil `tampilkanData()` alih-alih menambah baris tabel langsung:**  
  Memanggil `tampilkanData()` memastikan isi `JTable` selalu sinkron dengan sumber data sebenarnya di backend, baik untuk operasi tambah (dengan ID baru yang di-generate) maupun ubah data yang sudah ada. Selain itu, cara ini mencegah ketidaksesuaian urutan data atau tampilan saat filter pencarian sebelumnya sedang aktif.

- **(c) Jika penyimpanan data diganti dari memori ke database pada pertemuan berikutnya, bagian mana dari form yang perlu diubah dan mengapa:**  
  Hampir tidak ada bagian di form (`FrmKategori` maupun `FrmBuku`) yang perlu diubah karena form hanya berinteraksi melalui method publik class `backend` (`getAll()`, `getById()`, `search()`, `save()`, `delete()`). Detail cara penyimpanan terenkapsulasi di layer `backend`, sehingga pergantian dari `ArrayList` ke database cukup dilakukan di dalam class `Kategori` dan `Buku` (kecuali penanganan pesan error spesifik database seperti pelanggaran foreign key di GUI).
