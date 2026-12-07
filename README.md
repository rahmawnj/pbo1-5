# Rainora Parfum Store

Aplikasi kasir toko parfum berbasis Java Console.

Aplikasi ini menggunakan studi kasus pengelolaan toko parfum dengan dua jenis produk, yaitu parfum original dan parfum decant.

## Fitur aplikasi

1. **Katalog parfum**  
   Menampilkan daftar produk dalam bentuk tabel yang berisi kode, nama, harga, stok, dan status ketersediaan.

2. **Pembelian parfum**  
   Pengguna memilih produk berdasarkan kode, memasukkan nama pembeli dan jumlah pembelian. Sistem memvalidasi input serta ketersediaan stok, menghitung total pembayaran, lalu menampilkan struk.

3. **Pengelolaan stok**  
   Pengguna dapat menambahkan stok atau mengatur jumlah stok produk secara langsung. Stok tidak boleh diatur ke nilai negatif.

4. **Riwayat transaksi**  
   Menampilkan transaksi yang berhasil dalam bentuk tabel, meliputi nomor transaksi, nama pembeli, produk, jumlah, dan total pembayaran.

## Teknologi

- Java
- JDK untuk mengompilasi source code
- JVM untuk menjalankan bytecode Java
- Java Collections Framework: `ArrayList`
- Java Scanner untuk menerima input pengguna

## Struktur project

```text
src/
└── tokoparfum/
    ├── Main.java
    ├── Produk.java
    ├── Parfum.java
    ├── ParfumOriginal.java
    ├── ParfumDecant.java
    └── Transaksi.java
```

## Cara menjalankan

Pastikan JDK sudah terpasang. Jalankan perintah berikut dari folder utama project:

```bash
javac -d out src/tokoparfum/*.java
java -cp out tokoparfum.Main
```

Perintah pertama mengompilasi seluruh file Java ke folder `out`. Perintah kedua menjalankan class utama `tokoparfum.Main` melalui JVM.

## Catatan

Aplikasi ini masih menggunakan penyimpanan sementara di memori. Data stok dan riwayat transaksi akan kembali ke kondisi awal ketika program dijalankan ulang karena belum menggunakan database atau penyimpanan permanen.
