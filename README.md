# Rainora Parfum Store

Aplikasi kasir toko parfum berbasis Java Console yang dibuat sebagai penerapan materi Pemrograman Berorientasi Objek (PBO) sesi 1–5.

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

## Penerapan materi PBO sesi 1–5

| Materi | Penerapan dalam aplikasi |
|---|---|
| Pengenalan Java, JDK, dan JVM | Source code Java dikompilasi menjadi bytecode `.class` menggunakan JDK dan dijalankan melalui JVM. |
| Konsep OOP | Produk dan transaksi direpresentasikan sebagai objek yang memiliki atribut dan method. |
| Class dan object | `Produk`, `Parfum`, dan `Transaksi` merupakan class. Produk seperti Sauvage dan Libre Decant dibuat sebagai objek menggunakan `new`. |
| Tipe data | `String` untuk teks, `int` untuk stok dan jumlah, `float` untuk harga, `char` untuk kode kategori, serta `boolean` untuk status ketersediaan. |
| Method | Method digunakan untuk menampilkan katalog, memproses pembelian, menghitung total, dan mengelola stok. |
| Constructor | Constructor menginisialisasi atribut ketika objek produk atau transaksi dibuat. |
| Access modifier | `private` membatasi akses atribut, `protected` memungkinkan akses dari subclass, dan `public` membuka akses method yang diperlukan class lain. |
| Non-access modifier | `static` digunakan untuk data bersama, `final` untuk nilai yang tidak berubah, dan `abstract` pada class dasar Produk. |
| Percabangan dan perulangan | `if-else` untuk validasi, `switch-case` untuk menu, `while` untuk mengulang menu, dan `for` untuk menelusuri katalog. |
| Parameter dan return value | Parameter mengirim data ke method, sedangkan return value mengembalikan hasil seperti total harga atau status proses. |
| Method overloading | Method `tambahStok()` memiliki variasi parameter yang berbeda. |
| Package dan import | Class dikelompokkan dalam package `tokoparfum`; `Scanner` dan `ArrayList` diimpor dari pustaka Java. |
| Keyword `this` | Membedakan atribut objek dengan parameter constructor yang memiliki nama sama. |
| Passing parameter | Nilai harga dan jumlah dikirim ke method `hitungTotal()`. Java menerapkan pass-by-value. |
| Object lifecycle dan memory | Objek dibuat dengan `new`, constructor dijalankan, dan memori objek yang tidak lagi terjangkau dapat dibersihkan oleh Garbage Collector. |
| Static variable dan method | Nomor transaksi dan jumlah transaksi disimpan sebagai data static yang dimiliki class `Transaksi`. |
| Static initialization block | Blok static pada `Main` dijalankan ketika class diinisialisasi. |
| Inheritance | `Parfum` mewarisi `Produk`, sedangkan `ParfumOriginal` dan `ParfumDecant` mewarisi `Parfum`. |
| Keyword `super` | Constructor `Parfum` memanggil constructor parent `Produk` menggunakan `super(...)`. |
| Method overriding | `ParfumOriginal` dan `ParfumDecant` mengimplementasikan ulang method `getJenisParfum()`. |

## Catatan

Aplikasi ini masih menggunakan penyimpanan sementara di memori. Data stok dan riwayat transaksi akan kembali ke kondisi awal ketika program dijalankan ulang karena belum menggunakan database atau penyimpanan permanen.
