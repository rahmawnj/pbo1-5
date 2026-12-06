# Sistem Peminjaman Buku

Aplikasi console sederhana berbasis Java untuk tugas Pemrograman Berorientasi Objek (PBO).

## Studi Kasus
Sistem ini membantu petugas mencatat buku, anggota, dan transaksi peminjaman serta pengembalian buku.

## Materi PBO yang diterapkan
1. **Pengenalan OOP dan Java**: program Java dengan class dan method.
2. **Class dan Object**: class `Book`, `Person`, `Member`, `Staff`, dan `Loan`.
3. **Constructor, tipe data, dan pembatasan akses**: constructor untuk inisialisasi objek, tipe data sesuai kebutuhan, serta atribut `private`.
4. **Parameter**: method menerima parameter untuk proses peminjaman dan pengembalian.
5. **Inheritance**: `Member` dan `Staff` mewarisi class `Person`.

## Menjalankan
Pastikan Java JDK sudah terpasang. Dari folder proyek, jalankan:

```bash
javac -d out src/*.java
java -cp out Main
```

## Fitur
- Melihat daftar buku.
- Melihat daftar anggota.
- Meminjam buku berdasarkan ID anggota dan ID buku.
- Mengembalikan buku berdasarkan ID transaksi.
- Melihat daftar transaksi.

Data disimpan sementara selama program berjalan (belum menggunakan database).
